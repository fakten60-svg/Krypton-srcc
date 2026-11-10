package com.krypton.clean.modules.render;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.ScreenPos;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Krypton module: Name Tags
 * Original native class: dev.krypton.6f
 * Category: Render
 *
 * Confidence: inferred
 */
public final class NameTags extends Module {
    // Show nametags on players
    private final BoolSetting players = new BoolSetting("Players", false);
    // Show nametags on dropped items
    private final BoolSetting items = new BoolSetting("Items", false);
    // Show nametags on mob spawners with entity type
    private final BoolSetting spawners = new BoolSetting("Spawners", false);
    // Scale of the nametag
    private final SliderSetting scale = new SliderSetting("Scale", 1.0, 0.0, 100.0, 1.0);
    // Shrink far away tags. Off keeps every tag the same readable size
    private final BoolSetting distanceScaling = new BoolSetting("Distance Scaling", false);
    // Size multiplier a tag reaches at Max Range
    private final SliderSetting minScale = new SliderSetting("Min Scale", 0.6, 0.0, 100.0, 1.0);
    // Don't render your own nametag
    private final BoolSetting ignoreSelf = new BoolSetting("Ignore Self", false);
    // Don't render friend nametags
    private final BoolSetting ignoreFriends = new BoolSetting("Ignore Friends", false);
    // Maximum render distance
    private final SliderSetting maxRange = new SliderSetting("Max Range", 200.0, 0.0, 100.0, 1.0);
    // Show player health
    private final BoolSetting health = new BoolSetting("Health", false);
    // Show player ping
    private final BoolSetting ping = new BoolSetting("Ping", false);
    // Show distance to player
    private final BoolSetting distance = new BoolSetting("Distance", false);
    // Show armor and held items
    private final BoolSetting armor = new BoolSetting("Armor", false);
    private final TextSetting nameColor = new TextSetting("Name Color", "");
    private final TextSetting friendColor = new TextSetting("Friend Color", "");
    private final TextSetting spawnerColor = new TextSetting("Spawner Color", "");
    // Color of the nametag background
    private final TextSetting background = new TextSetting("Background", "");

    private final Timer scanTimer = new Timer();
    private final Timer spawnerTimer = new Timer();
    private final List<PlayerEntity> playerCache = new ArrayList<>();
    private final List<Entity> itemCache = new ArrayList<>();
    private final Map<BlockPos, String> spawnerCache = new HashMap<>();
    private boolean spawnerScanned;

    public NameTags() {
        super("Name Tags", "Displays customizable nametags above players and items", Category.RENDER);
        registerSettings(players, items, spawners, scale, distanceScaling, minScale, ignoreSelf, ignoreFriends, maxRange, health, ping, distance, armor, nameColor, friendColor, spawnerColor, background);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            clearCache();
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity self = client.getPlayer();
        if (world == null || self == null) {
            clearCache();
            return;
        }
        if (!scanTimer.hasElapsed(500L)) {
            return;
        }
        scanTimer.reset();

        double range = Math.max(1.0, maxRange.get());
        playerCache.clear();
        for (PlayerEntity player : world.getPlayers()) {
            if (!player.isAlive() || player.getPos().distanceTo(self.getPos()) > range) {
                continue;
            }
            if (ignoreSelf.get() && player == self) {
                continue;
            }
            if (ignoreFriends.get() && FriendManager.isFriend(player)) {
                continue;
            }
            playerCache.add(player);
        }

        itemCache.clear();
        if (items.get()) {
            for (Entity entity : world.getEntities()) {
                if (entity instanceof PlayerEntity || entity.isLiving() || !entity.isAlive()) {
                    continue;
                }
                if (entity.getDisplayName().isBlank() || entity.getPos().distanceTo(self.getPos()) > Math.min(range, 96.0)) {
                    continue;
                }
                if (!looksLikeItem(entity.getDisplayName())) {
                    continue;
                }
                itemCache.add(entity);
            }
        }

        if (spawners.get()) {
            if (!spawnerScanned || spawnerTimer.hasElapsed(2500L)) {
                scanSpawners(world, self, Math.min(32.0, range));
                spawnerTimer.reset();
                spawnerScanned = true;
            }
        } else {
            spawnerCache.clear();
            spawnerScanned = false;
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || scale.get() <= 0.01) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity self = client.getPlayer();
        if (self == null) {
            return;
        }
        float baseScale = MathUtil.clamp(scale.getFloat(), 0.1f, 3.0f);
        double range = Math.max(1.0, maxRange.get());
        Color backgroundColor = parseColor(background.get(), new Color(8, 8, 12, 145));
        Color defaultName = parseColor(nameColor.get(), new Color(235, 235, 245));
        Color defaultFriend = parseColor(friendColor.get(), new Color(85, 255, 120));
        Color defaultSpawner = parseColor(spawnerColor.get(), new Color(190, 130, 255));

        if (players.get()) {
            for (PlayerEntity player : playerCache) {
                double dist = player.getPos().distanceTo(self.getPos());
                if (dist > range) {
                    continue;
                }
                Box box = player.getBox(tickDelta);
                float tagScale = adjustedScale(baseScale, dist, range);
                List<String> lines = new ArrayList<>();
                lines.add(player.getDisplayName());
                if (health.get()) {
                    lines.add(String.format(Locale.ROOT, "HP %.1f", player.getHealth() + player.getAbsorption()));
                }
                if (ping.get()) {
                    lines.add(player.getPing() + "ms");
                }
                if (distance.get()) {
                    lines.add(String.format(Locale.ROOT, "%.1fm", dist));
                }
                if (armor.get()) {
                    String gear = gearSummary(player);
                    if (!gear.isEmpty()) {
                        lines.add(gear);
                    }
                }
                Color name = FriendManager.isFriend(player) ? defaultFriend : defaultName;
                Vec3d anchor = new Vec3d(box.center().x, box.maxY + 0.38, box.center().z);
                drawTag(context, anchor, lines, name, backgroundColor, tagScale);
            }
        }

        if (items.get()) {
            for (Entity item : itemCache) {
                double dist = item.getPos().distanceTo(self.getPos());
                if (dist > range) {
                    continue;
                }
                Box box = item.getBox(tickDelta);
                float tagScale = adjustedScale(baseScale, dist, range);
                Vec3d anchor = new Vec3d(box.center().x, Math.max(box.maxY, item.getY() + 0.45) + 0.25, box.center().z);
                drawTag(context, anchor, List.of(item.getDisplayName()), new Color(225, 225, 235), backgroundColor, tagScale);
            }
        }

        if (spawners.get()) {
            for (Map.Entry<BlockPos, String> entry : spawnerCache.entrySet()) {
                BlockPos pos = entry.getKey();
                double dist = pos.center().distanceTo(self.getPos());
                if (dist > range) {
                    continue;
                }
                float tagScale = adjustedScale(baseScale, dist, range);
                Vec3d anchor = pos.center().add(0.0, 0.8, 0.0);
                drawTag(context, anchor, List.of(entry.getValue()), defaultSpawner, backgroundColor, tagScale);
            }
        }
    }

