package com.krypton.clean.modules.render;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Identifier;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Block Notifier
 * Original native class: dev.krypton.62
 * Category: Render
 *
 * Confidence: inferred
 *
 * A small bounded cube scan around the player feeds a HUD notification queue.
 * Notifications are drawn by this module because the clean API has no global
 * notification service.
 */
public final class BlockNotifier extends Module {
    private static final int SCAN_RADIUS = 8;
    private static final long SCAN_INTERVAL_MS = 500L;
    private static final long SEEN_COOLDOWN_MS = 30000L;
    private static final long NOTICE_LIFETIME_MS = 5000L;
    private static final int MAX_NOTICES = 6;
    private static final int MAX_SEEN = 512;
    private static final String[] DEFAULT_BLOCKS = {
            "spawner", "chest", "trapped_chest", "ender_chest", "barrel", "shulker_box",
            "diamond_ore", "deepslate_diamond_ore", "ancient_debris", "netherite_block"
    };

    // Accent color for this HUD only
    private final TextSetting accentColor = new TextSetting("Accent Color", "");
    private final TextSetting blocks = new TextSetting("Blocks", "");
    private final TextSetting position = new TextSetting("Position", "");

    private final Set<String> tracked = new HashSet<>();
    private final Map<BlockPos, Long> seen = new HashMap<>();
    private final Deque<Notice> notices = new ArrayDeque<>();
    private final Timer scanTimer = new Timer();
    private String loadedBlockText;

    public BlockNotifier() {
        super("Block Notifier", "Notifies you when specific blocks are detected", Category.RENDER);
        registerSettings(accentColor, blocks, position);
    }

    @Override
    public void onEnable() {
        tracked.clear();
        seen.clear();
        notices.clear();
        loadedBlockText = null;
        scanTimer.reset();
        reloadBlocks();
        pushNotice("Block Notifier enabled", 1);
    }

    @Override
    public void onDisable() {
        tracked.clear();
        seen.clear();
        notices.clear();
        loadedBlockText = null;
    }

