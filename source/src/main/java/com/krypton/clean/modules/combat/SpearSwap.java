package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Spear Swap
 * Original native class: dev.krypton.5z
 * Category: Combat
 *
 * Swaps to a spear on left click (with an attack-event fallback). Lunge gates
 * the swap on forward momentum; Sharpness is accepted as a preference but
 * cannot be verified because the clean ItemStack API has no enchantment data.
 * The legacy BoolSetting "Keybind" is used as a crouch-to-activate gate.
 *
 * Confidence: inferred
 */
public final class SpearSwap extends Module {
    private final BoolSetting lunge = new BoolSetting("Lunge", false);
    private final BoolSetting sharpness = new BoolSetting("Sharpness", false);
    private final BoolSetting onlySword = new BoolSetting("Only Sword", false);
    private final BoolSetting keybind = new BoolSetting("Keybind", false);
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 1.0, 0.0, 100.0, 1.0);

    private final Timer switchTimer = new Timer();
    private boolean pendingSwitch;
    private int previousSlot = -1;
    private int spearSlot = -1;
    private int swappedFrom = -1;
    private ItemStack previousMainHand = ItemStack.EMPTY;

    public SpearSwap() {
        super("Spear Swap", "Switches to a spear when attacking.", Category.COMBAT);
        registerSettings(lunge, sharpness, onlySword, keybind, switchBack, switchDelay);
    }

    @Override
    public void onEnable() {
        resetSwitch();
        switchTimer.reset();
    }

    @Override
    public void onDisable() {
        resetSwitch();
    }

    @Override
    public void onWorldLeave() {
        resetSwitch();
    }

    @Override
    public void onTick() {
        if (!isEnabled() || !pendingSwitch) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        if (player == null || mc.getWorld() == null) {
            resetSwitch();
            return;
        }
        if (!switchTimer.hasElapsed(Math.max(0L, (long) switchDelay.get()))) {
            return;
        }
        if (player.getSelectedSlot() == spearSlot && player.getMainHandStack().isSpear()) {
            if (swappedFrom >= 0) {
                swapSlots(player.getInventory(), swappedFrom, spearSlot);
            }
            if (previousSlot >= 0 && previousSlot != spearSlot) {
                player.setSelectedSlot(previousSlot);
            }
            ItemStack restored = player.getInventory().getStack(previousSlot);
            player.setMainHandStack(restored.isEmpty() ? previousMainHand : restored);
        }
        resetSwitch();
    }

    @Override
    public void onMouse(int button, boolean pressed) {
        if (!isEnabled() || button != 0 || !pressed) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        if (player == null || mc.getWorld() == null || mc.getCurrentScreen() != null) {
            return;
        }
        if (!canActivate(player)) {
            return;
        }
        selectSpear(player);
    }

    @Override
    public void onAttack(Entity entity) {
        if (!isEnabled() || entity == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        if (player == null || mc.getWorld() == null || player.getMainHandStack().isSpear()) {
            return;
        }
        if (!canActivate(player)) {
            return;
        }
        if (selectSpear(player)) {
            InteractionManager.getInstance().attack(entity);
        }
    }

    private boolean canActivate(ClientPlayerEntity player) {
        if (keybind.get() && !player.isSneaking()) {
            return false;
        }
        ItemStack held = player.getMainHandStack();
        if (held.isEmpty() || held.isSpear()) {
            return false;
        }
        if (onlySword.get() && !held.isSword()) {
            return false;
        }
        // Sharpness cannot be read from the clean ItemStack, so require a
        // sharpness-capable weapon class before swapping.
        if (sharpness.get() && !held.isSword() && !held.isAxe()) {
            return false;
        }
        if (lunge.get() && player.isOnGround() && !player.isSprinting()) {
            return false;
        }
        return true;
    }

    private boolean selectSpear(ClientPlayerEntity player) {
        if (pendingSwitch && player.getSelectedSlot() == spearSlot) {
            return true;
        }
        PlayerInventory inventory = player.getInventory();
        int slot = -1;
        for (int i = 0; i < inventory.getMain().size(); i++) {
            if (inventory.getStack(i).isSpear()) {
                slot = i;
                break;
            }
        }
        if (slot < 0) {
            return false;
        }
        previousSlot = player.getSelectedSlot();
        previousMainHand = player.getMainHandStack();
        if (slot < 9) {
            spearSlot = slot;
            swappedFrom = -1;
            player.setSelectedSlot(slot);
            player.setMainHandStack(inventory.getStack(slot));
        } else {
            spearSlot = previousSlot;
            swappedFrom = slot;
            swapSlots(inventory, slot, spearSlot);
            player.setSelectedSlot(spearSlot);
            player.setMainHandStack(inventory.getStack(spearSlot));
        }
        pendingSwitch = switchBack.get();
        switchTimer.reset();
        return true;
    }

    private static void swapSlots(PlayerInventory inventory, int first, int second) {
        ItemStack a = inventory.getStack(first);
        ItemStack b = inventory.getStack(second);
        inventory.setStack(first, b);
        inventory.setStack(second, a);
    }

    private void resetSwitch() {
        pendingSwitch = false;
        previousSlot = -1;
        spearSlot = -1;
        swappedFrom = -1;
        previousMainHand = ItemStack.EMPTY;
    }
}
