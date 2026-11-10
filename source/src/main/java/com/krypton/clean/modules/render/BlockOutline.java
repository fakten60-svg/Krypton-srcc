package com.krypton.clean.modules.render;

import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.Locale;

/**
 * Krypton module: Block Outline
 * Original native class: dev.krypton.6K
 * Category: Render
 *
 * Confidence: inferred
 *
 * The target block is updated by a short ray cast on a timer and animated on the
 * render pass. "Face" style draws only the side that was hit; the other styles
 * use the block cube supplied by the clean render API.
 */
public final class BlockOutline extends Module {
    private static final double REACH = 4.5;
    private static final float DEFAULT_WIDTH = 2.5f;

    // Shape follows the block's real hitbox, Block is always a full cube, Face only marks the side you are looking at
    private final ModeSetting style = new ModeSetting("Style", "Default", "Default");
    // Outline color; alpha sets the opacity
    private final TextSetting color = new TextSetting("Color", "");
    // Line thickness in pixels
    private final SliderSetting width = new SliderSetting("Width", 2.5, 0.0, 100.0, 1.0);
    // Cycle the outline through the hue wheel
    private final BoolSetting rainbow = new BoolSetting("Rainbow", false);
    // Seconds-ish per full cycle, higher is faster
    private final SliderSetting rainbowSpeed = new SliderSetting("Rainbow Speed", 3.0, 0.0, 100.0, 1.0);
    // Breathe the outline opacity
    private final BoolSetting pulse = new BoolSetting("Pulse", false);
    // Tint the selected block's faces
    private final BoolSetting fill = new BoolSetting("Fill", false);
    // Fill color; alpha sets the opacity
    private final TextSetting fillColor = new TextSetting("Fill Color", "");
    // Fill takes the outline's hue (and rainbow), keeping only its own opacity
    private final BoolSetting fillFollowsColor = new BoolSetting("Fill Follows Color", false);
    // Glide between blocks and fade in and out instead of snapping
    private final BoolSetting smooth = new BoolSetting("Smooth", false);

    private final Timer rayTimer = new Timer();
    private BlockPos targetPos;
    private BlockPos lastPos;
    private Vec3d hitPoint;
    private Vec3d lastHitPoint;
    private float fade;
    private double renderX;
    private double renderY;
    private double renderZ;
    private boolean renderInitialized;
    private long lastRenderNanos = System.nanoTime();

    public BlockOutline() {
        super("Block Outline", "Customizes the outline around the block you're looking at", Category.RENDER);
        registerSettings(style, color, width, rainbow, rainbowSpeed, pulse, fill, fillColor, fillFollowsColor, smooth);
    }

    @Override
    public void onEnable() {
        reset();
        rayTimer.reset();
    }

    @Override
    public void onDisable() {
        reset();
    }

    @Override
    public void onWorldLeave() {
        reset();
    }

