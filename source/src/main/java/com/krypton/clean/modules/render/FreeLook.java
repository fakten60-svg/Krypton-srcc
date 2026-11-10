package com.krypton.clean.modules.render;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;

import java.awt.Color;
import java.util.Locale;

/**
 * Krypton module: Free Look
 * Original native class: dev.krypton.6p
 * Category: Render
 *
 * Confidence: inferred
 *
 * The clean API exposes only the player rotation, not a separate camera
 * transform or mouse delta. Free look therefore uses a cached camera rotation
 * that is driven by the arrow keys and restored when the hold key or module is
 * released. A small compass indicator shows the current free camera heading.
 */
public final class FreeLook extends Module {
    private static final int HOLD_KEY = 342; // left alt fallback for hold mode
    private static final int KEY_LEFT = 263;
    private static final int KEY_RIGHT = 264;
    private static final int KEY_UP = 265;
    private static final int KEY_DOWN = 266;

    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    // The higher the sensitivity, the higher the rotation speed
    private final SliderSetting sensitivity = new SliderSetting("Sensitivity", 3.0, 0.0, 100.0, 1.0);
    // Linear interpolation to use for rotation
    private final ModeSetting arrowLerp = new ModeSetting("Arrow Lerp", "Default", "Default");
    // Lets the camera clip through walls to reveal caves and structures
    private final BoolSetting lookThroughWalls = new BoolSetting("Look Through Walls", false);
    // Allows you to use arrow keys on your Keyboard
    private final BoolSetting arrowKeys = new BoolSetting("Arrow Keys", false);
    // Rotation speed when using keys
    private final SliderSetting arrowSpeed = new SliderSetting("Arrow Speed", 1.0, 0.0, 100.0, 1.0);
    // Inverts arrow rotation logic
    private final BoolSetting invertKeyLogic = new BoolSetting("Invert Key Logic", false);
    // Free look is only active while the keybind is held
    private final BoolSetting holdMode = new BoolSetting("Hold Mode", false);

    private float savedYaw;
    private float savedPitch;
    private float freeYaw;
    private float freePitch;
    private float targetYaw;
    private float targetPitch;
    private boolean rotationSaved;
    private boolean rotatedByModule;
    private boolean holdPressed;
    private boolean active;

    public FreeLook() {
        super("Free Look", "Allows you to look around you without moving your head", Category.RENDER);
        registerSettings(mode, sensitivity, arrowLerp, lookThroughWalls, arrowKeys, arrowSpeed, invertKeyLogic, holdMode);
    }

