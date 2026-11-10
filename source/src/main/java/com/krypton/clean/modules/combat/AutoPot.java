package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Pot
 * Original native class: dev.krypton.5A
 * Category: Combat
 * Confidence: inferred
 *
 * Throws a healing potion when health reaches the configured threshold. The
 * "While Holding" mode only runs when a potion is already in the main hand.
 */
public final class AutoPot extends Module {
    // Auto throws at low health. While Holding throws only with a potion in hand.
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    // Throws a heal pot at or below this health (HP, not %)
    private final SliderSetting health = new SliderSetting("Health", 10.0, 0.0, 100.0, 1.0);
    // Throws the potion at this pitch (degrees)
    private final SliderSetting pitch = new SliderSetting("Pitch", 70.0, 0.0, 100.0, 1.0);

    private final Timer throwTimer = new Timer();
    private final Timer useTimer = new Timer();
    private boolean usingPotion;

    public AutoPot() {
        super("Auto Pot", "Automatically pots for you", Category.COMBAT);
        registerSettings(mode, health, pitch);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }

        if (usingPotion) {
            if (useTimer.hasElapsed(150L)) {
                InteractionManager.getInstance().stopUsingItem();
                usingPotion = false;
            }
            return;
        }
        if (player.getHealth() > health.get()) {
            return;
        }

        boolean holdingOnly = mode.get().toLowerCase().contains("hold");
        int slot;
        if (holdingOnly) {
            if (!player.getMainHandStack().isPotion()) {
                return;
            }
            slot = player.getSelectedSlot();
        } else {
            slot = findPotionSlot(player);
        }
        if (slot < 0 || !throwTimer.hasElapsed(500L)) {
            return;
        }

        ItemStack potion = player.getInventory().getStack(slot);
        if (potion.isEmpty()) {
            return;
        }
        player.setSelectedSlot(slot);
        player.setRotation(player.getYaw(), MathUtil.clamp(pitch.getFloat(), -90.0f, 90.0f));
        InteractionManager.getInstance().useItem(potion, slot);
        usingPotion = true;
        useTimer.reset();
        throwTimer.reset();
    }

    @Override
    public void onDisable() {
        if (usingPotion) {
            InteractionManager.getInstance().stopUsingItem();
        }
        usingPotion = false;
        throwTimer.reset();
        useTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private int findPotionSlot(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int selected = inventory.getSelectedSlot();
        if (inventory.getStack(selected).isPotion()) {
            return selected;
        }
        int hotbarEnd = Math.min(9, inventory.getMain().size());
        for (int i = 0; i < hotbarEnd; i++) {
            if (inventory.getStack(i).isPotion()) {
                return i;
            }
        }
        for (int i = 9; i < inventory.getMain().size(); i++) {
            if (inventory.getStack(i).isPotion()) {
                ItemStack old = inventory.getStack(selected);
                inventory.setStack(selected, inventory.getStack(i));
                inventory.setStack(i, old);
                return selected;
            }
        }
        return -1;
    }
}