    private void reset() {
        targetPos = null;
        lastPos = null;
        hitPoint = null;
        lastHitPoint = null;
        fade = 0.0f;
        renderInitialized = false;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        PlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            targetPos = null;
            hitPoint = null;
            return;
        }
        if (!rayTimer.hasElapsed(20L)) {
            return;
        }
        rayTimer.reset();
        Vec3d eye = player.getEyePos();
        Vec3d direction = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        BlockHit hit = world.raycast(eye, eye.add(direction.multiply(REACH)), 0.05);
        if (hit != null && !hit.isEmpty()) {
            targetPos = hit.pos();
            lastPos = hit.pos();
            hitPoint = hit.hitPos();
            lastHitPoint = hit.hitPos();
            if (!smooth.get() || !renderInitialized) {
                Vec3d center = hit.pos().center();
                renderX = center.x;
                renderY = center.y;
                renderZ = center.z;
                renderInitialized = true;
            }
        } else {
            targetPos = null;
            hitPoint = null;
        }
    }

    @Override
    public void onBlockUpdate(BlockUpdateEvent event) {
        if (!isEnabled() || event == null || event.getPos() == null) {
            return;
        }
        if (event.getPos().equals(targetPos) && (event.getState() == null || event.getState().isAir())) {
            targetPos = null;
            hitPoint = null;
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null) {
            return;
        }
        long now = System.nanoTime();
        float deltaSeconds = MathUtil.clamp((now - lastRenderNanos) / 1_000_000_000.0f, 0.0f, 0.2f);
        lastRenderNanos = now;
        float targetFade = targetPos == null ? 0.0f : 1.0f;
        float fadeSpeed = targetPos == null ? 9.0f : 16.0f;
        fade += (targetFade - fade) * Math.min(1.0f, deltaSeconds * fadeSpeed);
        if (fade <= 0.01f && targetPos == null) {
            return;
        }
        BlockPos pos = targetPos != null ? targetPos : lastPos;
        if (pos == null) {
            return;
        }
        Vec3d center = pos.center();
        if (smooth.get()) {
            float blend = Math.min(1.0f, deltaSeconds * 18.0f);
            renderX = MathUtil.lerp(renderX, center.x, blend);
            renderY = MathUtil.lerp(renderY, center.y, blend);
            renderZ = MathUtil.lerp(renderZ, center.z, blend);
        } else {
            renderX = center.x;
            renderY = center.y;
            renderZ = center.z;
        }
        float seconds = now / 1_000_000_000.0f;
        Color outlineBase = outlineColor(seconds);
        int outlineAlpha = MathUtil.clamp((int) (outlineBase.getAlpha() * fade), 0, 255);
        Color outline = withAlpha(outlineBase, outlineAlpha);
        Color fillBase = fillColor(outlineBase, outline);
        float lineWidth = MathUtil.clamp(width.getFloat(), 0.5f, 8.0f);
        if (lineWidth <= 0.01f) {
            lineWidth = DEFAULT_WIDTH;
        }
        String styleValue = style.get() == null ? "" : style.get().toLowerCase(Locale.ROOT);
        if (styleValue.contains("face") && !smooth.get()) {
            Vec3d faceHit = hitPoint != null ? hitPoint : lastHitPoint;
            Vec3d[] quad = faceQuad(pos, faceHit);
            if (fill.get() && fillBase.getAlpha() > 0) {
                context.drawQuad(quad[0], quad[1], quad[2], quad[3], fillBase);
            }
            context.drawLine(quad[0], quad[1], outline, lineWidth);
            context.drawLine(quad[1], quad[2], outline, lineWidth);
            context.drawLine(quad[2], quad[3], outline, lineWidth);
            context.drawLine(quad[3], quad[0], outline, lineWidth);
            return;
        }
        Box box = new Box(renderX - 0.5, renderY - 0.5, renderZ - 0.5,
                renderX + 0.5, renderY + 0.5, renderZ + 0.5);
        context.drawBox(box, outline, fillBase, true, fill.get() && fillBase.getAlpha() > 0, lineWidth);
    }

    private Color outlineColor(float seconds) {
        float alphaFactor = pulse.get() ? 0.62f + 0.38f * (float) Math.sin(seconds * 4.2f) : 1.0f;
        Color base;
        if (rainbow.get()) {
            float speed = MathUtil.clamp(rainbowSpeed.getFloat(), 0.0f, 100.0f);
            float hue = (seconds * speed * 0.05f) % 1.0f;
            base = Color.getHSBColor(hue, 0.68f, 1.0f);
        } else {
            base = parseColor(color.get(), new Color(0, 205, 255));
        }
        int alpha = MathUtil.clamp(Math.round(base.getAlpha() * MathUtil.clamp(alphaFactor, 0.0f, 1.0f)), 0, 255);
        return withAlpha(base, alpha);
    }

    private Color fillColor(Color outline, Color resolvedOutline) {
        if (fillFollowsColor.get()) {
            Color configured = parseColor(fillColor.get(), null);
            int alpha = configured == null ? 55 : MathUtil.clamp(configured.getAlpha(), 0, 255);
            if (configured == null) {
                alpha = Math.round(resolvedOutline.getAlpha() * 0.22f);
            }
            return withAlpha(outline, alpha);
        }
        Color configured = parseColor(fillColor.get(), null);
        if (configured == null) {
            return withAlpha(outline, Math.round(resolvedOutline.getAlpha() * 0.22f));
        }
        return configured;
    }

    private Vec3d[] faceQuad(BlockPos pos, Vec3d hit) {
        double minX = pos.x();
        double minY = pos.y();
        double minZ = pos.z();
        double maxX = minX + 1.0;
        double maxY = minY + 1.0;
        double maxZ = minZ + 1.0;
        Vec3d point = hit == null ? pos.center() : hit;
        double west = point.x - minX;
        double east = maxX - point.x;
        double down = point.y - minY;
        double up = maxY - point.y;
        double north = point.z - minZ;
        double south = maxZ - point.z;
        double nearest = west;
        int face = 0;
        if (east < nearest) {
            nearest = east;
            face = 1;
        }
        if (down < nearest) {
            nearest = down;
            face = 2;
        }
        if (up < nearest) {
            nearest = up;
            face = 3;
        }
        if (north < nearest) {
            nearest = north;
            face = 4;
        }
        if (south < nearest) {
            face = 5;
        }
        double eps = 0.003;
        return switch (face) {
            case 0 -> new Vec3d[]{
                    new Vec3d(minX - eps, minY, minZ), new Vec3d(minX - eps, minY, maxZ),
                    new Vec3d(minX - eps, maxY, maxZ), new Vec3d(minX - eps, maxY, minZ)};
            case 1 -> new Vec3d[]{
                    new Vec3d(maxX + eps, minY, minZ), new Vec3d(maxX + eps, minY, maxZ),
                    new Vec3d(maxX + eps, maxY, maxZ), new Vec3d(maxX + eps, maxY, minZ)};
            case 2 -> new Vec3d[]{
                    new Vec3d(minX, minY - eps, minZ), new Vec3d(maxX, minY - eps, minZ),
                    new Vec3d(maxX, minY - eps, maxZ), new Vec3d(minX, minY - eps, maxZ)};
            case 3 -> new Vec3d[]{
                    new Vec3d(minX, maxY + eps, minZ), new Vec3d(maxX, maxY + eps, minZ),
                    new Vec3d(maxX, maxY + eps, maxZ), new Vec3d(minX, maxY + eps, maxZ)};
            case 4 -> new Vec3d[]{
                    new Vec3d(minX, minY, minZ - eps), new Vec3d(maxX, minY, minZ - eps),
                    new Vec3d(maxX, maxY, minZ - eps), new Vec3d(minX, maxY, minZ - eps)};
            default -> new Vec3d[]{
                    new Vec3d(minX, minY, maxZ + eps), new Vec3d(maxX, minY, maxZ + eps),
                    new Vec3d(maxX, maxY, maxZ + eps), new Vec3d(minX, maxY, maxZ + eps)};
        };
    }

    private Color parseColor(String value, Color fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        String text = value.trim();
        String lower = text.toLowerCase(Locale.ROOT);
        if (lower.equals("red")) {
            return new Color(255, 75, 75);
        }
        if (lower.equals("green")) {
            return new Color(70, 255, 120);
        }
        if (lower.equals("blue")) {
            return new Color(85, 140, 255);
        }
        if (lower.equals("yellow")) {
            return new Color(255, 220, 70);
        }
        if (lower.equals("aqua") || lower.equals("cyan")) {
            return new Color(0, 205, 255);
        }
        if (lower.equals("white")) {
            return Color.WHITE;
        }
        if (lower.equals("black")) {
            return Color.BLACK;
        }
        if (text.startsWith("#")) {
            text = text.substring(1);
        } else if (lower.startsWith("0x")) {
            text = text.substring(2);
        }
        try {
            if (text.contains(",")) {
                String[] parts = text.split("[,;\\s]+");
                if (parts.length >= 3) {
                    int r = Integer.parseInt(parts[0].trim());
                    int g = Integer.parseInt(parts[1].trim());
                    int b = Integer.parseInt(parts[2].trim());
                    int a = parts.length >= 4 ? Integer.parseInt(parts[3].trim()) : 255;
                    return new Color(MathUtil.clamp(r, 0, 255), MathUtil.clamp(g, 0, 255),
                            MathUtil.clamp(b, 0, 255), MathUtil.clamp(a, 0, 255));
                }
            }
            return Color.decode("#" + text);
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }

    private Color withAlpha(Color color, int alphaValue) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), MathUtil.clamp(alphaValue, 0, 255));
    }
}
