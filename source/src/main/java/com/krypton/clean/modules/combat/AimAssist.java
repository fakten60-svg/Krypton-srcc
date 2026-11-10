package com.krypton.clean.modules.combat;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Aim Assist
 * Original native class: dev.krypton.5m
 * Category: Combat
 * Confidence: inferred
 *
 * Smoothly pulls the player's rotation towards a visible enemy. Target scans are
 * throttled and every filter is read from the module's own settings.
 */
public final class AimAssist extends Module {
    // Only work when specific hotbar slot is selected
    private final BoolSetting onlySlot = new BoolSetting("Only Slot", false);
    private final SliderSetting keybind = new SliderSetting("Keybind", 1.0, 0.0, 100.0, 1.0);
    // Only work when holding specific item
    private final BoolSetting onlyItem = new BoolSetting("Only Item", false);
    private final ItemSetting keybind2 = new ItemSetting("Keybind", "minecraft:air");
    // Only gets triggered if holding down left click
    private final BoolSetting onLeftClick = new BoolSetting("On Left Click", false);
    private final ModeSetting aimAt = new ModeSetting("Aim At", "Default", "Default");
    // Stops vertically assisting if already aiming at the entity, helps bypass anti-cheat
    private final BoolSetting stopAtTargetVert = new BoolSetting("Stop at Target Vert", false);
    // Stops horizontally assisting if already aiming at the entity, helps bypass anti-cheat
    private final BoolSetting stopAtTargetHoriz = new BoolSetting("Stop at Target Horiz", false);
    private final SliderSetting keybind3 = new SliderSetting("Keybind", 32.0, 0.0, 100.0, 1.0);
    private final SliderSetting keybind4 = new SliderSetting("Keybind", 180.0, 0.0, 100.0, 1.0);
    private final RangeSetting verticalSpeed = new RangeSetting("Vertical Speed", 0.0, 1.0, 0.0, 10.0, 0.1);
    private final RangeSetting horizontalSpeed = new RangeSetting("Horizontal Speed", 0.0, 1.0, 0.0, 10.0, 0.1);
    // Only target players within your FOV
    private final BoolSetting onlyInFOV = new BoolSetting("Only In FOV", false);
    // Only target players not behind blocks
    private final BoolSetting onlyIfExposed = new BoolSetting("Only If Exposed", false);
    // Doesn't target players in your friends list
    private final BoolSetting ignoreFriends = new BoolSetting("Ignore Friends", false);
    private final BoolSetting horizontal = new BoolSetting("Horizontal", false);
    private final BoolSetting keybind5 = new BoolSetting("Keybind", false);

    private final Timer retargetTimer = new Timer();
    private PlayerEntity target;

    public AimAssist() {
        super("Aim Assist", "Automatically aims at players for you", Category.COMBAT);
        registerSettings(onlySlot, keybind, onlyItem, keybind2, onLeftClick, aimAt, stopAtTargetVert, stopAtTargetHoriz, keybind3, keybind4, verticalSpeed, horizontalSpeed, onlyInFOV, onlyIfExposed, ignoreFriends, horizontal, keybind5);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !activationAllowed(client, player)) {
            target = null;
            return;
        }

        if (target == null || retargetTimer.hasElapsed(100L) || !isValidTarget(target, player, world)) {
            target = findTarget(player, world);
            retargetTimer.reset();
        }
        if (target == null) {
            return;
        }

        Vec3d aimPoint = aimPoint(target);
        Vec3d eyes = player.getEyePos();
        float desiredYaw = RotationUtil.yawTo(eyes, aimPoint);
        float desiredPitch = RotationUtil.pitchTo(eyes, aimPoint);
        float yawDelta = MathUtil.wrapDegrees(desiredYaw - player.getYaw());
        float pitchDelta = desiredPitch - player.getPitch();

        if (stopAtTargetHoriz.get() && Math.abs(yawDelta) < 1.5f) {
            yawDelta = 0.0f;
        }
        if (stopAtTargetVert.get() && Math.abs(pitchDelta) < 1.5f) {
            pitchDelta = 0.0f;
        }

