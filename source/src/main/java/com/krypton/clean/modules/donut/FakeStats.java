package com.krypton.clean.modules.donut;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * Krypton module: Fake Stats
 * Original native class: dev.krypton.5R
 * Category: Donut
 * Confidence: inferred
 */
public final class FakeStats extends Module {
    private final ModeSetting server = new ModeSetting("Server", "Default", "Default");
    private final TextSetting money = new TextSetting("Money", "");
    private final TextSetting shards = new TextSetting("Shards", "");
    private final TextSetting kills = new TextSetting("Kills", "");
    private final TextSetting deaths = new TextSetting("Deaths", "");
    private final TextSetting keybind = new TextSetting("Keybind", "");
    // pattern=value, e.g. Money (.+)=999M  —  group 1 is replaced
    private final TextSetting rules = new TextSetting("Rules", "");

    private static long deduction;

    private final Timer refreshTimer = new Timer();
    private final List<String> lines = new ArrayList<>();
    private final List<Rule> compiledRules = new ArrayList<>();
    private String cachedConfig = "";
    private boolean visible = true;

    public FakeStats() {
        super("Fake Stats", "Fake statistics on scoreboard", Category.DONUT);
        registerSettings(server, money, shards, kills, deaths, keybind, rules);
    }

    public static void deductMoney(long amount) {
        if (amount <= 0L) {
            return;
        }
        deduction += amount;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        if (!refreshTimer.hasElapsed(500L)) {
            return;
        }
        refreshTimer.reset();
        String config = money.get() + "|" + shards.get() + "|" + kills.get() + "|" + deaths.get() + "|" + rules.get();
        if (!config.equals(cachedConfig)) {
            cachedConfig = config;
            compileRules();
        }
        rebuildLines();
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (!matchesKey(keybind.get(), key)) {
            return;
        }
        visible = !visible;
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || !visible || context == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui()) {
            return;
        }
        rebuildLines();
        if (lines.isEmpty()) {
            return;
        }
        float scale = 1.0f;
        float width = 0.0f;
        for (String line : lines) {
            width = Math.max(width, context.textWidth(line, scale));
        }
        String title = server.get() == null || server.get().isBlank() ? "Fake Stats" : server.get().trim();
        width = Math.max(width, context.textWidth(title, scale)) + 12.0f;
        float height = 18.0f + lines.size() * 12.0f;
        float x = context.screenWidth() - width - 6.0f;
        float y = context.screenHeight() / 3.0f;
        context.draw2DRect(x, y, width, height, new Color(8, 8, 10, 150));
        context.draw2DOutline(x, y, width, height, new Color(180, 180, 190, 130), 1.0f);
        context.draw2DText(title, x + 6.0f, y + 4.0f, new Color(255, 220, 90), scale, true);
        float lineY = y + 17.0f;
        for (String line : lines) {
            context.draw2DText(line, x + 6.0f, lineY, Color.WHITE, scale, true);
            lineY += 12.0f;
        }
    }

    @Override
    public void onDisable() {
        deduction = 0L;
        lines.clear();
        cachedConfig = "";
        compiledRules.clear();
        visible = true;
    }

    private void rebuildLines() {
        lines.clear();
        addLine("Money", money.get(), true);
        addLine("Shards", shards.get(), false);
        addLine("Kills", kills.get(), false);
        addLine("Deaths", deaths.get(), false);
    }

    private void addLine(String label, String value, boolean isMoney) {
        if (value == null || value.isBlank()) {
            return;
        }
        String display = value.trim();
        if (isMoney) {
            long parsed = parseAmount(display);
            long remaining = Math.max(0L, parsed - deduction);
            display = formatAmount(remaining);
        }
        String line = label + ": " + display;
        for (Rule rule : compiledRules) {
            Matcher matcher = rule.pattern.matcher(line);
            if (matcher.find() && matcher.groupCount() >= 1) {
                line = line.substring(0, matcher.start(1)) + rule.replacement + line.substring(matcher.end(1));
            }
        }
        lines.add(line);
    }

    private void compileRules() {
        compiledRules.clear();
        String raw = rules.get();
        if (raw == null || raw.isBlank()) {
            return;
        }
        for (String part : raw.split(",")) {
            int split = part.indexOf('=');
            if (split <= 0) {
                continue;
            }
            String pattern = part.substring(0, split).trim();
            String replacement = part.substring(split + 1).trim();
            if (pattern.isEmpty()) {
                continue;
            }
            try {
                compiledRules.add(new Rule(Pattern.compile(pattern), replacement));
            } catch (PatternSyntaxException ignored) {
                // ignore malformed user rules rather than breaking the HUD
            }
        }
    }

    private static long parseAmount(String text) {
        String value = text.trim().toLowerCase(Locale.ROOT).replace(",", "").replace("$", "").replace(" ", "");
        if (value.isEmpty()) {
            return 0L;
        }
        long multiplier = 1L;
        char suffix = value.charAt(value.length() - 1);
        if (suffix == 'k') {
            multiplier = 1_000L;
            value = value.substring(0, value.length() - 1);
        } else if (suffix == 'm') {
            multiplier = 1_000_000L;
            value = value.substring(0, value.length() - 1);
        } else if (suffix == 'b') {
            multiplier = 1_000_000_000L;
            value = value.substring(0, value.length() - 1);
        } else if (suffix == 't') {
            multiplier = 1_000_000_000_000L;
            value = value.substring(0, value.length() - 1);
        }
        try {
            return (long) (Double.parseDouble(value) * multiplier);
        } catch (NumberFormatException ignored) {
            return 0L;
        }
    }

    private static String formatAmount(long value) {
        if (value >= 1_000_000_000_000L) {
            return trimDecimal(value / 1_000_000_000_000.0) + "T";
        }
        if (value >= 1_000_000_000L) {
            return trimDecimal(value / 1_000_000_000.0) + "B";
        }
        if (value >= 1_000_000L) {
            return trimDecimal(value / 1_000_000.0) + "M";
        }
        if (value >= 1_000L) {
            return trimDecimal(value / 1_000.0) + "K";
        }
        return Long.toString(value);
    }

    private static String trimDecimal(double value) {
        if (Math.abs(value - Math.rint(value)) < 0.05) {
            return Long.toString(Math.round(value));
        }
        return String.format(Locale.ROOT, "%.1f", value);
    }

    private static boolean matchesKey(String binding, int key) {
        if (binding == null) {
            return false;
        }
        String value = binding.trim();
        if (value.isEmpty() || value.equalsIgnoreCase("unbound")) {
            return false;
        }
        try {
            return Integer.parseInt(value) == key;
        } catch (NumberFormatException ignored) {
            return value.length() == 1 && key == Character.toUpperCase(value.charAt(0));
        }
    }

    private record Rule(Pattern pattern, String replacement) {
    }
}