    @Override
    public void onWorldLeave() {
        seen.clear();
        notices.clear();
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
            return;
        }
        reloadBlocks();
        if (!scanTimer.hasElapsed(SCAN_INTERVAL_MS)) {
            return;
        }
        scanTimer.reset();
        scan(world, player, System.currentTimeMillis());
    }

    private void reloadBlocks() {
        String raw = blocks.get();
        if (raw == null) {
            raw = "";
        }
        if (raw.equals(loadedBlockText)) {
            return;
        }
        loadedBlockText = raw;
        tracked.clear();
        for (String token : raw.split("[,;\\s]+")) {
            String path = normalize(token);
            if (!path.isEmpty()) {
                tracked.add(path);
            }
        }
        if (tracked.isEmpty()) {
            for (String path : DEFAULT_BLOCKS) {
                tracked.add(path);
            }
        }
    }

    private String normalize(String token) {
        String value = token == null ? "" : token.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) {
            return "";
        }
        return Identifier.of(value).path();
    }

    private void scan(World world, PlayerEntity player, long now) {
        if (seen.size() > MAX_SEEN) {
            seen.clear();
        }
        BlockPos origin = player.getBlockPos();
        int minY = Math.max(origin.y() - SCAN_RADIUS, -64);
        int maxY = Math.min(origin.y() + SCAN_RADIUS, 319);
        for (int x = origin.x() - SCAN_RADIUS; x <= origin.x() + SCAN_RADIUS; x++) {
            for (int z = origin.z() - SCAN_RADIUS; z <= origin.z() + SCAN_RADIUS; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    BlockState state = world.getBlockState(pos);
                    String path = state.getBlock().getPath();
                    if (!tracked.contains(path)) {
                        continue;
                    }
                    Long previous = seen.get(pos);
                    if (previous != null && now - previous < SEEN_COOLDOWN_MS) {
                        continue;
                    }
                    seen.put(pos, now);
                    pushNotice("Found " + pretty(path) + " at " + pos.x() + ", " + pos.y() + ", " + pos.z(), 2);
                }
            }
        }
    }

    private void pushNotice(String text, int severity) {
        notices.addLast(new Notice(text, System.currentTimeMillis(), severity));
        while (notices.size() > MAX_NOTICES) {
            notices.removeFirst();
        }
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || context == null || notices.isEmpty()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui()) {
            return;
        }
        long now = System.currentTimeMillis();
        Iterator<Notice> iterator = notices.iterator();
        while (iterator.hasNext()) {
            if (now - iterator.next().created > NOTICE_LIFETIME_MS) {
                iterator.remove();
            }
        }
        if (notices.isEmpty()) {
            return;
        }
        Color accent = parseColor(accentColor.get(), new Color(0, 205, 255));
        float scale = 1.0f;
        float maxWidth = 0.0f;
        for (Notice notice : notices) {
            maxWidth = Math.max(maxWidth, context.textWidth(notice.text, scale));
        }
        float rowHeight = 17.0f;
        float panelWidth = maxWidth + 22.0f;
        float startY = 10.0f;
        float startX = context.screenWidth() - panelWidth - 10.0f;
        String configured = position.get();
        if (configured != null && !configured.isBlank()) {
            if (configured.contains(",")) {
                String[] parts = configured.split("[,;\\s]+");
                if (parts.length >= 2) {
                    startX = parseCoordinate(parts[0], context.screenWidth(), panelWidth);
                    startY = parseCoordinate(parts[1], context.screenHeight(), notices.size() * rowHeight);
                }
            } else {
                String anchor = configured.toLowerCase(Locale.ROOT);
                if (anchor.contains("left")) {
                    startX = 10.0f;
                }
                if (anchor.contains("bottom")) {
                    startY = context.screenHeight() - notices.size() * rowHeight - 10.0f;
                }
                if (anchor.contains("center")) {
                    startX = (context.screenWidth() - panelWidth) * 0.5f;
                }
            }
        }
        startX = MathUtil.clamp(startX, 2.0f, Math.max(2.0f, context.screenWidth() - panelWidth - 2.0f));
        float y = startY;
        for (Notice notice : notices) {
            long age = now - notice.created;
            float fade = 1.0f;
            if (age < 180L) {
                fade = age / 180.0f;
            } else if (age > NOTICE_LIFETIME_MS - 600L) {
                fade = Math.max(0.0f, (NOTICE_LIFETIME_MS - age) / 600.0f);
            }
            int backgroundAlpha = MathUtil.clamp((int) (165.0f * fade), 0, 255);
            int textAlpha = MathUtil.clamp((int) (255.0f * fade), 0, 255);
            Color severityColor = switch (notice.severity) {
                case 2 -> accent;
                case 0 -> new Color(255, 80, 80);
                default -> new Color(235, 235, 240);
            };
            context.draw2DRect(startX, y, panelWidth, rowHeight - 2.0f,
                    new Color(10, 12, 18, backgroundAlpha));
            context.draw2DRect(startX, y, 3.0f, rowHeight - 2.0f,
                    withAlpha(severityColor, textAlpha));
            context.draw2DText(notice.text, startX + 8.0f, y + 3.0f,
                    withAlpha(new Color(240, 240, 245), textAlpha), scale, true);
            y += rowHeight;
        }
    }

    private float parseCoordinate(String token, int screenSize, float elementSize) {
        try {
            float value = Float.parseFloat(token.trim());
            if (value < 0.0f) {
                return screenSize + value - elementSize;
            }
            return value;
        } catch (NumberFormatException ignored) {
            return 10.0f;
        }
    }

    private Color parseColor(String value, Color fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        String text = value.trim();
        String lower = text.toLowerCase(Locale.ROOT);
        if (lower.equals("red")) {
            return new Color(255, 80, 80);
        }
        if (lower.equals("green")) {
            return new Color(80, 255, 120);
        }
        if (lower.equals("blue")) {
            return new Color(90, 140, 255);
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
            return fallback;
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
