package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Jump Reset
 * Original native class: dev.krypton.5j
 * Category: Combat
 * Confidence: inferred
 *
 * Detects a fresh damage tick together with horizontal knockback and performs
 * a single jump reset. The health/hurt snapshots keep it from jumping every
 * tick while the knockback is still decaying.
 */
public final class AutoJumpReset extends Module {
    private final Timer jumpTimer = new Timer();
    private float lastHealth = -1.0f;
    private int lastHurtTime;

    public AutoJumpReset() {
        super("Auto Jump Reset", "Automatically jumps when taking knockback", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }

        float health = player.getHealth();
        int hurtTime = player.getHurtTime();
        boolean tookDamage = hurtTime > lastHurtTime
                || (lastHealth >= 0.0f && health < lastHealth);
        boolean knockedBack = player.getSpeed() > 0.12;

        if (tookDamage
                && knockedBack
                && player.isOnGround()
                && !player.isInWater()
                && !player.isInLava()
                && jumpTimer.hasElapsed(200L)) {
            Vec3d motion = player.getMotion();
            player.setMotion(new Vec3d(motion.x, 0.42, motion.z));
            player.setOnGround(false);
            jumpTimer.reset();
        }

        lastHealth = health;
        lastHurtTime = hurtTime;
    }

    @Override
    public void onDisable() {
        lastHealth = -1.0f;
        lastHurtTime = 0;
        jumpTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }
}
