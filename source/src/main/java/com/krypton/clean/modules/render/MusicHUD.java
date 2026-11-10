package com.krypton.clean.modules.render;

import com.krypton.clean.event.SoundEvent;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.MathUtil;

import java.awt.Color;
import java.util.Locale;

/**
 * Krypton module: Music HUD
 * Original native class: dev.krypton.6a
 * Category: Render
 *
 * Confidence: inferred
 */
public final class MusicHUD extends Module {
    // MusicHUD icons, controls and progress color
    private final TextSetting accentColor = new TextSetting("Accent Color", "");
    // Color of the current lyric line
    private final TextSetting lyricColor = new TextSetting("Lyric Color", "");
    private final ModeSetting platform = new ModeSetting("Platform", "Default", "Default");
    // Smaller dark pill with circular cover art, track progress and animated playback bars. Size still adjusts its scale.
    private final BoolSetting dynamicIsland = new BoolSetting("Dynamic Island", false);
    private final SliderSetting size = new SliderSetting("Size", 0.85, 0.0, 100.0, 1.0);
    // Show clickable prev/play-pause/next buttons instead of the waveform (clickable only when the cursor is free).
    private final BoolSetting controls = new BoolSetting("Controls", false);
    private final ModeSetting progressStyle = new ModeSetting("Progress Style", "Default", "Default");
    // Show complete synced lines with a short line transition and music interludes. Follows global Animations. Sends the track title and artist to LRCLIB when enabled.
    private final BoolSetting lyrics = new BoolSetting("Lyrics", false);
    private final TextSetting position = new TextSetting("Position", "");

    private String track = "";
    private String source = "";
    private String heldTrack = "";
    private long trackStart = System.currentTimeMillis();
    private long lastSoundAt;

    public MusicHUD() {
        super("Music HUD", "Shows current track on screen", Category.RENDER);
        registerSettings(accentColor, lyricColor, platform, dynamicIsland, size, controls, progressStyle, lyrics, position);
    }

