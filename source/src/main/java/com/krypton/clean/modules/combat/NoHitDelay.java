package com.krypton.clean.modules.combat;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.util.HashSet;
import java.util.Set;

/**
 * Krypton module: No Hit Delay
 * Original native class: dev.krypton.5t
 * Category: Combat
 *
 * Re-dispatches only attacks that actually intersect a target. Clicking at air
 * or at a solid block can be suppressed (with a whitelist for pass-through
 * blocks), which keeps the vanilla attack cooldown from being wasted on misses.
 *
 * Confidence: inferred
 */
public final class NoHitDelay extends Module {
    private static final double REACH = 3.5;
    private static final long ACTION_INTERVAL_MS = 50L;

    private final BoolSetting onlyItem = new BoolSetting("Only Item", false);
    private final ItemSetting item = new ItemSetting("Item", "minecraft:air");
    // Whether to stop hits directed to the air
    private final BoolSetting air = new BoolSetting("Air", false);
    // Whether to stop hits directed to blocks
    private final BoolSetting blocks = new BoolSetting("Blocks", false);
    private final TextSetting whitelistBlocks = new TextSetting("Whitelist Blocks", "");

    private final Timer actionTimer = new Timer();
    private boolean attackRequested;
    private boolean actionReady = true;

    public NoHitDelay() {
        super("No Hit Delay", "Doesn't let you miss your sword/axe hits", Category.COMBAT);
        registerSettings(onlyItem, item, air, blocks, whitelistBlocks);
    }

    @Override
    public void onEnable() {
        attackRequested = false;
        actionReady = true;
        actionTimer.reset();
    }

    @Override
    public void onDisable() {
        attackRequested = false;
        actionReady = false;
    }

    @Override
    public void onWorldLeave() {
        attackRequested = false;
    }

    @Override
    public void onMouse(int button, boolean pressed) {
        if (!isEnabled() || button != 0 || !pressed) {
            return;
        }
        attackRequested = true;
    }

    @Override
    public void onTick() {
        if (!isEnabled() || !attackRequested) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        World world = mc.getWorld();
        if (player == null || world == null || mc.getCurrentScreen() != null) {
            attackRequested = false;
            return;
        }
        if (!actionReady && !actionTimer.hasElapsed(ACTION_INTERVAL_MS)) {
            return;
        }
        attackRequested = false;
        actionReady = false;
        if (onlyItem.get() && !matchesConfiguredItem(player.getMainHandStack())) {
            actionTimer.reset();
            return;
        }

        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        Vec3d end = eye.add(look.multiply(REACH));
        BlockHit blockHit = world.raycast(eye, end, 0.2);
        Entity target = findTargetAlongRay(player, world, eye, end);
        Set<String> whitelist = parseWhitelist();

        if (target != null) {
            double targetDistance = eye.distanceTo(target.getPos().add(0.0, target.getEyeHeight() * 0.5, 0.0));
            if (!blockHit.isEmpty() && blocks.get() && !whitelist.contains(blockHit.state().getBlockId().path())
                    && eye.distanceTo(blockHit.hitPos()) < targetDistance) {
                actionTimer.reset();
                return;
            }
            InteractionManager.getInstance().attack(target);
            actionTimer.reset();
            return;
        }

        if (!blockHit.isEmpty() && blocks.get() && !whitelist.contains(blockHit.state().getBlockId().path())) {
            actionTimer.reset();
            return;
        }
        if (air.get()) {
            actionTimer.reset();
            return;
        }
        InteractionManager.getInstance().swingHand(true);
        actionTimer.reset();
    }

    private Entity findTargetAlongRay(ClientPlayerEntity player, World world, Vec3d eye, Vec3d end) {
        double length = eye.distanceTo(end);
        if (length < 1.0e-5) {
            return null;
        }
        Vec3d direction = end.subtract(eye).multiply(1.0 / length);
        Entity best = null;
        double bestDistance = length;
        for (Entity entity : world.getEntitiesInRange(eye, length)) {
            if (entity == player || !entity.isAlive()) {
                continue;
            }
            Box box = entity.getBox().expand(0.05);
            for (double distance = 0.0; distance <= length; distance += 0.2) {
                if (box.contains(eye.add(direction.multiply(distance)))) {
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        best = entity;
                    }
                    break;
                }
            }
        }
        return best;
    }

    private boolean matchesConfiguredItem(ItemStack held) {
        String configured = item.get();
        if (configured == null || configured.isBlank() || configured.equals("minecraft:air")) {
            return true;
        }
        String path = configured;
        int colon = path.indexOf(':');
        if (colon >= 0) {
            path = path.substring(colon + 1);
        }
        return held.is(path);
    }

    private Set<String> parseWhitelist() {
        Set<String> result = new HashSet<>();
        String text = whitelistBlocks.get();
        if (text == null || text.isBlank()) {
            return result;
        }
        for (String part : text.split(",")) {
            String value = part.trim().toLowerCase();
            if (value.isEmpty()) {
                continue;
            }
            int colon = value.indexOf(':');
            if (colon >= 0) {
                value = value.substring(colon + 1);
            }
            result.add(value);
        }
        return result;
    }
}
