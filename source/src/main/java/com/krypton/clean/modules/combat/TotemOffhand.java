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

/**
 * Krypton module: Totem Offhand
 * Original native class: dev.krypton.5Z
 * Category: Combat
 *
 * Three-phase action: choose a hotbar totem, wait for the switch delay, then
 * wait for the equip delay before moving the totem into the offhand. The
 * health check only starts the sequence when health is at or below the
 * configured threshold; otherwise it triggers whenever the offhand has no totem.
 *
 * Confidence: inferred
 */
public final class TotemOffhand extends Module {
    private static final int IDLE = 0;
    private static final int SWITCHING = 1;
    private static final int EQUIPPING = 2;

    // Delay before switching to totem slot
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);
    // Delay before equipping totem to offhand
    private final SliderSetting equipDelay = new SliderSetting("Equip Delay", 1.0, 0.0, 100.0, 1.0);
    // Switch back to previous slot after equipping
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    // Activate based on health threshold
    private final BoolSetting healthCheck = new BoolSetting("Health Check", false);
    // Health threshold to activate totem equipping
    private final SliderSetting healthThreshold = new SliderSetting("Health Threshold", 1.0, 0.0, 100.0, 1.0);

    private final Timer phaseTimer = new Timer();
    private int phase = IDLE;
    private int previousSlot = -1;
    private int totemSlot = -1;

    public TotemOffhand() {
        super("Totem Offhand", "Switches to your totem slot and offhands a totem if you dont have one already or if HP is low", Category.COMBAT);
        registerSettings(switchDelay, equipDelay, switchBack, healthCheck, healthThreshold);
    }

    @Override
    public void onEnable() {
        resetSequence();
        phaseTimer.reset();
    }

    @Override
    public void onDisable() {
        resetSequence();
    }

    @Override
    public void onWorldLeave() {
        resetSequence();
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
            resetSequence();
            return;
        }
        if (mc.getCurrentScreen() != null) {
            return;
        }

        boolean lowHealth = healthCheck.get() && player.getHealth() <= healthThreshold.getFloat();
        boolean needTotem = healthCheck.get() ? lowHealth : !player.getOffHandStack().isTotem();
        if (!needTotem || player.getOffHandStack().isTotem()) {
            resetSequence();
            return;
        }

        if (phase == IDLE) {
            int slot = prepareTotemSlot(player);
            if (slot < 0) {
                return;
            }
            totemSlot = slot;
            previousSlot = player.getSelectedSlot();
            player.setSelectedSlot(totemSlot);
            player.setMainHandStack(player.getInventory().getStack(totemSlot));
            phase = SWITCHING;
            phaseTimer.reset();
            return;
        }

        if (phase == SWITCHING) {
            if (!phaseTimer.hasElapsed(Math.max(0L, (long) switchDelay.get()))) {
                return;
            }
            if (!player.getInventory().getStack(totemSlot).isTotem()) {
                resetSequence();
                return;
            }
            player.setSelectedSlot(totemSlot);
            phase = EQUIPPING;
            phaseTimer.reset();
            return;
        }

        if (phase == EQUIPPING) {
            if (!phaseTimer.hasElapsed(Math.max(0L, (long) equipDelay.get()))) {
                return;
            }
            PlayerInventory inventory = player.getInventory();
            ItemStack totem = inventory.getStack(totemSlot);
            if (!totem.isTotem()) {
                resetSequence();
                return;
            }
            ItemStack oldOffhand = player.getOffHandStack();
            player.setOffHandStack(totem);
            inventory.setStack(totemSlot, oldOffhand);
            if (switchBack.get() && previousSlot >= 0) {
                player.setSelectedSlot(previousSlot);
            }
            player.setMainHandStack(inventory.getStack(player.getSelectedSlot()));
            resetSequence();
        }
    }

    private int prepareTotemSlot(ClientPlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int hotbar = findTotem(inventory, 0, Math.min(9, inventory.getMain().size()));
        if (hotbar >= 0) {
            return hotbar;
        }
        int source = findTotem(inventory, 9, inventory.getMain().size());
        if (source < 0) {
            return -1;
        }
        int empty = findEmptyHotbarSlot(inventory);
        if (empty < 0) {
            return -1;
        }
        swapSlots(inventory, source, empty);
        return empty;
    }

    private static int findTotem(PlayerInventory inventory, int start, int end) {
        for (int i = Math.max(0, start); i < end; i++) {
            if (inventory.getStack(i).isTotem()) {
                return i;
            }
        }
        return -1;
    }

    private static int findEmptyHotbarSlot(PlayerInventory inventory) {
        for (int i = 0; i < 9; i++) {
            if (inventory.getStack(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    private static void swapSlots(PlayerInventory inventory, int first, int second) {
        ItemStack a = inventory.getStack(first);
        ItemStack b = inventory.getStack(second);
        inventory.setStack(first, b);
        inventory.setStack(second, a);
    }

    private void resetSequence() {
        phase = IDLE;
        previousSlot = -1;
        totemSlot = -1;
    }
}