    @Override
    public void onSound(SoundEvent event) {
        if (!isEnabled() || event == null || event.getIdentifier() == null) {
            return;
        }
        String identifier = event.getIdentifier().toLowerCase(Locale.ROOT);
        if (!identifier.contains("music") && !identifier.contains("record") && !identifier.contains("disc")) {
            return;
        }
        String name = prettyName(event.getIdentifier());
        if (name.isBlank()) {
            return;
        }
        track = name;
        source = identifier.contains("record") || identifier.contains("disc") ? "Music Disc" : "Now Playing";
        trackStart = System.currentTimeMillis();
        lastSoundAt = trackStart;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            track = "";
            source = "";
            heldTrack = "";
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        ItemStack held = player.getMainHandStack();
        String path = held == null || held.isEmpty() ? "" : held.getItemName().toLowerCase(Locale.ROOT);
        if (path.startsWith("music_disc")) {
            String name = prettyName(path);
            if (!name.equals(heldTrack)) {
                heldTrack = name;
                track = name;
                source = "Music Disc";
                trackStart = System.currentTimeMillis();
            }
        } else if (!heldTrack.isEmpty()) {
            heldTrack = "";
            if (System.currentTimeMillis() - lastSoundAt > 5000L) {
                track = "";
                source = "";
            }
        }
        if (!track.isEmpty() && heldTrack.isEmpty() && System.currentTimeMillis() - lastSoundAt > 180000L) {
            track = "";
            source = "";
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || track == null || track.isBlank()) {
            return;
        }
        float panelScale = MathUtil.clamp(size.getFloat(), 0.35f, 2.0f);
        boolean island = dynamicIsland.get();
        float panelWidth = (island ? 190.0f : 232.0f) * panelScale;
        float panelHeight = (island ? 36.0f : (lyrics.get() ? 80.0f : 66.0f)) * panelScale;
        float[] origin = anchor(context, panelWidth, panelHeight);
        float x = origin[0];
        float y = origin[1];

        Color accent = ColorUtil.withAlpha(parseColor(accentColor.get(), new Color(80, 200, 255)), 255);
        Color lyric = parseColor(lyricColor.get(), new Color(235, 240, 250));
        Color background = new Color(12, 13, 18, island ? 220 : 195);
        context.draw2DRect(x, y, panelWidth, panelHeight, background);
        context.draw2DOutline(x, y, panelWidth, panelHeight, ColorUtil.withAlpha(accent, 120), 1.0f);
        context.draw2DRect(x, y, 3.0f * panelScale, panelHeight, accent);

        float artSize = (island ? 24.0f : 38.0f) * panelScale;
        float artX = x + 9.0f * panelScale;
        float artY = y + (panelHeight - artSize) * 0.5f;
        context.draw2DRect(artX, artY, artSize, artSize, ColorUtil.withAlpha(accent, 90));
        context.draw2DRect(artX + artSize * 0.18f, artY + artSize * 0.18f,
                artSize * 0.64f, artSize * 0.64f, ColorUtil.withAlpha(accent, 220));

        float textX = artX + artSize + 8.0f * panelScale;
        float textWidth = panelWidth - (textX - x) - 10.0f * panelScale;
        float titleScale = (island ? 0.78f : 0.92f) * panelScale;
        float subScale = (island ? 0.62f : 0.72f) * panelScale;
        String title = fit(context, track, textWidth, titleScale);
        context.draw2DText(title, textX, y + (island ? 7.0f : 8.0f) * panelScale,
                lyric, titleScale, true);
        String subtitle = source.isBlank() ? "Krypton Audio" : source;
        String platformName = platform.get();
        if (platformName != null && !platformName.isBlank() && !platformName.equalsIgnoreCase("Default")) {
            subtitle = subtitle + " \u00B7 " + platformName;
        }
        subtitle = fit(context, subtitle, textWidth, subScale);
        context.draw2DText(subtitle, textX, y + (island ? 20.0f : 23.0f) * panelScale,
                ColorUtil.withAlpha(lyric, 165), subScale, false);

        long duration = 210000L;
        float progress = (float) ((System.currentTimeMillis() - trackStart) % duration) / duration;
        float barX = textX;
        float barY = y + panelHeight - (island ? 8.0f : 12.0f) * panelScale;
        float barWidth = panelWidth - (barX - x) - 9.0f * panelScale;
        float barHeight = Math.max(2.0f, 3.0f * panelScale);

        if (progressStyle.get().toLowerCase(Locale.ROOT).contains("segment")) {
            int segments = 18;
            float gap = 1.5f * panelScale;
            float segmentWidth = Math.max(1.0f, (barWidth - gap * (segments - 1)) / segments);
            for (int i = 0; i < segments; i++) {
                boolean filled = (float) i / segments <= progress;
                Color color = filled ? accent : new Color(255, 255, 255, 35);
                context.draw2DRect(barX + i * (segmentWidth + gap), barY, segmentWidth, barHeight, color);
            }
        } else {
            context.draw2DRect(barX, barY, barWidth, barHeight, new Color(255, 255, 255, 35));
            context.draw2DRect(barX, barY, barWidth * progress, barHeight, accent);
        }

        if (island) {
            return;
        }

        float controlY = y + 38.0f * panelScale;
        if (controls.get()) {
            context.draw2DText("<", x + panelWidth - 60.0f * panelScale, controlY,
                    ColorUtil.withAlpha(lyric, 200), 0.8f * panelScale, true);
            context.draw2DText("II", x + panelWidth - 42.0f * panelScale, controlY,
                    accent, 0.8f * panelScale, true);
            context.draw2DText(">", x + panelWidth - 24.0f * panelScale, controlY,
                    ColorUtil.withAlpha(lyric, 200), 0.8f * panelScale, true);
        } else {
            int bars = 9;
            long now = System.currentTimeMillis();
            for (int i = 0; i < bars; i++) {
                float wave = (float) ((Math.sin(now * 0.006 + i * 0.85) + 1.0) * 0.5);
                float height = (4.0f + wave * 9.0f) * panelScale;
                float barXPos = textX + i * 5.0f * panelScale;
                context.draw2DRect(barXPos, controlY + 10.0f * panelScale - height,
                        2.2f * panelScale, height, ColorUtil.withAlpha(accent, 180));
            }
        }

        if (lyrics.get()) {
            String line = fit(context, "\u266A " + track, panelWidth - 20.0f * panelScale, 0.68f * panelScale);
            context.draw2DText(line, x + 10.0f * panelScale, y + 58.0f * panelScale,
                    ColorUtil.withAlpha(lyric, 215), 0.68f * panelScale, true);
        }
    }

