package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Mace Swap
 * Original native class: dev.krypton.5P
 * Category: Combat
 *
 * Swaps to a mace on left click (and again as a fallback from the attack event)
 * so the hit lands with the mace. Wind Burst is approximated as an airborne
 * gate and Breach as an armored-target gate because the clean item API does
 * not expose enchantments.
 *
 * Confidence: inferred
 */
public final class MaceSwap extends Module {
    private final BoolSetting windBurst = new BoolSetting("Wind Burst", false);
    private final BoolSetting breach = new BoolSetting("Breach", false);
    private final BoolSetting onlySword = new BoolSetting("Only Sword", false);
    private final BoolSetting onlyAxe = new BoolSetting("Only Axe", false);
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);

    private final Timer switchTimer = new Timer();
    private boolean pendingSwitch;
    private int previousSlot = -1;
    private int maceSlot = -1;
    private int swappedFrom = -1;
    private ItemStack previousMainHand = ItemStack.EMPTY;

    public MaceSwap() {
        super("Mace Swap", "Switches to a mace when attacking.", Category.COMBAT);
        registerSettings(windBurst, breach, onlySword, onlyAxe, switchBack, switchDelay);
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
        if (player.getSelectedSlot() == maceSlot && player.getMainHandStack().isMace()) {
            if (swappedFrom >= 0) {
                swapSlots(player.getInventory(), swappedFrom, maceSlot);
            }
            if (previousSlot >= 0 && previousSlot != maceSlot) {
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
        World world = mc.getWorld();
        if (player == null || world == null || mc.getCurrentScreen() != null) {
            return;
        }
        if (!canUseHeldItem(player)) {
            return;
        }
        if (windBurst.get() && player.isOnGround()) {
            return;
        }
        if (breach.get() && !hasArmoredTargetInFront(player, world)) {
            return;
        }
        selectMace(player);
    }

    @Override
    public void onAttack(Entity entity) {
        if (!isEnabled() || entity == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        if (player == null || mc.getWorld() == null || player.getMainHandStack().isMace()) {
            return;
        }
        if (!canUseHeldItem(player)) {
            return;
        }
        if (windBurst.get() && player.isOnGround()) {
            return;
        }
        if (breach.get()) {
            if (!(entity instanceof PlayerEntity target) || target.getArmorValue() <= 0) {
                return;
            }
        }
        if (selectMace(player)) {
            InteractionManager.getInstance().attack(entity);
        }
    }

    private boolean canUseHeldItem(ClientPlayerEntity player) {
        ItemStack held = player.getMainHandStack();
        if (held.isEmpty() || held.isMace()) {
            return false;
        }
        if (onlySword.get() || onlyAxe.get()) {
            return (onlySword.get() && held.isSword()) || (onlyAxe.get() && held.isAxe());
        }
        return true;
    }

    private boolean selectMace(ClientPlayerEntity player) {
        if (pendingSwitch && player.getSelectedSlot() == maceSlot) {
            return true;
        }
        PlayerInventory inventory = player.getInventory();
        int slot = -1;
        for (int i = 0; i < inventory.getMain().size(); i++) {
            if (inventory.getStack(i).isMace()) {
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
            maceSlot = slot;
            swappedFrom = -1;
            player.setSelectedSlot(slot);
            player.setMainHandStack(inventory.getStack(slot));
        } else {
            maceSlot = previousSlot;
            swappedFrom = slot;
            swapSlots(inventory, slot, maceSlot);
            player.setSelectedSlot(maceSlot);
            player.setMainHandStack(inventory.getStack(maceSlot));
        }
        pendingSwitch = switchBack.get();
        switchTimer.reset();
        return true;
    }

    private boolean hasArmoredTargetInFront(ClientPlayerEntity player, World world) {
        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        for (PlayerEntity other : world.getPlayers()) {
            if (other == player || !other.isAlive() || other.getArmorValue() <= 0) {
                continue;
            }
            Vec3d toTarget = other.getEyePos().subtract(eye);
            if (toTarget.length() > 4.5) {
                continue;
            }
            if (look.dot(toTarget.normalize()) > 0.55) {
                return true;
            }
        }
        return false;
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
        maceSlot = -1;
        swappedFrom = -1;
        previousMainHand = ItemStack.EMPTY;
    }
}
