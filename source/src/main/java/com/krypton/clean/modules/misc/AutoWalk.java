package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;

import java.util.Locale;

/**
 * Krypton module: Auto Walk
 * Original native class: dev.krypton.6B
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoWalk extends Module {
    // The direction to walk in
    private final ModeSetting direction = new ModeSetting("Direction", "Default", "Default");

    private static final double WALK_SPEED = 0.215;

    public AutoWalk() {
        super("Auto Walk", "Automatically walks in a chosen direction", Category.MISC);
        registerSettings(direction);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !player.isAlive() || client.getCurrentScreen() != null) {
            return;
        }

        String mode = direction.get() == null ? "Default" : direction.get().trim().toLowerCase(Locale.ROOT);
        double yawRadians = Math.toRadians(player.getYaw());
        double forwardX = -Math.sin(yawRadians) * WALK_SPEED;
        double forwardZ = Math.cos(yawRadians) * WALK_SPEED;
        double leftX = Math.cos(yawRadians) * WALK_SPEED;
        double leftZ = Math.sin(yawRadians) * WALK_SPEED;

        double velocityX = forwardX;
        double velocityZ = forwardZ;
        boolean faceTravelDirection = false;
        float travelYaw = player.getYaw();

        switch (mode) {
            case "north":
                velocityX = 0.0;
                velocityZ = -WALK_SPEED;
                travelYaw = 180.0f;
                faceTravelDirection = true;
                break;
            case "south":
                velocityX = 0.0;
                velocityZ = WALK_SPEED;
                travelYaw = 0.0f;
                faceTravelDirection = true;
                break;
            case "east":
                velocityX = WALK_SPEED;
                velocityZ = 0.0;
                travelYaw = -90.0f;
                faceTravelDirection = true;
                break;
            case "west":
                velocityX = -WALK_SPEED;
                velocityZ = 0.0;
                travelYaw = 90.0f;
                faceTravelDirection = true;
                break;
            case "backward":
            case "back":
                velocityX = -forwardX;
                velocityZ = -forwardZ;
                break;
            case "left":
                velocityX = leftX;
                velocityZ = leftZ;
                break;
            case "right":
                velocityX = -leftX;
                velocityZ = -leftZ;
                break;
            default:
                break;
        }

        if (faceTravelDirection) {
            player.setRotation(travelYaw, player.getPitch());
        }

        Vec3d motion = player.getVelocity();
        player.setVelocity(new Vec3d(velocityX, motion.y, velocityZ));
        player.setSprinting(true);
    }

    @Override
    public void onDisable() {
        stopWalking();
    }

    @Override
    public void onWorldLeave() {
        stopWalking();
    }

    private void stopWalking() {
        ClientPlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null) {
            return;
        }
        Vec3d motion = player.getVelocity();
        player.setVelocity(new Vec3d(0.0, motion.y, 0.0));
        player.setSprinting(false);
    }
}