    @Override
    public void onDisable() {
        track = "";
        source = "";
        heldTrack = "";
    }

    @Override
    public void onWorldLeave() {
        track = "";
        source = "";
        heldTrack = "";
    }

    private float[] anchor(RenderContext context, float width, float height) {
        float margin = 10.0f;
        String raw = position.get();
        String value = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) {
            if (dynamicIsland.get()) {
                return new float[]{(context.screenWidth() - width) * 0.5f, margin};
            }
            return new float[]{context.screenWidth() - width - margin, context.screenHeight() - height - margin};
        }

        if (value.contains(",")) {
            String[] parts = value.split(",");
            if (parts.length >= 2) {
                float x = parseCoordinate(parts[0].trim(), context.screenWidth(), margin);
                float y = parseCoordinate(parts[1].trim(), context.screenHeight(), margin);
                return new float[]{
                        MathUtil.clamp(x, margin, Math.max(margin, context.screenWidth() - width - margin)),
                        MathUtil.clamp(y, margin, Math.max(margin, context.screenHeight() - height - margin))
                };
            }
        }

        float x = context.screenWidth() - width - margin;
        float y = context.screenHeight() - height - margin;
        if (value.contains("left")) {
            x = margin;
        } else if (value.contains("center") || value.contains("middle")) {
            x = (context.screenWidth() - width) * 0.5f;
        }
        if (value.contains("top")) {
            y = margin;
        } else if (value.contains("center") || value.contains("middle")) {
            y = (context.screenHeight() - height) * 0.5f;
        }
        return new float[]{x, y};
    }

    private static float parseCoordinate(String raw, int length, float margin) {
        try {
            if (raw.endsWith("%")) {
                return Float.parseFloat(raw.substring(0, raw.length() - 1)) / 100.0f * length;
            }
            return Float.parseFloat(raw);
        } catch (NumberFormatException ignored) {
            return margin;
        }
    }

    private static String fit(RenderContext context, String text, float maxWidth, float scale) {
        if (context.textWidth(text, scale) <= maxWidth) {
            return text;
        }
        String value = text;
        while (value.length() > 3 && context.textWidth(value + "...", scale) > maxWidth) {
            value = value.substring(0, value.length() - 1);
        }
        return value + "...";
    }

    private static String prettyName(String identifier) {
        String value = identifier;
        int colon = value.indexOf(':');
        if (colon >= 0) {
            value = value.substring(colon + 1);
        }
        value = value.replace("music_disc.", "").replace("music_disc_", "")
                .replace("music.", "").replace('_', ' ').replace('.', ' ').trim();
        if (value.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }

    private static Color parseColor(String raw, Color fallback) {
        if (raw == null || raw.isBlank()) {
            return fallback;
        }
        String value = raw.trim();
        try {
            if (value.startsWith("#")) {
                value = value.substring(1);
            }
            if (value.startsWith("0x") || value.startsWith("0X")) {
                value = value.substring(2);
            }
            if (value.matches("[0-9a-fA-F]{8}")) {
                return new Color((int) Long.parseLong(value, 16), true);
            }
            if (value.matches("[0-9a-fA-F]{6}")) {
                return new Color(Integer.parseInt(value, 16));
            }
            return switch (value.toLowerCase(Locale.ROOT)) {
                case "red" -> Color.RED;
                case "green" -> Color.GREEN;
                case "blue" -> Color.BLUE;
                case "yellow" -> Color.YELLOW;
                case "orange" -> Color.ORANGE;
                case "cyan", "aqua" -> Color.CYAN;
                case "purple" -> new Color(190, 110, 255);
                case "white" -> Color.WHITE;
                default -> fallback;
            };
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