    @Override
    public void onDisable() {
        clearCache();
    }

    @Override
    public void onWorldLeave() {
        clearCache();
    }

    private void scanSpawners(World world, ClientPlayerEntity self, double range) {
        spawnerCache.clear();
        int radius = Math.max(8, (int) Math.round(range));
        int minY = self.getBlockPos().y() - 16;
        int maxY = self.getBlockPos().y() + 16;
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(self.getBlockPos().x() + x, y, self.getBlockPos().z() + z);
                    if (world.getBlockState(pos).isOf(Blocks.SPAWNER)) {
                        spawnerCache.put(pos, "Spawner");
                    }
                }
            }
        }
    }

    private void drawTag(RenderContext context, Vec3d anchor, List<String> lines, Color nameColorValue,
                         Color backgroundColor, float tagScale) {
        ScreenPos screen = context.worldToScreen(anchor);
        if (!screen.visible()) {
            return;
        }
        float lineHeight = 10.0f * tagScale + 1.0f;
        float padding = Math.max(2.0f, 3.0f * tagScale);
        float width = 0.0f;
        for (String line : lines) {
            width = Math.max(width, context.textWidth(line, tagScale));
        }
        float top = screen.y() - lineHeight * lines.size();
        if (backgroundColor.getAlpha() > 0) {
            context.draw2DRect(screen.x() - padding, top - padding, width + padding * 2.0f,
                    lineHeight * lines.size() + padding * 2.0f, backgroundColor);
        }
        for (int i = 0; i < lines.size(); i++) {
            Color color = i == 0 ? nameColorValue : new Color(220, 220, 230, nameColorValue.getAlpha());
            context.draw2DText(lines.get(i), screen.x(), top + i * lineHeight, color, tagScale, true);
        }
    }

    private float adjustedScale(float baseScale, double distanceToTag, double range) {
        if (!distanceScaling.get() || range <= 0.0) {
            return baseScale;
        }
        float factor = (float) MathUtil.lerp(1.0, MathUtil.clamp(minScale.get(), 0.05, 1.5), distanceToTag / range);
        return Math.max(0.15f, baseScale * factor);
    }

    private static String gearSummary(PlayerEntity player) {
        StringBuilder builder = new StringBuilder();
        for (ItemStack stack : player.getArmorItems()) {
            appendItem(builder, stack);
        }
        appendItem(builder, player.getMainHandStack());
        appendItem(builder, player.getOffHandStack());
        return builder.toString();
    }

    private static void appendItem(StringBuilder builder, ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        if (builder.length() > 0) {
            builder.append(", ");
        }
        builder.append(shortName(stack.getItemName()));
    }

    private static String shortName(String path) {
        return path.replace("minecraft:", "").replace('_', ' ');
    }

    private static boolean looksLikeItem(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        if (lower.contains("arrow") || lower.contains("pearl") || lower.contains("snowball")
                || lower.contains("firework") || lower.contains("potion") || lower.contains("crystal")
                || lower.contains("experience") || lower.contains("tnt")) {
            return false;
        }
        return true;
    }

    private void clearCache() {
        playerCache.clear();
        itemCache.clear();
        spawnerCache.clear();
        spawnerScanned = false;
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
                case "black" -> Color.BLACK;
                case "white" -> Color.WHITE;
                case "red" -> Color.RED;
                case "green" -> Color.GREEN;
                case "blue" -> Color.BLUE;
                case "yellow" -> Color.YELLOW;
                case "orange" -> Color.ORANGE;
                case "purple" -> new Color(180, 100, 255);
                case "gray", "grey" -> Color.GRAY;
                default -> fallback;
            };
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
