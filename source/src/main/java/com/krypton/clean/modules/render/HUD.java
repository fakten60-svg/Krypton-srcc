package com.krypton.clean.modules.render;

import com.krypton.clean.game.Entity;
import com.krypton.clean.game.FriendManager;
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
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/**
 * Krypton module: HUD
 * Original native class: dev.krypton.6n
 * Category: Render
 *
 * Confidence: inferred
 *
 * A bounded, self-contained HUD. Every element is drawn from data reachable by
 * the clean API; the module list is the sortable list of HUD elements because
 * the API exposes no module registry. Positions accept "x,y" or corner words.
 */
public final class HUD extends Module {
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final String[] FEATURE_NAMES = {
            "Watermark", "Info Bar", "Ping", "TPS", "BPS", "Modules", "Coords",
            "Radar", "Potions", "Hotkeys", "Notifications", "FPS", "Time", "Player"
    };
    private static final int MAX_NOTICES = 6;

    // Shows client name watermark
    private final BoolSetting watermark = new BoolSetting("Watermark", false);
    // Show Krypton+ beside the KR mark
    private final BoolSetting watermarkText = new BoolSetting("Watermark Text", false);
    // Shows the combined info pill (player/fps/time)
    private final BoolSetting infoBar = new BoolSetting("Info Bar", false);
    // Shows player name in info bar
    private final BoolSetting playerName = new BoolSetting("Player Name", false);
    // Shows FPS in info bar
    private final BoolSetting fps = new BoolSetting("FPS", false);
    // Shows time in info bar
    private final BoolSetting time = new BoolSetting("Time", false);
    // Shows ping as a separate element
    private final BoolSetting ping = new BoolSetting("Ping", false);
    // Shows server TPS as a separate element
    private final BoolSetting tps = new BoolSetting("TPS", false);
    // Shows blocks per second as a separate element
    private final BoolSetting bps = new BoolSetting("BPS", false);
    // Renders module array list
    private final BoolSetting modules = new BoolSetting("Modules", false);
    // Shows player coordinates
    private final BoolSetting coordinates = new BoolSetting("Coordinates", false);
    // Shows radar with nearby entities
    private final BoolSetting radar = new BoolSetting("Radar", false);
    // Shows active potion effects
    private final BoolSetting potions = new BoolSetting("Potions", false);
    // Shows module keybinds
    private final BoolSetting hotkeys = new BoolSetting("Hotkeys", false);
    // Shows regular module toggle notifications
    private final BoolSetting notifications = new BoolSetting("Notifications", false);
    // Controls the opacity of HUD elements
    private final SliderSetting opacity = new SliderSetting("Opacity", 0.75, 0.0, 100.0, 1.0);
    // How to sort the module list
    private final ModeSetting sortMode = new ModeSetting("Sort Mode", "Default", "Default");
    // Enables rainbow coloring effect
    private final BoolSetting rainbow = new BoolSetting("Rainbow", false);
    // Controls the size of the radar
    private final SliderSetting radarSize = new SliderSetting("Radar Size", 120.0, 0.0, 100.0, 1.0);
    // Controls the detection range of the radar
    private final SliderSetting radarRange = new SliderSetting("Radar Range", 64.0, 0.0, 100.0, 1.0);
    // How long notifications stay visible (ms)
    private final SliderSetting notificationDuration = new SliderSetting("Notification Duration", 2500.0, 0.0, 100.0, 1.0);
    // Corner of the screen where notifications appear
    private final ModeSetting notificationCorner = new ModeSetting("Notification Corner", "Default", "Default");
    // Play a sound when notifications appear (per-severity)
    private final BoolSetting notificationSound = new BoolSetting("Notification Sound", false);
    // Color for this module's elements: username, radar, watermark, info, potions, hotkeys, module list and notifications. Picking a color turns Rainbow off.
    private final TextSetting hudColor = new TextSetting("HUD Color", "");
    private final TextSetting watermarkPosition = new TextSetting("Watermark Position", "");
    private final TextSetting infoPosition = new TextSetting("Info Position", "");
    private final TextSetting pingPosition = new TextSetting("Ping Position", "");
    private final TextSetting keybind = new TextSetting("Keybind", "");
    private final TextSetting keybind2 = new TextSetting("Keybind", "");
    private final TextSetting radarPosition = new TextSetting("Radar Position", "");
    private final TextSetting modulesPosition = new TextSetting("Modules Position", "");
    private final TextSetting keybind3 = new TextSetting("Keybind", "");
    private final TextSetting coordsPosition = new TextSetting("Coords Position", "");
    private final TextSetting hotkeysPosition = new TextSetting("Hotkeys Position", "");
    private final TextSetting setting34 = new TextSetting("", "");

