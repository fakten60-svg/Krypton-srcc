package com.krypton.clean.modules.donut;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Krypton module: Admin List
 * Original native class: dev.krypton.6k
 * Category: Donut
 * Confidence: inferred
 */
public final class AdminList extends Module {
    // Accent color for this HUD only
    private final TextSetting accentColor = new TextSetting("Accent Color", "");
    // Admin IGNs to watch for in the tab list
    private final TextSetting admins = new TextSetting("Admins", "");
    // Also list watched admins that are offline, dimmed
    private final BoolSetting showOffline = new BoolSetting("Show Offline", false);
    private final TextSetting keybind = new TextSetting("Keybind", "");

    private final Set<String> watched = new LinkedHashSet<>();
    private final Set<String> online = new LinkedHashSet<>();
    private final Timer refreshTimer = new Timer();
    private boolean hudVisible = true;
    private String lastConfig = "";
    private Color accent = new Color(255, 170, 0);

    public AdminList() {
        super("Admin List", "Shows online admins with skin heads. Uses the main HUD opacity.", Category.DONUT);
        registerSettings(accentColor, admins, showOffline, keybind);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        String config = admins.get() + "|" + accentColor.get();
        if (!config.equals(lastConfig)) {
            lastConfig = config;
            accent = parseColor(accentColor.get(), new Color(255, 170, 0));
        }
        if (!refreshTimer.hasElapsed(500L)) {
            return;
        }
        refreshTimer.reset();
        rebuildWatched();
        refreshOnline();
    }

    @Override
    public void onPlayerJoin(PlayerEntity player) {
        if (!isEnabled() || player == null) {
            return;
        }
        if (watched.isEmpty()) {
            rebuildWatched();
        }
        if (isWatched(player.getName())) {
            online.add(displayName(player));
            MinecraftClient.getInstance().sendChat("\u00a7e[Krypton] \u00a7fAdmin joined: \u00a7c" + player.getName());
        }
    }

    @Override
    public void onPlayerLeave(PlayerEntity player) {
        if (!isEnabled() || player == null) {
            return;
        }
        if (online.remove(displayName(player)) && isWatched(player.getName())) {
            MinecraftClient.getInstance().sendChat("\u00a7e[Krypton] \u00a7fAdmin left: \u00a77" + player.getName());
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (matchesKey(keybind.get(), key)) {
            hudVisible = !hudVisible;
        }
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || !hudVisible || context == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui()) {
            return;
        }
        List<String> rows = buildRows();
        if (rows.isEmpty()) {
            return;
        }
        float textScale = 1.0f;
        String title = "Admins";
        float titleWidth = context.textWidth(title, textScale);
        float rowWidth = 0.0f;
        for (String row : rows) {
            rowWidth = Math.max(rowWidth, context.textWidth(row, textScale));
        }
        float width = Math.max(titleWidth, rowWidth) + 26.0f;
        float height = 16.0f + rows.size() * 13.0f;
        float x = context.screenWidth() - width - 6.0f;
        float y = 6.0f;
        context.draw2DRect(x, y, width, height, new Color(12, 12, 14, 165));
        context.draw2DOutline(x, y, width, height, new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 190), 1.0f);
        context.draw2DText(title, x + 6.0f, y + 4.0f, accent, textScale, true);
        float rowY = y + 18.0f;
        for (String row : rows) {
            boolean isOnline = online.contains(row);
            Color rowColor = isOnline ? Color.WHITE : new Color(145, 145, 145, 190);
            context.draw2DRect(x + 6.0f, rowY + 1.0f, 9.0f, 9.0f, new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), isOnline ? 235 : 90));
            context.draw2DOutline(x + 6.0f, rowY + 1.0f, 9.0f, 9.0f, new Color(20, 20, 20, 200), 1.0f);
            context.draw2DText(row, x + 20.0f, rowY, rowColor, textScale, true);
            rowY += 13.0f;
        }
    }

    @Override
    public void onDisable() {
        watched.clear();
        online.clear();
        hudVisible = true;
    }

    private List<String> buildRows() {
        List<String> rows = new ArrayList<>();
        for (String name : watched) {
            boolean isOnline = online.contains(name);
            if (isOnline || showOffline.get()) {
                rows.add(name);
            }
        }
        rows.sort(Comparator.comparing((String name) -> !online.contains(name))
                .thenComparing(name -> name.toLowerCase(Locale.ROOT)));
        return rows;
    }

    private void rebuildWatched() {
        watched.clear();
        String raw = admins.get();
        if (raw == null) {
            return;
        }
        for (String part : raw.split("[,;\\s]+")) {
            String name = part.trim();
            if (!name.isEmpty()) {
                watched.add(name);
            }
        }
    }

    private void refreshOnline() {
        online.clear();
        World world = MinecraftClient.getInstance().getWorld();
        if (world == null) {
            return;
        }
        for (PlayerEntity player : world.getPlayers()) {
            if (player == null) {
                continue;
            }
            String name = displayName(player);
            if (isWatched(name)) {
                online.add(name);
            }
        }
    }

    private boolean isWatched(String name) {
        if (name == null) {
            return false;
        }
        String lower = name.toLowerCase(Locale.ROOT);
        for (String watch : watched) {
            if (watch.toLowerCase(Locale.ROOT).equals(lower)) {
                return true;
            }
        }
        return false;
    }

    private static String displayName(PlayerEntity player) {
        String name = player.getName();
        return name == null || name.isEmpty() ? "unknown" : name;
    }

    private static boolean matchesKey(String binding, int key) {
        if (binding == null) {
            return false;
        }
        String value = binding.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty() || value.equals("unbound") || value.equals("none")) {
            return false;
        }
        try {
            return Integer.parseInt(value) == key;
        } catch (NumberFormatException ignored) {
            return switch (value) {
                case "escape", "esc" -> key == 256;
                case "tab" -> key == 258;
                case "enter", "return" -> key == 257;
                case "space" -> key == 32;
                case "left_shift", "lshift" -> key == 340;
                case "right_shift", "rshift" -> key == 344;
                case "left_control", "lctrl" -> key == 341;
                case "right_control", "rctrl" -> key == 345;
                case "left_alt", "lalt" -> key == 342;
                case "right_alt", "ralt" -> key == 346;
                default -> value.length() == 1 && key == Character.toUpperCase(value.charAt(0));
            };
        }
    }

    private static Color parseColor(String text, Color fallback) {
        if (text == null) {
            return fallback;
        }
        String value = text.trim();
        if (value.isEmpty()) {
            return fallback;
        }
        if (value.startsWith("#")) {
            value = value.substring(1);
        } else if (value.startsWith("0x") || value.startsWith("0X")) {
            value = value.substring(2);
        }
        try {
            int rgb = Integer.parseInt(value, 16);
            return new Color((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
        } catch (NumberFormatException ignored) {
            return switch (value.toLowerCase(Locale.ROOT)) {
                case "red" -> Color.RED;
                case "green" -> new Color(60, 220, 110);
                case "blue" -> new Color(80, 140, 255);
                case "yellow" -> new Color(255, 220, 60);
                case "purple" -> new Color(190, 110, 255);
                case "white" -> Color.WHITE;
                default -> fallback;
            };
        }
    }
}
