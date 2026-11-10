package com.krypton.clean.modules.render;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.MathUtil;

import java.awt.Color;

/**
 * Krypton module: SwingSpeed
 * Original native class: dev.krypton.6d
 * Category: Render
 *
 * Confidence: inferred
 */
public final class SwingSpeed extends Module {
    // Swing animation speed
    private final SliderSetting speed = new SliderSetting("Speed", 15.0, 0.0, 100.0, 1.0);

    private float swingPhase;
    private long lastSwingAt = System.currentTimeMillis() - 1000L;

    public SwingSpeed() {
        super("SwingSpeed", "Modifies your swing animation speed (visual only)", Category.RENDER);
        registerSettings(speed);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            swingPhase = 0.0f;
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            swingPhase = 0.0f;
            return;
        }
        boolean swinging = player.isSwinging() || client.isMouseDown(0);
        if (swinging) {
            float rate = MathUtil.clamp(0.08f + speed.getFloat() * 0.018f, 0.08f, 0.9f);
            swingPhase += rate;
            if (swingPhase > 1.0f) {
                swingPhase -= 1.0f;
            }
            lastSwingAt = System.currentTimeMillis();
        } else {
            swingPhase *= 0.72f;
            if (swingPhase < 0.01f) {
                swingPhase = 0.0f;
            }
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || swingPhase <= 0.01f) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastSwingAt > 650L) {
            return;
        }
        float centerX = context.screenWidth() * 0.5f;
        float centerY = context.screenHeight() * 0.5f;
        float radius = 22.0f + swingPhase * 22.0f;
        float start = (float) Math.toRadians(-70.0 + swingPhase * 30.0);
        float sweep = (float) Math.toRadians(110.0);
        int alpha = (int) MathUtil.clamp(210.0f * (1.0f - swingPhase) + 25.0f, 20.0f, 225.0f);
        Color color = ColorUtil.withAlpha(new Color(115, 220, 255), alpha);
        int segments = 16;
        for (int i = 0; i < segments; i++) {
            float a1 = start + sweep * i / segments;
            float a2 = start + sweep * (i + 1) / segments;
            context.draw2DLine(centerX + (float) Math.cos(a1) * radius,
                    centerY + (float) Math.sin(a1) * radius,
                    centerX + (float) Math.cos(a2) * radius,
                    centerY + (float) Math.sin(a2) * radius, color, 2.5f);
        }
    }

    @Override
    public void onAttack(Entity entity) {
        if (!isEnabled()) {
            return;
        }
        swingPhase = 0.0f;
        lastSwingAt = System.currentTimeMillis();
    }

    @Override
    public void onDisable() {
        swingPhase = 0.0f;
    }
}