    @Override
    public void onEnable() {
        ClientPlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player != null) {
            savedYaw = player.getYaw();
            savedPitch = player.getPitch();
            freeYaw = savedYaw;
            freePitch = savedPitch;
            targetYaw = savedYaw;
            targetPitch = savedPitch;
            rotationSaved = true;
        }
        holdPressed = false;
        rotatedByModule = false;
        active = !usesHoldMode();
    }

    @Override
    public void onDisable() {
        restoreRotation();
        active = false;
        holdPressed = false;
        rotatedByModule = false;
        rotationSaved = false;
    }

    @Override
    public void onWorldLeave() {
        restoreRotation();
        active = false;
        rotationSaved = false;
        rotatedByModule = false;
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (key == HOLD_KEY) {
            holdPressed = pressed;
            if (pressed && usesHoldMode()) {
                ClientPlayerEntity player = MinecraftClient.getInstance().getPlayer();
                if (player != null) {
                    savedYaw = player.getYaw();
                    savedPitch = player.getPitch();
                    freeYaw = savedYaw;
                    freePitch = savedPitch;
                    targetYaw = savedYaw;
                    targetPitch = savedPitch;
                    rotationSaved = true;
                }
            }
        }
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
        boolean shouldBeActive = !usesHoldMode() || holdPressed;
        if (!shouldBeActive) {
            if (active) {
                restoreRotation();
                active = false;
            }
            return;
        }
        if (!active) {
            if (!rotationSaved) {
                savedYaw = player.getYaw();
                savedPitch = player.getPitch();
                rotationSaved = true;
            }
            freeYaw = player.getYaw();
            freePitch = player.getPitch();
            targetYaw = freeYaw;
            targetPitch = freePitch;
            active = true;
        }
        if (!arrowKeys.get()) {
            // With no camera hook the player rotation is the camera. Keep it in
            // sync so mouse look still works while free look is idle.
            targetYaw = player.getYaw();
            targetPitch = player.getPitch();
            freeYaw = targetYaw;
            freePitch = targetPitch;
            return;
        }
        float speed = MathUtil.clamp(arrowSpeed.getFloat(), 0.05f, 100.0f)
                * MathUtil.clamp(sensitivity.getFloat(), 0.05f, 100.0f) * 0.25f;
        boolean invert = invertKeyLogic.get();
        boolean left = client.isKeyDown(KEY_LEFT);
        boolean right = client.isKeyDown(KEY_RIGHT);
        boolean up = client.isKeyDown(KEY_UP);
        boolean down = client.isKeyDown(KEY_DOWN);
        boolean input = left || right || up || down;
        if (input) {
            if (left) {
                targetYaw += invert ? -speed : speed;
            }
            if (right) {
                targetYaw -= invert ? -speed : speed;
            }
            if (up) {
                targetPitch += invert ? speed : -speed;
            }
            if (down) {
                targetPitch -= invert ? speed : -speed;
            }
            targetPitch = MathUtil.clamp(targetPitch, -89.0f, 89.0f);
            targetYaw = MathUtil.wrapDegrees(targetYaw);
            float blend = arrowLerp == null || arrowLerp.get() == null
                    || arrowLerp.get().toLowerCase(Locale.ROOT).contains("instant")
                    ? 1.0f
                    : MathUtil.clamp(sensitivity.getFloat() * 0.08f, 0.08f, 0.7f);
            freeYaw = MathUtil.lerp(freeYaw, targetYaw, blend);
            freePitch = MathUtil.lerp(freePitch, targetPitch, blend);
            player.setRotation(MathUtil.wrapDegrees(freeYaw), MathUtil.clamp(freePitch, -89.0f, 89.0f));
            rotatedByModule = true;
        } else {
            // Let normal mouse look update the cached direction while idle.
            targetYaw = player.getYaw();
            targetPitch = player.getPitch();
            freeYaw = targetYaw;
            freePitch = targetPitch;
        }
    }

    private boolean usesHoldMode() {
        return holdMode.get() || (mode.get() != null && mode.get().toLowerCase(Locale.ROOT).contains("hold"));
    }

    private void restoreRotation() {
        if (!rotationSaved || !rotatedByModule) {
            return;
        }
        ClientPlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player != null) {
            player.setRotation(savedYaw, savedPitch);
        }
        rotatedByModule = false;
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || context == null || !active) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui() || client.getCurrentScreen() != null) {
            return;
        }
        float centerX = context.screenWidth() * 0.5f;
        float y = 18.0f;
        Color accent = lookThroughWalls.get() ? new Color(255, 190, 80) : new Color(0, 205, 255);
        float radius = 12.0f;
        int segments = 24;
        for (int i = 0; i < segments; i++) {
            double a1 = Math.PI * 2.0 * i / segments;
            double a2 = Math.PI * 2.0 * (i + 1) / segments;
            context.draw2DLine(centerX + (float) Math.cos(a1) * radius, y + (float) Math.sin(a1) * radius,
                    centerX + (float) Math.cos(a2) * radius, y + (float) Math.sin(a2) * radius,
                    new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 150), 1.0f);
        }
        double radians = Math.toRadians(freeYaw);
        float dirX = (float) -Math.sin(radians) * radius;
        float dirY = (float) Math.cos(radians) * radius;
        context.draw2DLine(centerX, y, centerX + dirX, y + dirY, accent, 2.0f);
        context.draw2DRect(centerX - 1.5f, y - 1.5f, 3.0f, 3.0f, accent);
        context.draw2DText(String.format(Locale.ROOT, "FREE LOOK  %.0f / %.0f", freeYaw, freePitch),
                centerX + radius + 6.0f, y - 4.0f, new Color(235, 235, 240), 1.0f, true);
    }
}
