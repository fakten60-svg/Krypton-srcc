package com.krypton.clean.modules.render;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.ScreenPos;
import com.krypton.clean.render.SkeletonRenderer;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Krypton module: Player ESP
 * Original native class: dev.krypton.6j
 * Category: Render
 *
 * Confidence: inferred
 */
public final class PlayerESP extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    private final SliderSetting alpha = new SliderSetting("Alpha", 100.0, 0.0, 100.0, 1.0);
    private final SliderSetting lineWidth = new SliderSetting("Line Width", 1.0, 0.0, 100.0, 1.0);
    private final BoolSetting keybind = new BoolSetting("Keybind", false);
    private final SliderSetting thickness = new SliderSetting("Thickness", 0.4, 0.0, 100.0, 1.0);
    // Draws a line from your player to the other
    private final BoolSetting tracers = new BoolSetting("Tracers", false);
    // Flashes red when the player takes damage
    private final BoolSetting flashOnDamage = new BoolSetting("Flash on Damage", false);
    // From where line to go to enemy
    private final ModeSetting tracerY = new ModeSetting("Tracer Y", "Default", "Default");
    private final ModeSetting healthbarPosition = new ModeSetting("Healthbar Position", "Default", "Default");
    private final TextSetting color1 = new TextSetting("Color 1", "");
    private final TextSetting color2 = new TextSetting("Color 2", "");
    private final TextSetting color3 = new TextSetting("Color 3", "");
    private final TextSetting color4 = new TextSetting("Color 4", "");

    private final Timer scanTimer = new Timer();
    private final List<PlayerEntity> playerCache = new ArrayList<>();

    public PlayerESP() {
        super("Player ESP", "Renders players through walls", Category.RENDER);
        registerSettings(mode, alpha, lineWidth, keybind, thickness, tracers, flashOnDamage, tracerY, healthbarPosition, color1, color2, color3, color4);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            playerCache.clear();
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity self = client.getPlayer();
        if (world == null || self == null) {
            playerCache.clear();
            return;
        }
        if (!scanTimer.hasElapsed(200L)) {
            return;
        }
        scanTimer.reset();
        playerCache.clear();
        for (PlayerEntity player : world.getPlayers()) {
            if (player == self || !player.isAlive()) {
                continue;
            }
            if (player.getPos().distanceTo(self.getPos()) > 256.0) {
                continue;
            }
            playerCache.add(player);
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || playerCache.isEmpty()) {
            return;
        }
        int opacity = (int) Math.round(MathUtil.clamp(alpha.get(), 0.0, 100.0) * 2.55);
        if (opacity <= 2) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity self = client.getPlayer();
        if (self == null) {
            return;
        }
        Color[] palette = palette();
        float width = Math.max(0.5f, lineWidth.getFloat());
        float expand = Math.max(0.0f, thickness.getFloat() * 0.08f);
        String modeName = mode.get().toLowerCase(Locale.ROOT);
        boolean skeleton = modeName.contains("skeleton");
        boolean outlineOnly = modeName.contains("outline") || modeName.contains("wire");
        boolean flat = modeName.contains("2d") || modeName.contains("flat");

        int index = 0;
        for (PlayerEntity player : playerCache) {
            Box box = player.getBox(tickDelta);
            if (box.sizeX() <= 0.0 || box.sizeY() <= 0.0 || box.sizeZ() <= 0.0) {
                box = new Box(player.getX() - 0.3, player.getY(), player.getZ() - 0.3,
                        player.getX() + 0.3, player.getY() + 1.8, player.getZ() + 0.3);
            }
            box = box.expand(expand);
            Color base = FriendManager.isFriend(player) ? new Color(70, 255, 110)
                    : TeamManager.isTeammate(player) ? new Color(80, 220, 255)
                    : palette[Math.floorMod(index + player.getId(), palette.length)];
            if (flashOnDamage.get() && player.getHurtTime() > 0) {
                base = new Color(255, 55, 55);
            }
            Color outline = ColorUtil.withAlpha(base, opacity);
            Color fill = ColorUtil.withAlpha(base, Math.max(10, opacity / 6));
            index++;

            if (skeleton) {
                SkeletonRenderer.render(context, player, tickDelta, outline, width);
            } else if (flat) {
                drawFlatBox(context, box, outline, width);
            } else {
                context.drawBox(box, outline, fill, true, !outlineOnly, width);
            }

            drawHealthBar(context, player, box, opacity);
            if (tracers.get()) {
                Vec3d from = tracerOrigin(self);
                context.drawTracer(from, box.center(), outline, width);
            }
        }
    }

    @Override
    public void onDisable() {
        playerCache.clear();
    }

    @Override
    public void onWorldLeave() {
        playerCache.clear();
    }

    private Color[] palette() {
        return new Color[]{
                parseColor(color1.get(), new Color(80, 210, 255)),
                parseColor(color2.get(), new Color(120, 255, 150)),
                parseColor(color3.get(), new Color(255, 190, 70)),
                parseColor(color4.get(), new Color(230, 110, 255))
        };
    }

    private Vec3d tracerOrigin(ClientPlayerEntity self) {
        String option = tracerY.get().toLowerCase(Locale.ROOT);
        if (option.contains("feet")) {
            return self.getPos();
        }
        if (option.contains("middle") || option.contains("chest")) {
            return self.getPos().add(0.0, 1.0, 0.0);
        }
        return self.getEyePos();
    }

    private void drawHealthBar(RenderContext context, PlayerEntity player, Box box, int opacity) {
        float percent = MathUtil.clamp(player.getMaxHealth() <= 0.0f ? 0.0f
                : player.getHealth() / player.getMaxHealth(), 0.0f, 1.0f);
        Color healthColor = ColorUtil.withAlpha(ColorUtil.health(percent), Math.max(60, opacity));
        Color background = new Color(0, 0, 0, Math.max(70, opacity / 2));
        String position = healthbarPosition.get().toLowerCase(Locale.ROOT);

        if (position.contains("above") || position.contains("top")) {
            double width = Math.max(0.2, box.sizeX() * 0.9);
            double x = box.center().x - width * 0.5;
            double y = box.maxY + 0.10;
            context.drawBox(new Box(x, y, box.center().z - 0.03, x + width, y + 0.055, box.center().z + 0.03),
                    background, background, false, true, 1.0f);
            context.drawBox(new Box(x, y, box.center().z - 0.03, x + width * percent, y + 0.055,
                    box.center().z + 0.03), healthColor, healthColor, false, true, 1.0f);
            return;
        }

        boolean left = position.contains("left");
        double side = left ? box.minX - 0.07 : box.maxX + 0.07;
        double bottom = box.minY + box.sizeY() * 0.1;
        double height = box.sizeY() * 0.8;
        double centerZ = box.center().z;
        context.drawBox(new Box(side - 0.035, bottom, centerZ - 0.035, side + 0.035, bottom + height,
                centerZ + 0.035), background, background, false, true, 1.0f);
        if (percent > 0.0f) {
            context.drawBox(new Box(side - 0.035, bottom, centerZ - 0.035, side + 0.035,
                    bottom + height * percent, centerZ + 0.035), healthColor, healthColor, false, true, 1.0f);
        }
    }

    private void drawFlatBox(RenderContext context, Box box, Color color, float width) {
        Vec3d[] corners = {
                new Vec3d(box.minX, box.minY, box.minZ), new Vec3d(box.maxX, box.minY, box.minZ),
                new Vec3d(box.maxX, box.minY, box.maxZ), new Vec3d(box.minX, box.minY, box.maxZ),
                new Vec3d(box.minX, box.maxY, box.minZ), new Vec3d(box.maxX, box.maxY, box.minZ),
                new Vec3d(box.maxX, box.maxY, box.maxZ), new Vec3d(box.minX, box.maxY, box.maxZ)
        };
        ScreenPos[] screen = new ScreenPos[8];
        for (int i = 0; i < 8; i++) {
            screen[i] = context.worldToScreen(corners[i]);
        }
        int[][] edges = {
                {0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}
        };
        for (int[] edge : edges) {
            ScreenPos a = screen[edge[0]];
            ScreenPos b = screen[edge[1]];
            if (!a.visible() || !b.visible()) {
                continue;
            }
            context.draw2DLine(a.x(), a.y(), b.x(), b.y(), color, width);
        }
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
