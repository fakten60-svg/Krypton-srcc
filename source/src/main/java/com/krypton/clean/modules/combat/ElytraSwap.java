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

import java.util.Locale;

/**
 * Krypton module: Elytra Swap
 * Original native class: dev.krypton.5C
 * Category: Combat
 *
 * Swaps the chest armor slot between an elytra and a chestplate. The activate
 * key toggles a single swap; when the key is unbound the module falls back to
 * automatic gliding/landing swaps so it still has useful behavior.
 *
 * Confidence: inferred
 */
public final class ElytraSwap extends Module {
    private static final int CHEST_ARMOR_SLOT = 2;

    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    private final SliderSetting delay = new SliderSetting("Delay", 0.0, 0.0, 100.0, 1.0);
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);
    // If elytra is not in hotbar it will move it from inventory to preferred slot
    private final BoolSetting moveToSlot = new BoolSetting("Move to slot", false);
    private final SliderSetting keybind = new SliderSetting("Keybind", 9.0, 0.0, 100.0, 1.0);

    private final Timer swapTimer = new Timer();
    private final Timer revertTimer = new Timer();
    private boolean requestPending;
    private boolean pendingRevert;
    private int previousSlot = -1;
    private int elytraSlot = -1;
    private ItemStack previousChest = ItemStack.EMPTY;

    public ElytraSwap() {
        super("Elytra Swap", "Seamlessly swap between an Elytra and a Chestplate with a configurable keybinding", Category.COMBAT);
        registerSettings(activateKey, delay, switchBack, switchDelay, moveToSlot, keybind);
    }

    @Override
    public void onEnable() {
        clearState();
        swapTimer.reset();
    }

    @Override
    public void onDisable() {
        clearState();
    }

    @Override
    public void onWorldLeave() {
        clearState();
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (matchesBinding(activateKey.get(), key)) {
            requestPending = true;
            swapTimer.reset();
        }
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
            clearState();
            return;
        }
        if (mc.getCurrentScreen() != null) {
            return;
        }

        if (pendingRevert) {
            if (revertTimer.hasElapsed(Math.max(0L, (long) switchDelay.get()))) {
                revert(player);
            }
            return;
        }

        boolean automatic = isUnbound(activateKey.get()) && shouldSwapAutomatically(player);
        if (!requestPending && !automatic) {
            return;
        }
        if (!swapTimer.hasElapsed(Math.max(0L, (long) delay.get()))) {
            return;
        }
        performSwap(player);
    }

    private void performSwap(ClientPlayerEntity player) {
        boolean manual = requestPending;
        requestPending = false;
        ItemStack[] armor = player.getArmorItems();
        ItemStack chest = armor[CHEST_ARMOR_SLOT];
        PlayerInventory inventory = player.getInventory();

        if (chest.isElytra()) {
            if (manual || switchBack.get()) {
                swapToChestplate(player);
            }
            return;
        }

        int slot = findElytra(inventory);
        if (slot < 0) {
            return;
        }
        if (moveToSlot.get() && slot >= 9) {
            int target = preferredHotbarSlot();
            swapSlots(inventory, slot, target);
            slot = target;
        }

        previousSlot = player.getSelectedSlot();
        elytraSlot = slot;
        previousChest = chest;
        if (slot < 9) {
            player.setSelectedSlot(slot);
        }
        armor[CHEST_ARMOR_SLOT] = inventory.getStack(slot);
        inventory.setStack(slot, chest);
        if (slot < 9) {
            player.setMainHandStack(inventory.getStack(slot));
        }

        if (switchBack.get()) {
            pendingRevert = true;
            revertTimer.reset();
        }
    }

    private void revert(ClientPlayerEntity player) {
        pendingRevert = false;
        ItemStack[] armor = player.getArmorItems();
        if (!armor[CHEST_ARMOR_SLOT].isElytra()) {
            return;
        }
        ItemStack elytra = armor[CHEST_ARMOR_SLOT];
        armor[CHEST_ARMOR_SLOT] = previousChest;
        if (elytraSlot >= 0) {
            player.getInventory().setStack(elytraSlot, elytra);
        }
        if (previousSlot >= 0) {
            player.setSelectedSlot(previousSlot);
        }
        if (player.getSelectedSlot() == elytraSlot) {
            player.setMainHandStack(player.getInventory().getStack(elytraSlot));
        }
        previousChest = ItemStack.EMPTY;
        elytraSlot = -1;
    }

    private void swapToChestplate(ClientPlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int slot = findChestplateSlot(inventory);
        if (slot < 0) {
            return;
        }
        ItemStack chestplate = inventory.getStack(slot);
        ItemStack elytra = player.getArmorItems()[CHEST_ARMOR_SLOT];
        player.getArmorItems()[CHEST_ARMOR_SLOT] = chestplate;
        inventory.setStack(slot, elytra);
        if (slot < 9) {
            player.setSelectedSlot(slot);
            player.setMainHandStack(inventory.getStack(slot));
        }
    }

    private boolean shouldSwapAutomatically(ClientPlayerEntity player) {
        ItemStack chest = player.getArmorItems()[CHEST_ARMOR_SLOT];
        PlayerInventory inventory = player.getInventory();
        if (player.isFallFlying()) {
            return !chest.isElytra() && findElytra(inventory) >= 0;
        }
        return switchBack.get() && chest.isElytra() && !findChestplate(inventory).isEmpty();
    }

    private int preferredHotbarSlot() {
        return MathUtil.clamp((int) Math.round(keybind.get()) - 1, 0, 8);
    }

    private static int findElytra(PlayerInventory inventory) {
        for (int i = 0; i < inventory.getMain().size(); i++) {
            if (inventory.getStack(i).isElytra()) {
                return i;
            }
        }
        return -1;
    }

    private static ItemStack findChestplate(PlayerInventory inventory) {
        int slot = findChestplateSlot(inventory);
        return slot < 0 ? ItemStack.EMPTY : inventory.getStack(slot);
    }

    private static int findChestplateSlot(PlayerInventory inventory) {
        for (int i = 0; i < inventory.getMain().size(); i++) {
            if (isChestplate(inventory.getStack(i))) {
                return i;
            }
        }
        return -1;
    }

    private static boolean isChestplate(ItemStack stack) {
        return stack.is("leather_chestplate") || stack.is("chainmail_chestplate")
                || stack.is("iron_chestplate") || stack.is("golden_chestplate")
                || stack.is("diamond_chestplate") || stack.is("netherite_chestplate");
    }

    private static void swapSlots(PlayerInventory inventory, int first, int second) {
        ItemStack a = inventory.getStack(first);
        ItemStack b = inventory.getStack(second);
        inventory.setStack(first, b);
        inventory.setStack(second, a);
    }

    private static boolean isUnbound(String binding) {
        return binding == null || binding.isBlank() || binding.equalsIgnoreCase("Unbound");
    }

    private static boolean matchesBinding(String binding, int key) {
        if (isUnbound(binding)) {
            return false;
        }
        String value = binding.trim();
        try {
            return Integer.parseInt(value) == key;
        } catch (NumberFormatException ignored) {
            // Named key binding, handled below.
        }
        String name = value.toUpperCase(Locale.ROOT)
                .replace("KEY.", "")
                .replace("KEY_", "")
                .replace(' ', '_');
        if (name.length() == 1) {
            char c = name.charAt(0);
            if (c >= 'A' && c <= 'Z') {
                return key == c;
            }
            if (c >= '0' && c <= '9') {
                return key == c;
            }
        }
        return switch (name) {
            case "SPACE" -> key == 32;
            case "ENTER" -> key == 257;
            case "TAB" -> key == 258;
            case "ESC", "ESCAPE" -> key == 256;
            case "LEFT_SHIFT", "LSHIFT" -> key == 340;
            case "LEFT_CONTROL", "LCTRL" -> key == 341;
            case "LEFT_ALT", "LALT" -> key == 342;
            default -> false;
        };
    }

    private void clearState() {
        requestPending = false;
        pendingRevert = false;
        previousSlot = -1;
        elytraSlot = -1;
        previousChest = ItemStack.EMPTY;
    }
}