    private final Timer tpsTimer = new Timer();
    private final Timer bpsTimer = new Timer();
    private final Deque<Notice> notices = new ArrayDeque<>();
    private final boolean[] featureState = new boolean[FEATURE_NAMES.length];
    private long lastFrameNanos = System.nanoTime();
    private float smoothedFps = 60.0f;
    private int tickCounter;
    private float tpsValue = 20.0f;
    private double bpsValue;
    private Vec3d lastBpsPosition;
    private boolean featuresPrimed;

    public HUD() {
        super("HUD", "Customizable Display for client information", Category.RENDER);
        registerSettings(watermark, watermarkText, infoBar, playerName, fps, time, ping, tps, bps, modules, coordinates, radar, potions, hotkeys, notifications, opacity, sortMode, rainbow, radarSize, radarRange, notificationDuration, notificationCorner, notificationSound, hudColor, watermarkPosition, infoPosition, pingPosition, keybind, keybind2, radarPosition, modulesPosition, keybind3, coordsPosition, hotkeysPosition, setting34);
    }

    @Override
    public void onEnable() {
        tpsTimer.reset();
        bpsTimer.reset();
        tickCounter = 0;
        tpsValue = 20.0f;
        bpsValue = 0.0;
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        lastBpsPosition = player == null ? null : player.getPos();
        notices.clear();
        featuresPrimed = false;
        pushNotice("HUD enabled", 2);
    }

    @Override
    public void onDisable() {
        notices.clear();
        featuresPrimed = false;
    }

