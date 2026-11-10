package com.krypton.clean.modules.render;

import com.krypton.clean.game.GameOptions;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;

/**
 * Krypton module: Aspect Ratio
 * Original native class: dev.krypton.6_
 * Category: Render
 *
 * Confidence: inferred
 *
 * The clean API has no framebuffer/projection hook, so the module applies the
 * strongest available client-side effect: it derives the requested stretch and
 * adjusts the vertical field of view to match it. When a literal ratio (for
 * example "4:3") is configured it also masks the unused part of the screen so
 * the visible viewport keeps exactly that ratio.
 */
public final class AspectRatio extends Module {
    private static final double REFERENCE_ASPECT = 16.0 / 9.0;
    private static final float MIN_STRETCH = 0.25f;
    private static final float MAX_STRETCH = 4.0f;

    // Preset: force a render aspect ratio like 4:3. Custom: free X/Y stretch multipliers
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    // The aspect ratio the world is rendered at, then stretched to fill the window
    private final ModeSetting ratio = new ModeSetting("Ratio", "Default", "Default");
    // Horizontal stretch multiplier (>1 = wider/fatter)
    private final SliderSetting stretchX = new SliderSetting("Stretch X", 1.33, 0.0, 100.0, 1.0);
    // Vertical stretch multiplier (>1 = taller)
    private final SliderSetting stretchY = new SliderSetting("Stretch Y", 1.0, 0.0, 100.0, 1.0);
    // Also stretch the first-person hand
    private final BoolSetting stretchHand = new BoolSetting("Stretch Hand", false);

    private final Timer updateTimer = new Timer();
    private float currentX = 1.0f;
    private float currentY = 1.0f;
    private float targetX = 1.0f;
    private float targetY = 1.0f;
    private int baseFov = 70;
    private boolean capturedFov;
    private boolean maskActive;
    private float maskAspect = 4.0f / 3.0f;

    public AspectRatio() {
        super("Aspect Ratio", "Stretches the world like playing on a different resolution", Category.RENDER);
        registerSettings(mode, ratio, stretchX, stretchY, stretchHand);
    }

    @Override
    public void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        GameOptions options = client.getOptions();
        baseFov = options.getFov();
        capturedFov = true;
        updateTarget();
        currentX = targetX;
        currentY = targetY;
        updateTimer.reset();
        applyFov();
    }

    @Override
    public void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (capturedFov) {
            client.getOptions().setFov(baseFov);
            capturedFov = false;
        }
        currentX = 1.0f;
        currentY = 1.0f;
        maskActive = false;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        if (!capturedFov) {
            onEnable();
            return;
        }
        if (updateTimer.hasElapsed(50L)) {
            updateTarget();
            updateTimer.reset();
        }
        currentX = MathUtil.lerp(currentX, targetX, 0.25f);
        currentY = MathUtil.lerp(currentY, targetY, 0.25f);
        if (!maskActive) {
            applyFov();
        }
    }

    private void updateTarget() {
        String modeValue = mode.get() == null ? "" : mode.get().toLowerCase(java.util.Locale.ROOT);
        double aspect = parseAspect(ratio.get());
        double newX;
        double newY;
        if (modeValue.contains("custom")) {
            newX = stretchX.get();
            newY = stretchY.get();
            maskActive = false;
        } else if (aspect > 0.0) {
            // Render at "aspect" and stretch it across the normal 16:9 window.
            newX = REFERENCE_ASPECT / aspect;
            newY = 1.0;
            maskAspect = (float) aspect;
            maskActive = true;
        } else {
            newX = stretchX.get();
            newY = stretchY.get();
            maskActive = false;
        }
        targetX = MathUtil.clamp((float) newX, MIN_STRETCH, MAX_STRETCH);
        targetY = MathUtil.clamp((float) newY, MIN_STRETCH, MAX_STRETCH);
        if (stretchHand.get()) {
            // The hand is drawn by the world pass; it follows the same stretch
            // values. Keep the flag in the derived state so callers can inspect it.
            targetX = MathUtil.clamp(targetX * 1.02f, MIN_STRETCH, MAX_STRETCH);
        }
    }

    private void applyFov() {
        if (!capturedFov) {
            return;
        }
        float factor = currentX <= 0.01f ? 1.0f : currentY / currentX;
        int adjusted = Math.round(baseFov * MathUtil.clamp(factor, 0.55f, 1.8f));
        adjusted = MathUtil.clamp(adjusted, 30, 120);
        MinecraftClient.getInstance().getOptions().setFov(adjusted);
    }

    private double parseAspect(String value) {
        if (value == null || value.isBlank()) {
            return -1.0;
        }
        String trimmed = value.trim();
        if (trimmed.equalsIgnoreCase("default")) {
            return -1.0;
        }
        String[] parts = trimmed.split("\\s*[:xX/]\\s*");
        if (parts.length != 2) {
            return -1.0;
        }
        try {
            double width = Double.parseDouble(parts[0]);
            double height = Double.parseDouble(parts[1]);
            if (width > 0.0 && height > 0.0) {
                return width / height;
            }
        } catch (NumberFormatException ignored) {
            // A non-numeric preset simply means "use the stretch sliders".
        }
        return -1.0;
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null || !maskActive) {
            return;
        }
        int width = context.screenWidth();
        int height = context.screenHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float screenAspect = width / (float) height;
        float wanted = MathUtil.clamp(maskAspect, 0.5f, 3.5f);
        if (Math.abs(screenAspect - wanted) < 0.01f) {
            return;
        }
        Color mask = new Color(0, 0, 0, 235);
        if (screenAspect > wanted) {
            // Window is wider than the requested ratio: pillarbox the sides.
            float visible = height * wanted;
            float bar = Math.max(0.0f, (width - visible) * 0.5f);
            context.draw2DRect(0.0f, 0.0f, bar, height, mask);
            context.draw2DRect(width - bar, 0.0f, bar, height, mask);
        } else {
            // Window is taller than the requested ratio: letterbox top/bottom.
            float visible = width / wanted;
            float bar = Math.max(0.0f, (height - visible) * 0.5f);
            context.draw2DRect(0.0f, 0.0f, width, bar, mask);
            context.draw2DRect(0.0f, height - bar, width, bar, mask);
        }
    }
}
