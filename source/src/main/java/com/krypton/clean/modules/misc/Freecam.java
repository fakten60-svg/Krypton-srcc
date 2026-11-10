package com.krypton.clean.modules.misc;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.RotationUtil;

/**
 * Krypton module: Freecam
 * Original native class: dev.krypton.63
 * Category: Misc
 * Confidence: inferred
 */
public final class Freecam extends Module {
    private static final int KEY_W = 87;
    private static final int KEY_A = 65;
    private static final int KEY_S = 83;
    private static final int KEY_D = 68;
    private static final int KEY_SPACE = 32;
    private static final int KEY_LEFT_SHIFT = 340;
    private static final int KEY_UP = 265;
    private static final int KEY_DOWN = 264;
    private static final int KEY_LEFT = 263;
    private static final int KEY_RIGHT = 262;

    private final SliderSetting speed = new SliderSetting("Speed", 1.0, 0.0, 100.0, 1.0);
    // Keeps the player moving if you enter freecam while holding a movement key
    private final BoolSetting continueWalking = new BoolSetting("Continue Walking", false);

    private Vec3d cameraPos = new Vec3d(0, 0, 0);
    private float cameraYaw;
    private float cameraPitch;
    private boolean active;

    public Freecam() {
        super("Freecam", "Lets you move freely around the world without actually moving", Category.MISC);
        registerSettings(speed, continueWalking);
    }

    @Override
    public void onEnable() {
        active = false;
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player != null) {
            capture(player);
        }
    }

    @Override
    public void onDisable() {
        active = false;
    }

    @Override
    public void onWorldLeave() {
        active = false;
        cameraPos = new Vec3d(0, 0, 0);
        cameraYaw = 0.0f;
        cameraPitch = 0.0f;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.getPlayer();
        if (player == null) {
            active = false;
            return;
        }
        if (!active) {
            capture(player);
        }

        double step = Math.max(0.0, speed.get() * 0.25);
        double forwardInput = (client.isKeyDown(KEY_W) ? 1.0 : 0.0) - (client.isKeyDown(KEY_S) ? 1.0 : 0.0);
        double strafeInput = (client.isKeyDown(KEY_D) ? 1.0 : 0.0) - (client.isKeyDown(KEY_A) ? 1.0 : 0.0);
        double verticalInput = (client.isKeyDown(KEY_SPACE) ? 1.0 : 0.0)
                - (client.isKeyDown(KEY_LEFT_SHIFT) ? 1.0 : 0.0);

        Vec3d forward = RotationUtil.lookVector(cameraYaw, 0.0f).normalize();
        Vec3d right = new Vec3d(-forward.z, 0.0, forward.x);
        Vec3d movement = forward.multiply(forwardInput).add(right.multiply(strafeInput));
        if (movement.horizontalLength() > 1.0e-6) {
            movement = movement.normalize().multiply(step);
        }
        cameraPos = cameraPos.add(movement.x, verticalInput * step, movement.z);

        float turn = 3.0f;
        if (client.isKeyDown(KEY_LEFT)) {
            cameraYaw -= turn;
        }
        if (client.isKeyDown(KEY_RIGHT)) {
            cameraYaw += turn;
        }
        if (client.isKeyDown(KEY_UP)) {
            cameraPitch -= turn;
        }
        if (client.isKeyDown(KEY_DOWN)) {
            cameraPitch += turn;
        }
        cameraYaw = MathUtil.wrapDegrees(cameraYaw);
        cameraPitch = MathUtil.clamp(cameraPitch, -89.0f, 89.0f);

        if (!continueWalking.get()) {
            player.setMotion(new Vec3d(0, 0, 0));
        }
    }

    public Vec3d getCameraPos() {
        return cameraPos;
    }

    public float getCameraYaw() {
        return cameraYaw;
    }

    public float getCameraPitch() {
        return cameraPitch;
    }

    public boolean isActive() {
        return active;
    }

    public void setCameraRotation(float yaw, float pitch) {
        cameraYaw = MathUtil.wrapDegrees(yaw);
        cameraPitch = MathUtil.clamp(pitch, -89.0f, 89.0f);
    }

    private void capture(PlayerEntity player) {
        cameraPos = player.getEyePos();
        cameraYaw = player.getYaw();
        cameraPitch = player.getPitch();
        active = true;
    }
}