    @Override
    public void onWorldLeave() {
        lastBpsPosition = null;
        bpsValue = 0.0;
        notices.clear();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        tickCounter++;
        if (tpsTimer.hasElapsed(1000L)) {
            long elapsed = Math.max(1L, tpsTimer.elapsed());
            tpsValue = tickCounter * 1000.0f / elapsed;
            tickCounter = 0;
            tpsTimer.reset();
        }
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null) {
            lastBpsPosition = null;
        } else if (bpsTimer.hasElapsed(1000L)) {
            long elapsed = Math.max(1L, bpsTimer.elapsed());
            if (lastBpsPosition != null) {
                double dx = player.getPos().x - lastBpsPosition.x;
                double dz = player.getPos().z - lastBpsPosition.z;
                bpsValue = Math.sqrt(dx * dx + dz * dz) / (elapsed / 1000.0);
            }
            lastBpsPosition = player.getPos();
            bpsTimer.reset();
        }
        updateFeatureNotifications();
    }

    private void updateFeatureNotifications() {
        boolean[] current = currentFeatures();
        if (!featuresPrimed) {
            System.arraycopy(current, 0, featureState, 0, current.length);
            featuresPrimed = true;
            return;
        }
        for (int i = 0; i < current.length; i++) {
            if (current[i] != featureState[i]) {
                pushNotice(FEATURE_NAMES[i] + (current[i] ? " enabled" : " disabled"), current[i] ? 2 : 1);
            }
        }
        System.arraycopy(current, 0, featureState, 0, current.length);
    }

    private boolean[] currentFeatures() {
        return new boolean[]{
                watermark.get(), infoBar.get(), ping.get(), tps.get(), bps.get(), modules.get(),
                coordinates.get(), radar.get(), potions.get(), hotkeys.get(), notifications.get(),
                fps.get(), time.get(), playerName.get()
        };
    }

    private void pushNotice(String text, int severity) {
        notices.addLast(new Notice(text, System.currentTimeMillis(), severity));
        while (notices.size() > MAX_NOTICES) {
            notices.removeFirst();
        }
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || context == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui()) {
            return;
        }
        updateFps();
        PlayerEntity player = client.getPlayer();
        Color accent = accentColor();
        float opacityValue = opacityValue();
        if (watermark.get()) {
            drawWatermark(context, accent, opacityValue);
        }
        if (infoBar.get()) {
            drawInfoBar(context, player, accent, opacityValue);
        }
        drawStatusLines(context, player, accent, opacityValue);
        if (modules.get()) {
            drawModuleList(context, accent, opacityValue);
        }
        if (coordinates.get()) {
            drawCoordinates(context, player, accent, opacityValue);
        }
        if (radar.get()) {
            drawRadar(context, client.getWorld(), player, accent, opacityValue);
        }
        if (potions.get()) {
            drawPotions(context, player, accent, opacityValue);
        }
        if (hotkeys.get()) {
            drawHotkeys(context, accent, opacityValue);
        }
        if (notifications.get()) {
            drawNotifications(context, accent, opacityValue);
        }
    }

    private void updateFps() {
        long now = System.nanoTime();
        float delta = (now - lastFrameNanos) / 1_000_000_000.0f;
        if (delta > 0.0001f && delta < 1.0f) {
            smoothedFps = MathUtil.lerp(smoothedFps, 1.0f / delta, 0.08f);
        }
        lastFrameNanos = now;
    }

    private void drawWatermark(RenderContext context, Color accent, float opacityValue) {
        String mark = "KR";
        String name = watermarkText.get() ? "KRYPTON+" : "KRYPTON";
        float scale = 1.10f;
        float markWidth = context.textWidth(mark, scale);
        float nameWidth = context.textWidth(" " + name, scale);
        float width = markWidth + nameWidth + 14.0f;
        float height = 20.0f;
        float[] pos = position(context, watermarkPosition, "topleft", width, height);
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        text(context, mark, pos[0] + 8.0f, pos[1] + 4.0f, accent, scale);
        text(context, " " + name, pos[0] + 8.0f + markWidth, pos[1] + 4.0f,
                new Color(238, 240, 245), scale);
    }

    private void drawInfoBar(RenderContext context, PlayerEntity player, Color accent, float opacityValue) {
        List<String> parts = new ArrayList<>();
        if (playerName.get() && player != null) {
            parts.add(player.getDisplayName());
        }
        if (fps.get()) {
            parts.add(Math.round(smoothedFps) + " FPS");
        }
        if (time.get()) {
            parts.add(LocalTime.now().format(CLOCK));
        }
        if (parts.isEmpty()) {
            return;
        }
        String line = String.join("  |  ", parts);
        float scale = 1.0f;
        float width = context.textWidth(line, scale) + 16.0f;
        float height = 16.0f;
        float[] pos = position(context, infoPosition, "topleft", width, height);
        if (infoPosition.get() == null || infoPosition.get().isBlank()) {
            if (watermark.get()) {
                pos[1] += 24.0f;
            }
        }
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        text(context, line, pos[0] + 8.0f, pos[1] + 3.0f, new Color(235, 238, 245), scale);
    }

    private void drawStatusLines(RenderContext context, PlayerEntity player, Color accent, float opacityValue) {
        List<String> lines = new ArrayList<>();
        if (ping.get() && player != null) {
            lines.add("Ping " + player.getPing() + "ms");
        }
        if (tps.get()) {
            lines.add(String.format(Locale.ROOT, "TPS %.1f", tpsValue));
        }
        if (bps.get()) {
            lines.add(String.format(Locale.ROOT, "BPS %.1f", bpsValue));
        }
        if (lines.isEmpty()) {
            return;
        }
        float scale = 1.0f;
        float width = 0.0f;
        for (String line : lines) {
            width = Math.max(width, context.textWidth(line, scale));
        }
        width += 16.0f;
        float height = lines.size() * 14.0f + 6.0f;
        float[] pos = position(context, pingPosition, "topright", width, height);
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        float y = pos[1] + 3.0f;
        for (String line : lines) {
            text(context, line, pos[0] + 8.0f, y, new Color(230, 233, 240), scale);
            y += 14.0f;
        }
    }

    private void drawModuleList(RenderContext context, Color accent, float opacityValue) {
        List<String> lines = new ArrayList<>();
        boolean[] features = currentFeatures();
        for (int i = 0; i < features.length; i++) {
            if (features[i]) {
                lines.add(FEATURE_NAMES[i]);
            }
        }
        if (lines.isEmpty()) {
            return;
        }
        String sort = sortMode.get() == null ? "" : sortMode.get().toLowerCase(Locale.ROOT);
        if (sort.contains("length")) {
            lines.sort(Comparator.comparingInt(String::length).reversed());
        } else if (sort.contains("alpha")) {
            lines.sort(String.CASE_INSENSITIVE_ORDER);
        }
        float scale = 1.0f;
        float width = 0.0f;
        for (String line : lines) {
            width = Math.max(width, context.textWidth(line, scale));
        }
        width += 20.0f;
        float height = lines.size() * 14.0f + 6.0f;
        float[] pos = position(context, modulesPosition, "topright", width, height);
        if (modulesPosition.get() == null || modulesPosition.get().isBlank()) {
            pos[1] += statusLineHeight();
        }
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        float y = pos[1] + 3.0f;
        for (String line : lines) {
            context.draw2DRect(pos[0] + 7.0f, y + 4.0f, 3.0f, 3.0f, accent);
            text(context, line, pos[0] + 14.0f, y, new Color(232, 235, 242), scale);
            y += 14.0f;
        }
    }

    private float statusLineHeight() {
        int count = 0;
        if (ping.get()) {
            count++;
        }
        if (tps.get()) {
            count++;
        }
        if (bps.get()) {
            count++;
        }
        return count == 0 ? 0.0f : count * 14.0f + 10.0f;
    }

    private void drawCoordinates(RenderContext context, PlayerEntity player, Color accent, float opacityValue) {
        if (player == null) {
            return;
        }
        String line = String.format(Locale.ROOT, "XYZ %.1f  %.1f  %.1f",
                player.getPos().x, player.getPos().y, player.getPos().z);
        float scale = 1.0f;
        float width = context.textWidth(line, scale) + 16.0f;
        float height = 16.0f;
        float[] pos = position(context, coordsPosition, "bottomleft", width, height);
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        text(context, line, pos[0] + 8.0f, pos[1] + 3.0f, new Color(230, 233, 240), scale);
    }

    private void drawRadar(RenderContext context, World world, PlayerEntity player, Color accent, float opacityValue) {
        if (player == null || world == null) {
            return;
        }
        float size = MathUtil.clamp(radarSize.getFloat(), 40.0f, 280.0f);
        float range = MathUtil.clamp(radarRange.getFloat(), 4.0f, 256.0f);
        float[] pos = position(context, radarPosition, "bottomright", size, size);
        float centerX = pos[0] + size * 0.5f;
        float centerY = pos[1] + size * 0.5f;
        float radius = size * 0.5f - 5.0f;
        context.draw2DRect(pos[0], pos[1], size, size,
                new Color(8, 10, 15, bgAlpha(185, opacityValue)));
        context.draw2DOutline(pos[0], pos[1], size, size, withAlpha(accent, 120), 1.0f);
        drawRing(context, centerX, centerY, radius, withAlpha(accent, 65), 1.0f);
        drawRing(context, centerX, centerY, radius * 0.55f, withAlpha(accent, 45), 1.0f);
        context.draw2DLine(centerX - radius, centerY, centerX + radius, centerY,
                withAlpha(accent, 45), 1.0f);
        context.draw2DLine(centerX, centerY - radius, centerX, centerY + radius,
                withAlpha(accent, 45), 1.0f);
        List<Entity> entities = world.getEntities();
        int drawn = 0;
        for (Entity entity : entities) {
            if (drawn >= 48) {
                break;
            }
            if (entity == null || entity == player || !entity.isAlive()) {
                continue;
            }
            double dx = entity.getPos().x - player.getPos().x;
            double dz = entity.getPos().z - player.getPos().z;
            if (dx * dx + dz * dz > range * range) {
                continue;
            }
            float dotX = centerX + (float) (dx / range * radius);
            float dotY = centerY + (float) (dz / range * radius);
            Color dotColor = new Color(255, 170, 70);
            if (entity instanceof PlayerEntity other) {
                dotColor = FriendManager.isFriend(other) ? new Color(80, 255, 120) : new Color(255, 75, 75);
            } else if (entity.isLiving()) {
                dotColor = new Color(255, 155, 65);
            } else {
                dotColor = new Color(185, 185, 195);
            }
            context.draw2DRect(dotX - 1.5f, dotY - 1.5f, 3.0f, 3.0f, dotColor);
            drawn++;
        }
        double yaw = Math.toRadians(player.getYaw());
        float dirX = (float) -Math.sin(yaw) * radius * 0.55f;
        float dirY = (float) Math.cos(yaw) * radius * 0.55f;
        context.draw2DLine(centerX, centerY, centerX + dirX, centerY + dirY, accent, 2.0f);
        context.draw2DRect(centerX - 2.0f, centerY - 2.0f, 4.0f, 4.0f, accent);
        context.draw2DText("N", centerX - 3.0f, pos[1] + 3.0f, withAlpha(accent, 210), 0.9f, true);
    }

    private void drawRing(RenderContext context, float centerX, float centerY, float radius,
                          Color color, float lineWidth) {
        int segments = 36;
        for (int i = 0; i < segments; i++) {
            double a1 = Math.PI * 2.0 * i / segments;
            double a2 = Math.PI * 2.0 * (i + 1) / segments;
            context.draw2DLine(centerX + (float) Math.cos(a1) * radius,
                    centerY + (float) Math.sin(a1) * radius,
                    centerX + (float) Math.cos(a2) * radius,
                    centerY + (float) Math.sin(a2) * radius, color, lineWidth);
        }
    }

    private void drawPotions(RenderContext context, PlayerEntity player, Color accent, float opacityValue) {
        List<String> lines = new ArrayList<>();
        if (player != null) {
            if (player.getAbsorption() > 0.0f) {
                lines.add(String.format(Locale.ROOT, "Absorption %.1f", player.getAbsorption()));
            }
            int splash = player.getInventory().count("splash_potion");
            int regular = player.getInventory().count("potion");
            int lingering = player.getInventory().count("lingering_potion");
            int total = splash + regular + lingering;
            if (total > 0) {
                lines.add("Potions " + total);
            }
            ItemStack active = player.getActiveItem();
            if (player.isUsingItem() && active != null && !active.isEmpty() && active.isPotion()) {
                lines.add("Using " + pretty(active.getItemName()) + " " + player.getTicksUsingItem() + "t");
            } else if (player.getHeldItem() != null && !player.getHeldItem().isEmpty()
                    && player.getHeldItem().isPotion()) {
                lines.add("Held " + pretty(player.getHeldItem().getItemName()));
            }
        }
        if (lines.isEmpty()) {
            lines.add("No active effects");
        }
        float scale = 1.0f;
        float width = 0.0f;
        for (String line : lines) {
            width = Math.max(width, context.textWidth(line, scale));
        }
        width += 16.0f;
        float height = lines.size() * 14.0f + 6.0f;
        String configured = keybind.get();
        float[] pos = position(context, keybind, "rightmiddle", width, height);
        if (configured != null && !configured.isBlank() && !looksLikePosition(configured)) {
            pos = position(context, null, "rightmiddle", width, height);
        }
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        float y = pos[1] + 3.0f;
        for (String line : lines) {
            text(context, line, pos[0] + 8.0f, y, new Color(230, 233, 240), scale);
            y += 14.0f;
        }
    }

    private void drawHotkeys(RenderContext context, Color accent, float opacityValue) {
        List<String> lines = new ArrayList<>();
        addKeybindLine(lines, keybind);
        addKeybindLine(lines, keybind2);
        addKeybindLine(lines, keybind3);
        if (lines.isEmpty()) {
            return;
        }
        float scale = 1.0f;
        float width = 0.0f;
        for (String line : lines) {
            width = Math.max(width, context.textWidth(line, scale));
        }
        width += 16.0f;
        float height = lines.size() * 14.0f + 6.0f;
        float[] pos = position(context, hotkeysPosition, "bottomleft", width, height);
        if (hotkeysPosition.get() == null || hotkeysPosition.get().isBlank()) {
            if (coordinates.get()) {
                pos[1] -= 20.0f;
            }
        }
        panel(context, pos[0], pos[1], width, height, accent, opacityValue);
        float y = pos[1] + 3.0f;
        for (String line : lines) {
            text(context, line, pos[0] + 8.0f, y, new Color(230, 233, 240), scale);
            y += 14.0f;
        }
    }

    private void addKeybindLine(List<String> lines, TextSetting setting) {
        String value = setting.get();
        if (value != null && !value.isBlank() && !looksLikePosition(value)) {
            lines.add("HUD  " + value.trim());
        }
    }

    private void drawNotifications(RenderContext context, Color accent, float opacityValue) {
        if (notices.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        long duration = Math.max(400L, (long) notificationDuration.get());
        Iterator<Notice> iterator = notices.iterator();
        while (iterator.hasNext()) {
            if (now - iterator.next().created > duration) {
                iterator.remove();
            }
        }
        if (notices.isEmpty()) {
            return;
        }
        float scale = 1.0f;
        float width = 0.0f;
        for (Notice notice : notices) {
            width = Math.max(width, context.textWidth(notice.text, scale));
        }
        width += 20.0f;
        float rowHeight = 16.0f;
        float height = notices.size() * rowHeight;
        String corner = notificationCorner.get() == null ? "" : notificationCorner.get().toLowerCase(Locale.ROOT);
        String anchor = "topright";
        if (corner.contains("bottom")) {
            anchor = corner.contains("left") ? "bottomleft" : "bottomright";
        } else if (corner.contains("left")) {
            anchor = "topleft";
        }
        float[] pos = position(context, keybind2, anchor, width, height);
        boolean bottom = anchor.contains("bottom");
        float y = bottom ? pos[1] + height - rowHeight : pos[1];
        for (Notice notice : notices) {
            long age = now - notice.created;
            float fade = 1.0f;
            if (age < 160L) {
                fade = age / 160.0f;
            } else if (age > duration - 500L) {
                fade = Math.max(0.0f, (duration - age) / 500.0f);
            }
            Color severity = switch (notice.severity) {
                case 2 -> accent;
                case 0 -> new Color(255, 75, 75);
                default -> new Color(225, 230, 240);
            };
            int alpha = MathUtil.clamp(Math.round(255.0f * fade), 0, 255);
            context.draw2DRect(pos[0], y, width, rowHeight - 2.0f,
                    new Color(8, 10, 15, MathUtil.clamp(Math.round(180.0f * opacityValue * fade), 0, 255)));
            context.draw2DRect(pos[0], y, 3.0f, rowHeight - 2.0f, withAlpha(severity, alpha));
            String prefix = notificationSound.get() && notice.severity == 2 ? "* " : "";
            text(context, prefix + notice.text, pos[0] + 8.0f, y + 2.0f,
                    withAlpha(new Color(238, 240, 245), alpha), scale);
            y += bottom ? -rowHeight : rowHeight;
        }
    }

    private float[] position(RenderContext context, TextSetting setting, String defaultCorner,
                             float width, float height) {
        String raw = setting == null ? null : setting.get();
        float[] result = resolvePosition(context, raw, defaultCorner, width, height);
        float[] offset = globalOffset();
        float x = MathUtil.clamp(result[0] + offset[0], 2.0f,
                Math.max(2.0f, context.screenWidth() - width - 2.0f));
        float y = MathUtil.clamp(result[1] + offset[1], 2.0f,
                Math.max(2.0f, context.screenHeight() - height - 2.0f));
        return new float[]{x, y};
    }

    private float[] resolvePosition(RenderContext context, String raw, String defaultCorner,
                                    float width, float height) {
        if (raw != null) {
            String value = raw.trim();
            if (!value.isEmpty()) {
                if (value.contains(",") || value.matches("[-+]?\\d+(\\.\\d+)?\\s+[-+]?\\d+(\\.\\d+)?")) {
                    String[] parts = value.split("[,;\\s]+");
                    if (parts.length >= 2) {
                        try {
                            float x = Float.parseFloat(parts[0]);
                            float y = Float.parseFloat(parts[1]);
                            if (x < 0.0f) {
                                x = context.screenWidth() + x - width;
                            }
                            if (y < 0.0f) {
                                y = context.screenHeight() + y - height;
                            }
                            return new float[]{x, y};
                        } catch (NumberFormatException ignored) {
                            // Fall through to the corner keyword handling.
                        }
                    }
                }
                String anchor = value.toLowerCase(Locale.ROOT);
                if (anchor.contains("left") || anchor.contains("right") || anchor.contains("top")
                        || anchor.contains("bottom") || anchor.contains("center") || anchor.contains("middle")) {
                    return corner(context, anchor, width, height);
                }
            }
        }
        return corner(context, defaultCorner, width, height);
    }

    private float[] corner(RenderContext context, String anchor, float width, float height) {
        String value = anchor == null ? "" : anchor.toLowerCase(Locale.ROOT);
        boolean right = value.contains("right");
        boolean bottom = value.contains("bottom");
        boolean centerX = !right && !value.contains("left");
        boolean centerY = !bottom && !value.contains("top");
        float x = right ? context.screenWidth() - width - 8.0f
                : centerX ? (context.screenWidth() - width) * 0.5f : 8.0f;
        float y = bottom ? context.screenHeight() - height - 8.0f
                : centerY ? (context.screenHeight() - height) * 0.5f : 8.0f;
        return new float[]{x, y};
    }

    private float[] globalOffset() {
        String value = setting34.get();
        if (value == null || value.isBlank()) {
            return new float[]{0.0f, 0.0f};
        }
        String[] parts = value.trim().split("[,;\\s]+");
        if (parts.length >= 2) {
            try {
                return new float[]{Float.parseFloat(parts[0]), Float.parseFloat(parts[1])};
            } catch (NumberFormatException ignored) {
                return new float[]{0.0f, 0.0f};
            }
        }
        return new float[]{0.0f, 0.0f};
    }

    private boolean looksLikePosition(String value) {
        String text = value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
        return text.contains(",") || text.contains("left") || text.contains("right")
                || text.contains("top") || text.contains("bottom") || text.contains("center")
                || text.contains("middle");
    }

    private void panel(RenderContext context, float x, float y, float width, float height,
                       Color accent, float opacityValue) {
        context.draw2DRect(x, y, width, height, new Color(8, 10, 15, bgAlpha(180, opacityValue)));
        context.draw2DRect(x, y, 2.5f, height, withAlpha(accent, MathUtil.clamp(
                Math.round(255.0f * opacityValue), 0, 255)));
        context.draw2DOutline(x, y, width, height, withAlpha(accent, 70), 1.0f);
    }

    private void text(RenderContext context, String text, float x, float y, Color color, float scale) {
        context.draw2DText(text, x, y, color, scale, true);
    }

    private int bgAlpha(int base, float opacityValue) {
        return MathUtil.clamp(Math.round(base * opacityValue), 0, 255);
    }

    private float opacityValue() {
        double value = opacity.get();
        if (value <= 1.0) {
            return (float) MathUtil.clamp(value, 0.0, 1.0);
        }
        return (float) MathUtil.clamp(value / 100.0, 0.0, 1.0);
    }

    private Color accentColor() {
        String configured = hudColor.get();
        if (configured != null && !configured.isBlank()) {
            Color parsed = parseColor(configured);
            if (parsed != null) {
                return parsed;
            }
        }
        if (rainbow.get()) {
            float hue = (System.currentTimeMillis() % 6000L) / 6000.0f;
            return Color.getHSBColor(hue, 0.68f, 1.0f);
        }
        return new Color(0, 205, 255);
    }

    private Color parseColor(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String text = value.trim();
        String lower = text.toLowerCase(Locale.ROOT);
        if (lower.equals("red")) {
            return new Color(255, 75, 75);
        }
        if (lower.equals("green")) {
            return new Color(75, 255, 120);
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
            return null;
        }
    }

    private Color withAlpha(Color color, int alphaValue) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), MathUtil.clamp(alphaValue, 0, 255));
    }

    private String pretty(String path) {
        String[] parts = path.split("_");
        StringBuilder result = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(Character.toUpperCase(part.charAt(0)));
            if (part.length() > 1) {
                result.append(part.substring(1));
            }
        }
        return result.toString();
    }

    private static final class Notice {
        private final String text;
        private final long created;
        private final int severity;

        private Notice(String text, long created, int severity) {
            this.text = text;
            this.created = created;
            this.severity = severity;
        }
    }
}
