package com.krypton.clean.modules.render;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Krypton module: Jump Circles
 * Original native class: dev.krypton.65
 * Category: Render
 *
 * Confidence: inferred
 *
 * A small pool of ring effects is created when the player leaves the ground.
 * Each ring expands/fades only while it is inside its configured live time and
 * the pool is capped so a long session cannot grow without bound.
 */
public final class JumpCircles extends Module {
    private static final int MAX_CIRCLES = 24;
    private static final char[] RING_TEXT = {'K', 'R', 'Y', 'P', 'T', 'O', 'N', '*'};

    // How long circles last in seconds
    private final SliderSetting liveTime = new SliderSetting("Live Time", 1.0, 0.0, 100.0, 1.0);
    // Circle scale percentage
    private final SliderSetting scale = new SliderSetting("Scale", 55.0, 0.0, 100.0, 1.0);
    private final SliderSetting alpha = new SliderSetting("Alpha", 150.0, 0.0, 100.0, 1.0);
    // Rotation speed in degrees per second
    private final SliderSetting spinSpeed = new SliderSetting("Spin Speed", 60.0, 0.0, 100.0, 1.0);
    // Fade the circle over its lifetime
    private final BoolSetting fadeOut = new BoolSetting("Fade Out", false);
    // Shrink the circle before it disappears
    private final BoolSetting shrink = new BoolSetting("Shrink", false);

    private final List<Circle> circles = new ArrayList<>();
    private boolean wasOnGround = true;

    public JumpCircles() {
        super("Jump Circles", "Renders text ring at jump positions", Category.RENDER);
        registerSettings(liveTime, scale, alpha, spinSpeed, fadeOut, shrink);
    }

    @Override
    public void onEnable() {
        circles.clear();
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        wasOnGround = player == null || player.isOnGround();
    }

    @Override
    public void onDisable() {
        circles.clear();
    }

    @Override
    public void onWorldLeave() {
        circles.clear();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null) {
            return;
        }
        long now = System.nanoTime();
        long lifetime = (long) (liveSeconds() * 1_000_000_000.0);
        Iterator<Circle> iterator = circles.iterator();
        while (iterator.hasNext()) {
            if (now - iterator.next().created > lifetime) {
                iterator.remove();
            }
        }
        boolean onGround = player.isOnGround();
        if (wasOnGround && !onGround && player.getVelocity().y > 0.08) {
            if (circles.size() >= MAX_CIRCLES) {
                circles.remove(0);
            }
            float phase = (float) ((now & 0xFFFFL) / 65535.0 * Math.PI * 2.0);
            circles.add(new Circle(player.getPos(), now, phase));
        }
        wasOnGround = onGround;
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null || circles.isEmpty()) {
            return;
        }
        int baseAlpha = MathUtil.clamp(alpha.getInt(), 0, 255);
        if (baseAlpha <= 0) {
            return;
        }
        long now = System.nanoTime();
        double lifetime = liveSeconds();
        float baseRadius = MathUtil.clamp(scale.getFloat(), 1.0f, 200.0f) / 100.0f * 1.6f;
        if (baseRadius <= 0.01f) {
            return;
        }
        double seconds = now / 1_000_000_000.0;
        double rotation = Math.toRadians(spinSpeed.getFloat()) * seconds;
        float textScale = MathUtil.clamp(baseRadius * 0.42f, 0.18f, 0.65f);
        for (Circle circle : circles) {
            double age = (now - circle.created) / 1_000_000_000.0;
            float progress = (float) MathUtil.clamp(age / lifetime, 0.0, 1.0);
            if (progress >= 1.0f) {
                continue;
            }
            float radius = shrink.get() ? baseRadius * (1.0f - progress) : baseRadius;
            if (radius < 0.03f) {
                continue;
            }
            float fade = fadeOut.get() ? 1.0f - progress : 1.0f;
            fade *= MathUtil.clamp((float) (age / 0.06), 0.0f, 1.0f);
            int ringAlpha = MathUtil.clamp(Math.round(baseAlpha * fade), 0, 255);
            if (ringAlpha <= 0) {
                continue;
            }
            Color color = Color.getHSBColor((circle.phase / (float) (Math.PI * 2.0) + progress * 0.35f) % 1.0f,
                    0.65f, 1.0f);
            Color ring = new Color(color.getRed(), color.getGreen(), color.getBlue(), ringAlpha);
            Vec3d center = circle.position.add(0.0, 0.06, 0.0);
            context.drawCircle(center, radius, ring, 1.6f);
            Color inner = new Color(color.getRed(), color.getGreen(), color.getBlue(),
                    MathUtil.clamp(Math.round(ringAlpha * 0.55f), 0, 255));
            context.drawCircle(center, radius * 0.68f, inner, 1.0f);
            for (int i = 0; i < RING_TEXT.length; i++) {
                double angle = rotation + circle.phase + Math.PI * 2.0 * i / RING_TEXT.length;
                Vec3d point = center.add(Math.cos(angle) * radius, 0.12, Math.sin(angle) * radius);
                context.drawText(String.valueOf(RING_TEXT[i]), point, ring, textScale, true, true);
            }
        }
    }

    private double liveSeconds() {
        return MathUtil.clamp(liveTime.get(), 0.15, 30.0);
    }

    private static final class Circle {
        private final Vec3d position;
        private final long created;
        private final float phase;

        private Circle(Vec3d position, long created, float phase) {
            this.position = position;
            this.created = created;
            this.phase = phase;
        }
    }
}
