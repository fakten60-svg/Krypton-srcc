package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Shield Breaker
 * Original native class: dev.krypton.5x
 * Category: Combat
 *
 * Switches to an axe and attacks nearby players that are actively blocking.
 * With an unbound activate key the module works automatically; otherwise the
 * key acts as a hold-to-enable gate.
 *
 * Confidence: inferred
 */
public final class ShieldBreaker extends Module {
    private static final double TARGET_RANGE = 4.5;

    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    // Switches back to the slot
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);

    private final Timer attackTimer = new Timer();
    private final Timer switchTimer = new Timer();
    private boolean keyHeld;
    private boolean pendingSwitch;
    private boolean actionReady = true;
    private int previousSlot = -1;
    private int weaponSlot = -1;
    private int swappedFrom = -1;
    private ItemStack previousMainHand = ItemStack.EMPTY;

    public ShieldBreaker() {
        super("Shield Breaker", "Automatically breaks opponents shield", Category.COMBAT);
        registerSettings(mode, activateKey, switchBack, switchDelay);
    }

    @Override
    public void onEnable() {
        keyHeld = false;
        actionReady = true;
        resetSwitch();
        attackTimer.reset();
    }

    @Override
    public void onDisable() {
        keyHeld = false;
        actionReady = false;
        resetSwitch();
    }

    @Override
    public void onWorldLeave() {
        keyHeld = false;
        resetSwitch();
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled()) {
            return;
        }
        if (matchesBinding(activateKey.get(), key)) {
            keyHeld = pressed;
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
            resetSwitch();
            return;
        }

        if (pendingSwitch && switchTimer.hasElapsed(Math.max(0L, (long) switchDelay.get()))) {
            revert(player);
        }
        if (mc.getCurrentScreen() != null) {
            return;
        }
        boolean automatic = isUnbound(activateKey.get());
        if (!automatic && !keyHeld) {
            return;
        }

        PlayerEntity target = findShieldedTarget(player, world);
        if (target == null) {
            return;
        }
        if (!selectWeapon(player)) {
            return;
        }
        if (mc.getAttackCooldown() < 0.9 || (!actionReady && !attackTimer.hasElapsed(100L))) {
            return;
        }
        if (InteractionManager.getInstance().attack(target)) {
            actionReady = false;
            attackTimer.reset();
            if (switchBack.get()) {
                pendingSwitch = true;
                switchTimer.reset();
            }
        }
    }

    private PlayerEntity findShieldedTarget(ClientPlayerEntity player, World world) {
        PlayerEntity best = null;
        double bestDistance = TARGET_RANGE * TARGET_RANGE;
        for (PlayerEntity other : world.getPlayers()) {
            if (other == player || !other.isAlive() || other.getHealth() <= 0.0f || !other.isShielded()) {
                continue;
            }
            if (FriendManager.isFriend(other) || TeamManager.isTeammate(other)) {
                continue;
            }
            double distance = player.getPos().squaredDistanceTo(other.getPos());
            if (distance <= bestDistance) {
                bestDistance = distance;
                best = other;
            }
        }
        return best;
    }

    private boolean selectWeapon(ClientPlayerEntity player) {
        ItemStack held = player.getMainHandStack();
        if (usesSword() ? held.isSword() : held.isAxe()) {
            return true;
        }
        PlayerInventory inventory = player.getInventory();
        int slot = -1;
        for (int i = 0; i < inventory.getMain().size(); i++) {
            ItemStack stack = inventory.getStack(i);
            if (usesSword() ? stack.isSword() : stack.isAxe()) {
                slot = i;
                break;
            }
        }
        if (slot < 0) {
            return false;
        }
        if (previousSlot < 0) {
            previousSlot = player.getSelectedSlot();
            previousMainHand = player.getMainHandStack();
        }
        if (slot < 9) {
            weaponSlot = slot;
            swappedFrom = -1;
            player.setSelectedSlot(slot);
            player.setMainHandStack(inventory.getStack(slot));
        } else {
            weaponSlot = player.getSelectedSlot();
            swappedFrom = slot;
            swapSlots(inventory, slot, weaponSlot);
            player.setSelectedSlot(weaponSlot);
            player.setMainHandStack(inventory.getStack(weaponSlot));
        }
        return true;
    }

    private boolean usesSword() {
        return mode.get() != null && mode.get().toLowerCase(Locale.ROOT).contains("sword");
    }

    private void revert(ClientPlayerEntity player) {
        if (player.getSelectedSlot() == weaponSlot) {
            if (swappedFrom >= 0) {
                swapSlots(player.getInventory(), swappedFrom, weaponSlot);
            }
            if (previousSlot >= 0 && previousSlot != weaponSlot) {
                player.setSelectedSlot(previousSlot);
            }
            ItemStack restored = player.getInventory().getStack(previousSlot);
            player.setMainHandStack(restored.isEmpty() ? previousMainHand : restored);
        }
        resetSwitch();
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
            if ((c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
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

    private void resetSwitch() {
        pendingSwitch = false;
        previousSlot = -1;
        weaponSlot = -1;
        swappedFrom = -1;
        previousMainHand = ItemStack.EMPTY;
    }
}
