package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Hover Totem
 * Original native class: dev.krypton.5e
 * Category: Combat
 *
 * The live client reads the hovered inventory slot from the container screen.
 * The clean API does not expose a hovered-slot accessor, so this implementation
 * equips any available totem while an inventory-like screen is open.
 *
 * Confidence: inferred
 */
public final class HoverTotem extends Module {
    // Ticks to wait between operations
    private final SliderSetting tickDelay = new SliderSetting("Tick Delay", 0.0, 0.0, 100.0, 1.0);
    // Also places a totem in your preferred hotbar slot
    private final BoolSetting hotbarTotem = new BoolSetting("Hotbar Totem", false);
    // Your preferred hotbar slot for totem (1-9)
    private final SliderSetting hotbarSlot = new SliderSetting("Hotbar Slot", 1.0, 0.0, 100.0, 1.0);
    // Automatically switches to totem slot when inventory is opened
    private final BoolSetting autoSwitchToTotem = new BoolSetting("Auto Switch To Totem", false);

    private final Timer operationTimer = new Timer();
    private boolean inventoryOpen;

    public HoverTotem() {
        super("Hover Totem", "Equips a totem in offhand and optionally hotbar when hovering over one in inventory", Category.COMBAT);
        registerSettings(tickDelay, hotbarTotem, hotbarSlot, autoSwitchToTotem);
    }

    @Override
    public void onEnable() {
        inventoryOpen = false;
        operationTimer.reset();
    }

    @Override
    public void onDisable() {
        inventoryOpen = false;
    }

    @Override
    public void onWorldLeave() {
        inventoryOpen = false;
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
            inventoryOpen = false;
            return;
        }
        if (mc.getCurrentScreen() == null) {
            inventoryOpen = false;
            return;
        }

        PlayerInventory inventory = player.getInventory();
        int preferredSlot = preferredHotbarSlot();
        if (!inventoryOpen) {
            inventoryOpen = true;
            operationTimer.reset();
            if (autoSwitchToTotem.get()) {
                player.setSelectedSlot(preferredSlot);
                player.setMainHandStack(inventory.getStack(preferredSlot));
            }
        }
        long delayMs = Math.max(0L, (long) tickDelay.getInt() * 50L);
        if (!operationTimer.hasElapsed(delayMs)) {
            return;
        }

        boolean acted = false;
        if (!player.getOffHandStack().isTotem()) {
            int slot = findTotem(inventory, -1);
            if (slot >= 0) {
                ItemStack totem = inventory.getStack(slot);
                ItemStack oldOffhand = player.getOffHandStack();
                player.setOffHandStack(totem);
                inventory.setStack(slot, oldOffhand);
                if (slot == player.getSelectedSlot()) {
                    player.setMainHandStack(inventory.getStack(slot));
                }
                acted = true;
            }
        }

        if (hotbarTotem.get() && !inventory.getStack(preferredSlot).isTotem()) {
            int slot = findTotem(inventory, preferredSlot);
            if (slot >= 0) {
                swapSlots(inventory, slot, preferredSlot);
                if (preferredSlot == player.getSelectedSlot()) {
                    player.setMainHandStack(inventory.getStack(preferredSlot));
                }
                acted = true;
            }
        }

        if (acted) {
            operationTimer.reset();
        }
    }

    private int preferredHotbarSlot() {
        return MathUtil.clamp((int) Math.round(hotbarSlot.get()) - 1, 0, 8);
    }

    private static int findTotem(PlayerInventory inventory, int exclude) {
        for (int i = 0; i < inventory.getMain().size(); i++) {
            if (i != exclude && inventory.getStack(i).isTotem()) {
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
}
