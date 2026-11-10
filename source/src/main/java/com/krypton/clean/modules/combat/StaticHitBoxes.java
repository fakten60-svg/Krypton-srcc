package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Static HitBoxes
 * Original native class: dev.krypton.5E
 * Category: Combat
 *
 * Applies a fixed client-side box expansion to other players. This is the
 * settings-free variant of HitBox and restores every cached base box when it is
 * disabled or the world changes.
 *
 * Confidence: inferred
 */
public final class StaticHitBoxes extends Module {
    private static final double EXPANSION = 0.1;
    private static final long SCAN_INTERVAL_MS = 100L;

    private final Map<Integer, Box> originalBoxes = new HashMap<>();
    private final Timer scanTimer = new Timer();
    private World trackedWorld;

    public StaticHitBoxes() {
        super("Static HitBoxes", "Expands a Player's Hitbox", Category.COMBAT);
    }

    @Override
    public void onEnable() {
        scanTimer.reset();
    }

    @Override
    public void onDisable() {
        restoreAll();
    }

    @Override
    public void onWorldLeave() {
        restoreAll();
        trackedWorld = null;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity self = mc.getPlayer();
        World world = mc.getWorld();
        if (self == null || world == null) {
            restoreAll();
            return;
        }
        if (trackedWorld != world) {
            restoreAll();
            trackedWorld = world;
        }
        if (!scanTimer.hasElapsed(SCAN_INTERVAL_MS)) {
            return;
        }
        scanTimer.reset();

        Set<Integer> seen = new HashSet<>();
        for (PlayerEntity player : world.getPlayers()) {
            if (player == self || !player.isAlive()) {
                continue;
            }
            int id = player.getId();
            originalBoxes.putIfAbsent(id, player.getBox());
            player.setBox(originalBoxes.get(id).expand(EXPANSION));
            seen.add(id);
        }
        originalBoxes.entrySet().removeIf(entry -> {
            if (seen.contains(entry.getKey())) {
                return false;
            }
            Entity entity = world.getEntityById(entry.getKey());
            if (entity != null) {
                entity.setBox(entry.getValue());
            }
            return true;
        });
    }

    @Override
    public void onEntityRemove(Entity entity) {
        if (entity == null) {
            return;
        }
        Box original = originalBoxes.remove(entity.getId());
        if (original != null) {
            entity.setBox(original);
        }
    }

    private void restoreAll() {
        World world = trackedWorld != null ? trackedWorld : MinecraftClient.getInstance().getWorld();
        if (world != null) {
            for (Map.Entry<Integer, Box> entry : originalBoxes.entrySet()) {
                Entity entity = world.getEntityById(entry.getKey());
                if (entity != null) {
                    entity.setBox(entry.getValue());
                }
            }
        }
        originalBoxes.clear();
    }
}
