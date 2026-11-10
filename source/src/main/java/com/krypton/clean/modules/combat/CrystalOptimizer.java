package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.TargetManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.util.Timer;

import java.util.List;

/**
 * Krypton module: Crystal Optimizer
 * Original native class: dev.krypton.5d
 * Category: Combat
 * Confidence: inferred
 *
 * Drops dead end-crystal entities from the local world immediately instead of
 * waiting for the next entity removal packet. A short scan also catches
 * crystals that were marked dead before their removal packet arrived.
 */
public final class CrystalOptimizer extends Module {
    private final Timer scanTimer = new Timer();

    public CrystalOptimizer() {
        super("Crystal Optimizer", "Makes your crystals disappear faster client-side so you can place crystals faster", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !scanTimer.hasElapsed(100L)) {
            return;
        }

        List<Entity> nearby = world.getEntitiesInRange(player.getPos(), 16.0);
        for (Entity entity : nearby) {
            if (isCrystal(entity) && (!entity.isAlive() || entity.isRemoved() || entity.getHealth() <= 0.0f)) {
                removeCrystal(world, entity);
            }
        }
        scanTimer.reset();
    }

    @Override
    public void onEntityDeath(LivingEntity entity) {
        if (entity == null || !isCrystal(entity)) {
            return;
        }
        entity.setAlive(false);
        World world = MinecraftClient.getInstance().getWorld();
        if (world != null) {
            removeCrystal(world, entity);
        }
    }

    @Override
    public void onDisable() {
        scanTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void removeCrystal(World world, Entity entity) {
        world.getEntities().remove(entity);
        if (TargetManager.current() == entity) {
            TargetManager.setCurrent(null);
        }
    }

    private boolean isCrystal(Entity entity) {
        String name = entity.getDisplayName().toLowerCase();
        return name.contains("end_crystal") || name.contains("end crystal") || name.equals("crystal");
    }
}
