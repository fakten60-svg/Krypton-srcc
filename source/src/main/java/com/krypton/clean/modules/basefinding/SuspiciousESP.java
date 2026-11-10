package com.krypton.clean.modules.basefinding;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Entity;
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
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Krypton module: Suspicious ESP
 * Original native class: dev.krypton.5k
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class SuspiciousESP extends Module {
    private final BoolSetting wanderingTraders = new BoolSetting("Wandering Traders", false);
    private final BoolSetting villagers = new BoolSetting("Villagers", false);
    private final BoolSetting keybind = new BoolSetting("Keybind", false);
    private final BoolSetting pillagers = new BoolSetting("Pillagers", false);
    private final BoolSetting deepslate = new BoolSetting("Deepslate", false);
    private final BoolSetting rotatedDeepslate = new BoolSetting("Rotated Deepslate", false);
    private final BoolSetting vines = new BoolSetting("Vines", false);
    private final BoolSetting kelp = new BoolSetting("Kelp", false);
    private final BoolSetting amethystClusters = new BoolSetting("Amethyst Clusters", false);
    private final SliderSetting alpha = new SliderSetting("Alpha", 100.0, 0.0, 100.0, 1.0);
    private final BoolSetting tracers = new BoolSetting("Tracers", false);
    // Chunk radius around the player that gets scanned and kept
    private final SliderSetting renderDistance = new SliderSetting("Render Distance", 8.0, 0.0, 100.0, 1.0);
    private final SliderSetting deepslateMinY = new SliderSetting("Deepslate Min Y", 16.0, 0.0, 100.0, 1.0);
    private final SliderSetting deepslateMaxY = new SliderSetting("Deepslate Max Y", 128.0, 0.0, 100.0, 1.0);

    private final Map<BlockPos, String> blocks = new HashMap<>();
    private final Map<Integer, EntityMark> entities = new HashMap<>();
    private final Timer entityTimer = new Timer();
    private int scanIndex;
    private int scanRadius = -1;
    private int baseY;
    private int minX;
    private int minZ;
    private int centerChunkX = Integer.MIN_VALUE;
    private int centerChunkZ = Integer.MIN_VALUE;

    public SuspiciousESP() {
        super("Suspicious ESP", "Detects suspicious entities and blocks", Category.BASE_FINDING);
        registerSettings(wanderingTraders, villagers, keybind, pillagers, deepslate, rotatedDeepslate, vines, kelp, amethystClusters, alpha, tracers, renderDistance, deepslateMinY, deepslateMaxY);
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
        if (entityTimer.hasElapsed(250L)) {
            entityTimer.reset();
            scanEntities(world, player);
        }
        if (!anyBlockEnabled()) {
            if (!blocks.isEmpty()) {
                blocks.clear();
            }
            return;
        }
        int radius = MathUtil.clamp(renderDistance.getInt() * 6, 8, 48);
        int chunkX = Math.floorDiv(player.getBlockPos().x(), 16);
        int chunkZ = Math.floorDiv(player.getBlockPos().z(), 16);
        if (chunkX != centerChunkX || chunkZ != centerChunkZ || radius != scanRadius) {
            centerChunkX = chunkX;
            centerChunkZ = chunkZ;
            scanRadius = radius;
            scanIndex = 0;
            baseY = player.getBlockPos().y() - 20;
            minX = player.getBlockPos().x() - radius;
            minZ = player.getBlockPos().z() - radius;
            blocks.clear();
        }
        int sideX = radius * 2 + 1;
        int sideY = 41;
        int sideZ = radius * 2 + 1;
        int total = sideX * sideY * sideZ;
        int budget = 1024;
        for (int i = 0; i < budget && scanIndex < total; i++, scanIndex++) {
            int x = minX + scanIndex % sideX;
            int z = minZ + (scanIndex / sideX) % sideZ;
            int y = baseY + scanIndex / (sideX * sideZ);
            BlockPos pos = new BlockPos(x, y, z);
            String kind = classify(world.getBlockState(pos).getBlock().getPath(), y);
            if (kind != null) {
                blocks.put(pos, kind);
            } else {
                blocks.remove(pos);
            }
        }
        if (scanIndex >= total) {
            scanIndex = 0;
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null) {
            return;
        }
        int alphaValue = (int) MathUtil.clamp(alpha.get(), 0.0, 255.0);
        for (Map.Entry<BlockPos, String> entry : blocks.entrySet()) {
            BlockPos pos = entry.getKey();
            Color color = blockColor(entry.getValue());
            Box box = new Box(pos.x(), pos.y(), pos.z(), pos.x() + 1.0, pos.y() + 1.0, pos.z() + 1.0);
            Color fill = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(20, alphaValue / 2));
            Color outline = new Color(color.getRed(), color.getGreen(), color.getBlue(), alphaValue);
            context.drawBox(box, outline, fill, true, true);
        }
        for (Map.Entry<Integer, EntityMark> entry : entities.entrySet()) {
            EntityMark mark = entry.getValue();
            Entity entity = context.world() == null ? null : context.world().getEntityById(entry.getKey());
            if (entity == null || !entity.isAlive()) {
                continue;
            }
            Vec3d pos = entity.getPos();
            double width = Math.max(0.6, entity.getBox().sizeX());
            double height = Math.max(1.8, entity.getBox().sizeY());
            Box box = new Box(pos.x - width / 2.0, pos.y, pos.z - width / 2.0, pos.x + width / 2.0, pos.y + height, pos.z + width / 2.0);
            Color color = entityColor(mark.kind);
            Color fill = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(20, alphaValue / 2));
            Color outline = new Color(color.getRed(), color.getGreen(), color.getBlue(), alphaValue);
            context.drawBox(box, outline, fill, true, true);
            context.drawText(mark.kind, pos.add(0.0, height + 0.3, 0.0), color, 1.0f, true);
            if (tracers.get()) {
                context.drawTracer(context.cameraPos(), box.center(), color, 1.5f);
            }
        }
    }

    @Override
    public void onDisable() {
        blocks.clear();
        entities.clear();
        scanIndex = 0;
        scanRadius = -1;
        centerChunkX = Integer.MIN_VALUE;
        centerChunkZ = Integer.MIN_VALUE;
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void scanEntities(World world, PlayerEntity player) {
        entities.clear();
        List<Entity> all = world.getEntities();
        double maxDistance = Math.max(32.0, renderDistance.get() * 16.0);
        for (Entity entity : all) {
            if (entity == null || !entity.isAlive() || entity == player) {
                continue;
            }
            if (entity.getPos().distanceTo(player.getPos()) > maxDistance) {
                continue;
            }
            String name = entity.getName() == null ? "" : entity.getName().toLowerCase(Locale.ROOT);
            String kind = null;
            if (wanderingTraders.get() && (name.contains("wandering_trader") || name.contains("wandering trader"))) {
                kind = "Wandering Trader";
            } else if (villagers.get() && name.contains("villager")) {
                kind = "Villager";
            } else if (pillagers.get() && name.contains("pillager")) {
                kind = "Pillager";
            }
            if (kind != null) {
                entities.put(entity.getId(), new EntityMark(kind));
            }
        }
    }

    private boolean anyBlockEnabled() {
        return deepslate.get() || rotatedDeepslate.get() || vines.get() || kelp.get() || amethystClusters.get();
    }

    private String classify(String path, int y) {
        if (rotatedDeepslate.get() && (path.equals("deepslate_bricks") || path.equals("cracked_deepslate_bricks")
                || path.equals("deepslate_tiles") || path.equals("cracked_deepslate_tiles")
                || path.equals("chiseled_deepslate"))) {
            return "Rotated Deepslate";
        }
        if (deepslate.get() && (path.equals("deepslate") || path.equals("cobbled_deepslate"))) {
            int min = Math.min(deepslateMinY.getInt(), deepslateMaxY.getInt());
            int max = Math.max(deepslateMinY.getInt(), deepslateMaxY.getInt());
            if (y >= min && y <= max) {
                return "Deepslate";
            }
        }
        if (vines.get() && (path.equals("vine") || path.equals("cave_vines") || path.equals("cave_vines_plant")
                || path.equals("weeping_vines") || path.equals("weeping_vines_plant")
                || path.equals("twisting_vines") || path.equals("twisting_vines_plant"))) {
            return "Vines";
        }
        if (kelp.get() && (path.equals("kelp") || path.equals("kelp_plant"))) {
            return "Kelp";
        }
        if (amethystClusters.get() && (path.equals("amethyst_cluster") || path.equals("budding_amethyst")
                || path.equals("large_amethyst_bud") || path.equals("medium_amethyst_bud")
                || path.equals("small_amethyst_bud"))) {
            return "Amethyst";
        }
        return null;
    }

    private static Color blockColor(String kind) {
        return switch (kind) {
            case "Rotated Deepslate" -> new Color(90, 130, 235);
            case "Deepslate" -> new Color(120, 120, 135);
            case "Vines" -> new Color(60, 190, 80);
            case "Kelp" -> new Color(30, 150, 120);
            case "Amethyst" -> new Color(175, 95, 235);
            default -> Color.WHITE;
        };
    }

    private static Color entityColor(String kind) {
        return switch (kind) {
            case "Wandering Trader" -> new Color(80, 150, 255);
            case "Villager" -> new Color(90, 220, 120);
            case "Pillager" -> new Color(255, 80, 80);
            default -> Color.WHITE;
        };
    }

    private record EntityMark(String kind) {
    }
}
