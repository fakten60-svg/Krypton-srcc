package com.krypton.clean.modules.render;

import com.krypton.clean.game.GameOptions;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;

/**
 * Krypton module: Fullbright
 * Original native class: dev.krypton.6g
 * Category: Render
 *
 * Confidence: inferred
 *
 * The clean client exposes a gamma option, so fullbright stores the user's
 * gamma, raises it while enabled and restores it exactly on disable. A very
 * faint full-screen lift is drawn as a fallback for renders that ignore gamma.
 */
public final class Fullbright extends Module {
    private static final float FULLBRIGHT_GAMMA = 10.0f;
    private static final int OVERLAY_ALPHA = 9;

    private final Timer applyTimer = new Timer();
    private float previousGamma = 1.0f;
    private boolean gammaSaved;
    private Color overlay = new Color(255, 255, 255, OVERLAY_ALPHA);

    public Fullbright() {
        super("Fullbright", "Lights up your world", Category.RENDER);
    }

    @Override
    public void onEnable() {
        GameOptions options = MinecraftClient.getInstance().getOptions();
        previousGamma = options.getGamma();
        gammaSaved = true;
        options.setGamma(FULLBRIGHT_GAMMA);
        applyTimer.reset();
    }

    @Override
    public void onDisable() {
        if (gammaSaved) {
            MinecraftClient.getInstance().getOptions().setGamma(previousGamma);
            gammaSaved = false;
        }
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        if (!applyTimer.hasElapsed(500L)) {
            return;
        }
        applyTimer.reset();
        GameOptions options = MinecraftClient.getInstance().getOptions();
        if (!gammaSaved) {
            previousGamma = options.getGamma();
            gammaSaved = true;
        }
        if (options.getGamma() < FULLBRIGHT_GAMMA) {
            options.setGamma(FULLBRIGHT_GAMMA);
        }
        float darkness = MathUtil.clamp(2.0f - previousGamma, 0.0f, 2.0f);
        int alpha = MathUtil.clamp(OVERLAY_ALPHA + Math.round(darkness * 3.0f), 4, 18);
        overlay = new Color(255, 255, 255, alpha);
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null) {
            return;
        }
        if (context.screenWidth() <= 0 || context.screenHeight() <= 0) {
            return;
        }
        context.draw2DRect(0.0f, 0.0f, context.screenWidth(), context.screenHeight(), overlay);
    }
}
