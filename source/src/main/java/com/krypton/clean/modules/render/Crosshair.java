package com.krypton.clean.modules.render;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;

/**
 * Krypton module: Crosshair
 * Original native class: dev.krypton.64
 * Category: Render
 *
 * Confidence: inferred
 *
 * Draws a replacement crosshair from simple rectangles and caches the entity
 * under the crosshair so the red-on-target and cooldown states stay stable.
 */
public final class Crosshair extends Module {
    // Empty space between the center and each arm
    private final SliderSetting gap = new SliderSetting("Gap", 0.0, 0.0, 100.0, 1.0);
    // Length of each arm
    private final SliderSetting length = new SliderSetting("Length", 4.0, 0.0, 100.0, 1.0);
    // Width of the arms
    private final SliderSetting thickness = new SliderSetting("Thickness", 1.0, 0.0, 100.0, 1.0);
    private final TextSetting keybind = new TextSetting("Keybind", "");
    // Black outline so the crosshair reads on bright backgrounds
    private final BoolSetting outline = new BoolSetting("Outline", false);
    // Square dot in the middle of the crosshair
    private final BoolSetting centerDot = new BoolSetting("Center Dot", false);
    // Drops the top arm for a T-style crosshair
    private final BoolSetting tShaped = new BoolSetting("T-Shaped", false);
    // Turns the crosshair red while aiming at an entity
    private final BoolSetting redOnTarget = new BoolSetting("Red On Target", false);
    // Attack cooldown bar under the crosshair
    private final BoolSetting showCooldown = new BoolSetting("Show Cooldown", false);
    // Draw progress while charging a bow, crossbow or trident
    private final BoolSetting showCharge = new BoolSetting("Show Charge", false);

    private final Timer targetTimer = new Timer();
    private Entity target;
    private double attackCooldown = 1.0;

    public Crosshair() {
        super("Crosshair", "Replaces the vanilla crosshair with a customizable one", Category.RENDER);
        registerSettings(gap, length, thickness, keybind, outline, centerDot, tShaped, redOnTarget, showCooldown, showCharge);
    }

    @Override
    public void onEnable() {
        target = null;
        targetTimer.reset();
    }

    @Override
    public void onDisable() {
        target = null;
    }

    @Override
    public void onWorldLeave() {
        target = null;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null) {
            target = null;
            return;
        }
        attackCooldown = client.getAttackCooldown();
        if (!targetTimer.hasElapsed(50L)) {
            return;
        }
        targetTimer.reset();
        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        Entity best = null;
        double bestDistance = 4.0;
        for (Entity entity : world.getEntitiesInRange(eye, 4.0)) {
            if (entity == null || entity == player || !entity.isAlive()) {
                continue;
            }
            Vec3d toEntity = entity.getEyePos().subtract(eye);
            double distance = toEntity.length();
            if (distance < 0.05 || distance > bestDistance) {
                continue;
            }
            if (toEntity.normalize().dot(look) < 0.995) {
                continue;
            }
            BlockHit hit = world.raycast(eye, eye.add(look.multiply(distance)), 0.05);
            if (hit != null && !hit.isEmpty() && hit.hitPos() != null
                    && hit.hitPos().distanceTo(eye) < distance - 0.2) {
                continue;
            }
            best = entity;
            bestDistance = distance;
        }
        target = best;
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || context == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui() || client.getCurrentScreen() != null || client.getPlayer() == null) {
            return;
        }
        float centerX = context.screenWidth() * 0.5f;
        float centerY = context.screenHeight() * 0.5f;
        float armGap = MathUtil.clamp(gap.getFloat(), 0.0f, 100.0f);
        float armLength = MathUtil.clamp(length.getFloat(), 1.0f, 40.0f);
        float armThickness = MathUtil.clamp(thickness.getFloat(), 1.0f, 6.0f);
        Color crossColor = target != null && redOnTarget.get()
                ? new Color(255, 65, 65)
                : new Color(245, 245, 250);
        Color outlineColor = new Color(0, 0, 0, 170);

        // Left and right arms.
        drawRect(context, centerX - armGap - armLength, centerY - armThickness * 0.5f,
                armLength, armThickness, crossColor, outlineColor);
        drawRect(context, centerX + armGap, centerY - armThickness * 0.5f,
                armLength, armThickness, crossColor, outlineColor);
        // Bottom arm.
        drawRect(context, centerX - armThickness * 0.5f, centerY + armGap,
                armThickness, armLength, crossColor, outlineColor);
        // Top arm, unless this is a T-shaped crosshair.
        if (!tShaped.get()) {
            drawRect(context, centerX - armThickness * 0.5f, centerY - armGap - armLength,
                    armThickness, armLength, crossColor, outlineColor);
        }
        if (centerDot.get()) {
            float dotSize = Math.max(2.0f, armThickness + 1.0f);
            drawRect(context, centerX - dotSize * 0.5f, centerY - dotSize * 0.5f,
                    dotSize, dotSize, crossColor, outlineColor);
        }

        float barY = centerY + armGap + armLength + 5.0f;
        if (showCooldown.get()) {
            drawBar(context, centerX - 21.0f, barY, 42.0f, 3.0f,
                    (float) MathUtil.clamp(attackCooldown, 0.0, 1.0),
                    new Color(80, 255, 120), new Color(255, 90, 70));
            barY += 7.0f;
        }
        if (showCharge.get()) {
            PlayerEntity player = client.getPlayer();
            ItemStack active = player.getActiveItem();
            if (active != null && !active.isEmpty()) {
                int maxTicks = chargeTicks(active);
                if (maxTicks > 0) {
                    float progress = MathUtil.clamp(player.getTicksUsingItem() / (float) maxTicks, 0.0f, 1.0f);
                    drawBar(context, centerX - 21.0f, barY, 42.0f, 3.0f, progress,
                            new Color(80, 220, 255), new Color(60, 90, 150));
                }
            }
        }
    }

    private int chargeTicks(ItemStack stack) {
        if (stack.isBow()) {
            return 20;
        }
        if (stack.isCrossbow()) {
            return 25;
        }
        if (stack.isTrident()) {
            return 10;
        }
        return 0;
    }

    private void drawBar(RenderContext context, float x, float y, float width, float height,
                         float progress, Color filled, Color empty) {
        context.draw2DRect(x, y, width, height, new Color(0, 0, 0, 150));
        context.draw2DRect(x, y, width * progress, height, filled);
        context.draw2DRect(x + width * progress, y, width * (1.0f - progress), height,
                new Color(empty.getRed(), empty.getGreen(), empty.getBlue(), 180));
        context.draw2DOutline(x - 1.0f, y - 1.0f, width + 2.0f, height + 2.0f,
                new Color(0, 0, 0, 190), 1.0f);
    }

    private void drawRect(RenderContext context, float x, float y, float width, float height,
                          Color color, Color outline) {
        if (this.outline.get()) {
            context.draw2DRect(x - 1.0f, y - 1.0f, width + 2.0f, height + 2.0f, outline);
        }
        context.draw2DRect(x, y, width, height, color);
    }
}
