package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: HitBox
 * Original native class: dev.krypton.5Y
 * Category: Combat
 *
 * Expands the client-side bounding boxes of other players. Original boxes are
 * cached so disabling the module or leaving the world restores them exactly.
 *
 * Confidence: inferred
 */
public final class HitBox extends Module {
    private static final long SCAN_INTERVAL_MS = 100L;
    private static final Color OUTLINE = new Color(255, 80, 80, 220);
    private static final Color FILL = new Color(255, 80, 80, 45);

    private final SliderSetting expand = new SliderSetting("Expand", 0.5, 0.0, 100.0, 1.0);
    private final BoolSetting enableRender = new BoolSetting("Enable Render", false);

    private final Map<Integer, Box> originalBoxes = new HashMap<>();
    private final Timer scanTimer = new Timer();
    private World trackedWorld;

    public HitBox() {
        super("HitBox", "Expands a player's hitbox.", Category.COMBAT);
        registerSettings(expand, enableRender);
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
        double amount = Math.max(0.0, expand.get());
        if (amount <= 0.0) {
            restoreAll();
            return;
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
            player.setBox(originalBoxes.get(id).expand(amount));
            seen.add(id);
        }
        removeMissing(world, seen);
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

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || !enableRender.get() || context == null) {
            return;
        }
        World world = context.world();
        if (world == null) {
            return;
        }
        ClientPlayerEntity self = MinecraftClient.getInstance().getPlayer();
        for (PlayerEntity player : world.getPlayers()) {
            if (player == self || !player.isAlive()) {
                continue;
            }
            context.drawBox(player.getBox(), OUTLINE, FILL, true, true);
        }
    }

    private void removeMissing(World world, Set<Integer> seen) {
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
