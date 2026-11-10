package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Eat
 * Original native class: dev.krypton.5r
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoEat extends Module {
    private final SliderSetting healthThreshold = new SliderSetting("Health Threshold", 17.0, 0.0, 100.0, 1.0);
    private final SliderSetting hungerThreshold = new SliderSetting("Hunger Threshold", 19.0, 0.0, 100.0, 1.0);

    private final Timer actionTimer = new Timer();

    /** One meal is finished per threshold crossing so the module does not loop while the model
     * does not reduce the food count after a use. */
    private boolean mealFinished;
    private boolean autoEating;

    public AutoEat() {
        super("Auto Eat", " It detects whenever the hungerbar/health falls a certain threshold, selects food in your hotbar, and starts eating.", Category.MISC);
        registerSettings(healthThreshold, hungerThreshold);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !player.isAlive() || client.getCurrentScreen() != null) {
            return;
        }

        boolean needsFood = player.getHealth() <= healthThreshold.get()
                || player.getFoodLevel() <= hungerThreshold.get();

        if (player.isUsingItem() && !player.getActiveItem().isEmpty() && player.getActiveItem().isFood()) {
            if (!autoEating) {
                return;
            }
            if (!needsFood) {
                InteractionManager.getInstance().stopUsingItem();
                autoEating = false;
                mealFinished = false;
                return;
            }
            player.tickItemUse();
            if (player.getTicksUsingItem() >= 32) {
                InteractionManager.getInstance().stopUsingItem();
                autoEating = false;
                mealFinished = true;
                actionTimer.reset();
            }
            return;
        }
        if (autoEating) {
            autoEating = false;
        }

        if (!needsFood) {
            mealFinished = false;
            return;
        }
        if (mealFinished) {
            return;
        }
        if (!actionTimer.hasElapsed(200L)) {
            return;
        }

        int slot = findFoodSlot(player);
        if (slot < 0) {
            return;
        }

        if (player.getSelectedSlot() != slot) {
            InteractionManager.getInstance().setSelectedSlot(slot);
        }

        ItemStack food = player.getInventory().getStack(slot);
        if (!food.isEmpty()) {
            InteractionManager.getInstance().startUsingItem(food);
            autoEating = true;
            actionTimer.reset();
        }
    }

    @Override
    public void onDisable() {
        mealFinished = false;
        autoEating = false;
        actionTimer.reset();
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getPlayer() != null) {
            InteractionManager.getInstance().stopUsingItem();
        }
    }

    @Override
    public void onWorldLeave() {
        mealFinished = false;
        autoEating = false;
        actionTimer.reset();
    }

    /**
     * Picks the most valuable food in the hotbar. Golden apples are preferred because they also
     * grant absorption, then cooked meals, then any other edible item.
     */
    private int findFoodSlot(ClientPlayerEntity player) {
        int bestSlot = -1;
        int bestScore = -1;
        int hotbarSize = Math.min(9, player.getInventory().getMain().size());
        for (int slot = 0; slot < hotbarSize; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            if (stack.isEmpty() || !stack.isFood()) {
                continue;
            }
            int score = foodScore(stack);
            if (score > bestScore) {
                bestScore = score;
                bestSlot = slot;
            }
        }
        return bestSlot;
    }

    private int foodScore(ItemStack stack) {
        if (stack.is("enchanted_golden_apple")) {
            return 100;
        }
        if (stack.is("golden_apple")) {
            return 90;
        }
        if (stack.is("golden_carrot")) {
            return 70;
        }
        if (stack.is("cooked_beef") || stack.is("cooked_porkchop") || stack.is("cooked_mutton")
                || stack.is("cooked_chicken") || stack.is("cooked_salmon") || stack.is("cooked_cod")) {
            return 60;
        }
        if (stack.is("bread") || stack.is("baked_potato") || stack.is("pumpkin_pie")) {
            return 50;
        }
        return 10;
    }
}
