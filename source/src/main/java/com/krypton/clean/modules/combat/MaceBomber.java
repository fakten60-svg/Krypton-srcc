package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.TargetManager;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Mace Bomber
 * Original native class: dev.krypton.5X
 * Category: Combat
 *
 * Finds a target while gliding, aims the dive with the mace and attacks when the
 * player is close and descending. A blank key bind leaves the module always
 * armed; a named/numeric bind toggles the dive mode.
 *
 * Confidence: inferred
 */
public final class MaceBomber extends Module {
    private static final double SEARCH_RANGE = 48.0;
    private static final double ATTACK_RANGE = 4.2;

    // How to prioritize targets
    private final ModeSetting targetPriority = new ModeSetting("Target Priority", "Default", "Default");
    private final TextSetting keybind = new TextSetting("Keybind", "");
    // Don't target friends
    private final BoolSetting ignoreFriends = new BoolSetting("Ignore Friends", false);

    private final Timer attackTimer = new Timer();
    private boolean armed = true;
    private boolean keyDown;
    private boolean actionReady = true;

    public MaceBomber() {
        super("Mace Bomber", "Dive bomb targets with mace using elytra", Category.COMBAT);
        registerSettings(targetPriority, keybind, ignoreFriends);
    }

    @Override
    public void onEnable() {
        armed = true;
        keyDown = false;
        actionReady = true;
        attackTimer.reset();
    }

    @Override
    public void onDisable() {
        armed = false;
        keyDown = false;
        actionReady = false;
        TargetManager.setCurrent(null);
    }

    @Override
    public void onWorldLeave() {
        armed = true;
        TargetManager.setCurrent(null);
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled()) {
            return;
        }
        String binding = keybind.get();
        if (binding == null || binding.isBlank() || binding.equalsIgnoreCase("Unbound")) {
            return;
        }
        if (!matchesBinding(binding, key)) {
            return;
        }
        if (pressed && !keyDown) {
            armed = !armed;
        }
        keyDown = pressed;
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
            TargetManager.setCurrent(null);
            return;
        }
        if (mc.getCurrentScreen() != null || !armed) {
            return;
        }
        boolean usingElytra = player.isFallFlying() || player.getArmorItems()[2].isElytra();
        if (!usingElytra) {
            return;
        }

        PlayerEntity target = findTarget(player, world);
        TargetManager.setCurrent(target);
        if (target == null) {
            return;
        }

        Vec3d eye = player.getEyePos();
        Vec3d aim = target.getPos().add(0.0, target.getEyeHeight() * 0.5, 0.0);
        mc.setRotation(RotationUtil.yawTo(eye, aim), RotationUtil.pitchTo(eye, aim));

        double distance = player.getPos().distanceTo(target.getPos());
        if (distance > ATTACK_RANGE || mc.getAttackCooldown() < 0.9) {
            return;
        }
        boolean descending = player.getVelocity().y < 0.0 || player.getFallDistance() > 0.8;
        boolean aboveTarget = player.getPos().y > target.getPos().y;
        if (!(descending || aboveTarget) || (!actionReady && !attackTimer.hasElapsed(100L))) {
            return;
        }
        if (selectMace(player) && InteractionManager.getInstance().attack(target)) {
            actionReady = false;
            attackTimer.reset();
        }
    }

    private PlayerEntity findTarget(ClientPlayerEntity player, World world) {
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        double rangeSquared = SEARCH_RANGE * SEARCH_RANGE;
        String priority = targetPriority.get() == null ? "Default" : targetPriority.get().toLowerCase(Locale.ROOT);

        for (PlayerEntity other : world.getPlayers()) {
            if (other == player || !other.isAlive() || other.getHealth() <= 0.0f) {
                continue;
            }
            if (ignoreFriends.get() && FriendManager.isFriend(other)) {
                continue;
            }
            if (TeamManager.isTeammate(other)) {
                continue;
            }
            double distanceSquared = player.getPos().squaredDistanceTo(other.getPos());
            if (distanceSquared > rangeSquared) {
                continue;
            }
            double score = distanceSquared;
            if (priority.contains("health")) {
                score = other.getHealth();
            } else if (priority.contains("angle")) {
                Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
                Vec3d toTarget = other.getEyePos().subtract(player.getEyePos()).normalize();
                score = 1.0 - look.dot(toTarget);
            }
            if (score < bestScore) {
                bestScore = score;
                best = other;
            }
        }
        return best;
    }

    private boolean selectMace(ClientPlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        if (player.getMainHandStack().isMace()) {
            return true;
        }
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
        if (slot < 9) {
            player.setSelectedSlot(slot);
            player.setMainHandStack(inventory.getStack(slot));
            return true;
        }
        int hotbar = player.getSelectedSlot();
        ItemStack mace = inventory.getStack(slot);
        ItemStack current = inventory.getStack(hotbar);
        inventory.setStack(hotbar, mace);
        inventory.setStack(slot, current);
        player.setSelectedSlot(hotbar);
        player.setMainHandStack(mace);
        return true;
    }

    private static boolean matchesBinding(String binding, int key) {
        if (binding == null) {
            return false;
        }
        String value = binding.trim();
        if (value.isEmpty() || value.equalsIgnoreCase("Unbound")) {
            return false;
        }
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
}
