package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Random;

/**
 * Krypton module: Potion Refill
 * Original native class: dev.krypton.5U
 * Category: Combat
 *
 * Moves splash potions from the main inventory into empty hotbar slots. The
 * clean ItemStack API does not expose potion effects, so "Health Pot Only"
 * narrows the source to splash potions while the default accepts any potion.
 *
 * Confidence: inferred
 */
public final class PotionRefill extends Module {
    // Refills health potions only
    private final BoolSetting healthPotOnly = new BoolSetting("Health Pot Only", false);
    // Waits a random time in this range between potion swaps (ms)
    private final RangeSetting delay = new RangeSetting("Delay", 0.0, 1.0, 0.0, 10.0, 0.1);

    private final Timer refillTimer = new Timer();
    private final Random random = new Random();

    public PotionRefill() {
        super("Potion Refill", "Refills your hotbar with splash potions", Category.COMBAT);
        registerSettings(healthPotOnly, delay);
    }

    @Override
    public void onEnable() {
        refillTimer.reset();
    }

    @Override
    public void onDisable() {
        refillTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        refillTimer.reset();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        World world = mc.getWorld();
        if (player == null || world == null) {
            return;
        }
        if (mc.getCurrentScreen() != null) {
            return;
        }
        if (!refillTimer.hasElapsed(nextDelayMillis())) {
            return;
        }

        PlayerInventory inventory = player.getInventory();
        int emptyHotbar = findEmptyHotbarSlot(inventory);
        if (emptyHotbar < 0) {
            return;
        }
        int source = findPotion(inventory);
        if (source < 0) {
            return;
        }
        inventory.setStack(emptyHotbar, inventory.getStack(source));
        inventory.setStack(source, ItemStack.EMPTY);
        refillTimer.reset();
    }

    private long nextDelayMillis() {
        double low = Math.max(0.0, delay.getLow());
        double high = Math.max(low, delay.getHigh());
        double span = high - low;
        double value = low + (span > 0.0 ? random.nextDouble() * span : 0.0);
        return Math.max(0L, Math.round(value));
    }

    private static int findEmptyHotbarSlot(PlayerInventory inventory) {
        for (int i = 0; i < 9; i++) {
            if (inventory.getStack(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    private int findPotion(PlayerInventory inventory) {
        int start = Math.min(9, inventory.getMain().size());
        for (int i = start; i < inventory.getMain().size(); i++) {
            ItemStack stack = inventory.getStack(i);
            if (stack.isEmpty() || !stack.isPotion()) {
                continue;
            }
            if (!healthPotOnly.get() || stack.is("splash_potion")) {
                return i;
            }
        }
        return -1;
    }
}