        float newYaw = player.getYaw() + yawDelta * smoothing(horizontalSpeed);
        float newPitch = player.getPitch();
        if (!horizontal.get()) {
            newPitch += pitchDelta * smoothing(verticalSpeed);
        }
        newPitch = MathUtil.clamp(newPitch, -90.0f, 90.0f);
        player.setRotation(MathUtil.wrapDegrees(newYaw), newPitch);
    }

    @Override
    public void onDisable() {
        target = null;
        retargetTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private boolean activationAllowed(MinecraftClient client, ClientPlayerEntity player) {
        if (onLeftClick.get() && !client.isMouseDown(0)) {
            return false;
        }
        if (onlySlot.get() && player.getSelectedSlot() != MathUtil.clamp(keybind.getInt(), 0, 8)) {
            return false;
        }
        if (onlyItem.get()) {
            String item = normalizeItem(keybind2.get());
            if (!item.isEmpty() && !item.equals("air") && !player.isHolding(item)) {
                return false;
            }
        }
        return !keybind5.get() || client.isKeyDown(Math.max(1, keybind.getInt()));
    }

    private PlayerEntity findTarget(ClientPlayerEntity player, World world) {
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (PlayerEntity candidate : world.getPlayers()) {
            if (!isValidTarget(candidate, player, world)) {
                continue;
            }
            double distance = candidate.getPos().distanceTo(player.getPos());
            float yawTo = RotationUtil.yawTo(player.getEyePos(), candidate.getEyePos());
            double angle = Math.abs(MathUtil.wrapDegrees(yawTo - player.getYaw()));
            double score = distance + angle * 0.03;
            if (score < bestScore) {
                bestScore = score;
                best = candidate;
            }
        }
        return best;
    }

    private boolean isValidTarget(PlayerEntity candidate, ClientPlayerEntity self, World world) {
        if (candidate == null || candidate == self || !candidate.isAlive() || candidate.isInvisible()) {
            return false;
        }
        if (ignoreFriends.get() && FriendManager.isFriend(candidate)) {
            return false;
        }
        if (TeamManager.isTeammate(candidate)) {
            return false;
        }

        double range = MathUtil.clamp(keybind3.get(), 1.0, 64.0);
        if (candidate.getPos().squaredDistanceTo(self.getPos()) > range * range) {
            return false;
        }
        if (onlyInFOV.get() && !inFov(self, candidate)) {
            return false;
        }
        return !onlyIfExposed.get() || isExposed(self, candidate, world);
    }

    private boolean inFov(ClientPlayerEntity player, PlayerEntity candidate) {
        float yawTo = RotationUtil.yawTo(player.getEyePos(), candidate.getEyePos());
        double difference = Math.abs(MathUtil.wrapDegrees(yawTo - player.getYaw()));
        double fov = MathUtil.clamp(keybind4.get(), 0.0, 360.0);
        return fov >= 360.0 || difference <= fov * 0.5;
    }

    private boolean isExposed(ClientPlayerEntity player, PlayerEntity candidate, World world) {
        BlockHit hit = world.raycast(player.getEyePos(), candidate.getEyePos(), 0.2);
        return hit.isEmpty() || hit.hitPos().distanceTo(candidate.getEyePos()) < 0.5;
    }

    private Vec3d aimPoint(PlayerEntity entity) {
        if (aimAt.is("Body")) {
            return entity.getPos().add(0.0, entity.getHeight() * 0.5, 0.0);
        }
        if (aimAt.is("Feet")) {
            return entity.getPos();
        }
        return entity.getEyePos();
    }

    private float smoothing(RangeSetting setting) {
        double value = Math.max(setting.getLow(), setting.getHigh());
        return (float) MathUtil.clamp(value, 0.0, 1.0);
    }

    private String normalizeItem(String value) {
        if (value == null) {
            return "";
        }
        int colon = value.indexOf(':');
        return (colon >= 0 ? value.substring(colon + 1) : value).toLowerCase();
    }
}
