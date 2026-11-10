package com.krypton.clean.modules.basefinding;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/**
 * Krypton module: Sus Chunk V2
 * Original native class: dev.krypton.5W
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class SusChunkV2 extends Module {
    // The server's simulation distance. One owed block clears every chunk this far around it. Too low and disproved chunks stay red; too high and real ones get cleared
    private final SliderSetting simulationDistance = new SliderSetting("Simulation Distance", 4.0, 0.0, 100.0, 1.0);
    private final TextSetting chunkColor = new TextSetting("Chunk Color", "");
    private final SliderSetting keybind = new SliderSetting("Keybind", 40.0, 0.0, 100.0, 1.0);
    // Only show a chunk once enough is flagged around it. Areas with nothing to flag, like a bare desert, stop counting as sus
    private final BoolSetting smartAdjustment = new BoolSetting("Smart Adjustment", false);
    // Flags needed around a chunk before it is shown
    private final SliderSetting minFlag = new SliderSetting("Min Flag", 40.0, 0.0, 100.0, 1.0);
    // Also require cleared chunks on three of a chunk's four sides, the outline a player's ticking square leaves. Drops the rim that forms along the edge of an unreadable biome
    private final BoolSetting enclosure = new BoolSetting("Enclosure", false);
    // Alpha for chunks nothing has cleared but nothing supports either; 0 hides them
    private final SliderSetting unknownAlpha = new SliderSetting("Unknown Alpha", 0.0, 0.0, 100.0, 1.0);
    // Drop candidate chunks a dug hole turns up in or beside. Unlike a rule, a hole only takes out its own chunk and the rings around it
    private final BoolSetting holeFilter = new BoolSetting("Hole Filter", false);
    // How far a hole may sit from a candidate chunk and still take it off the map: 0 is inside the chunk itself, 1 is the ring around it
    private final SliderSetting holeDistance = new SliderSetting("Hole Distance", 2.0, 0.0, 100.0, 1.0);

    private final Map<Long, ChunkData> chunks = new HashMap<>();
    private final Map<Long, Boolean> holeCache = new HashMap<>();
    private final Map<Long, Long> holeCacheTime = new HashMap<>();
    private final Map<HoleQuery, Boolean> nearHoleCache = new HashMap<>();
    private final Map<HoleQuery, Long> nearHoleTime = new HashMap<>();
    private int scanIndex;
    private int scanRadius = -1;
    private int centerChunkX = Integer.MIN_VALUE;
    private int centerChunkZ = Integer.MIN_VALUE;
    private boolean visible = true;

    public SusChunkV2() {
        super("Sus Chunk V2", "Second take on finding probable base locations, with smart filtering of the noise", Category.BASE_FINDING);
        registerSettings(simulationDistance, chunkColor, keybind, smartAdjustment, minFlag, enclosure, unknownAlpha, holeFilter, holeDistance);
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
        int radius = MathUtil.clamp(Math.max(4, simulationDistance.getInt() * 2), 4, 16);
        int chunkX = Math.floorDiv(player.getBlockPos().x(), 16);
        int chunkZ = Math.floorDiv(player.getBlockPos().z(), 16);
        if (chunkX != centerChunkX || chunkZ != centerChunkZ || radius != scanRadius) {
            centerChunkX = chunkX;
            centerChunkZ = chunkZ;
            scanRadius = radius;
            scanIndex = 0;
            pruneChunks(chunkX, chunkZ, radius * 2);
            holeCache.clear();
            holeCacheTime.clear();
            nearHoleCache.clear();
            nearHoleTime.clear();
        }
        int side = radius * 2 + 1;
        int total = side * side;
        for (int processed = 0; processed < 2 && scanIndex < total; processed++, scanIndex++) {
            int cx = chunkX - radius + scanIndex % side;
            int cz = chunkZ - radius + scanIndex / side;
            scanChunk(world, player, cx, cz);
        }
        if (scanIndex >= total) {
            scanIndex = 0;
        }
    }

    @Override
    public void onRender(RenderContext context, float delta) {
        if (!isEnabled() || !visible || context == null || chunks.isEmpty()) {
            return;
        }
        int minimum = Math.max(1, minFlag.getInt());
        Color flaggedColor = parseColor(chunkColor.get(), new Color(255, 70, 70));
        int flaggedAlpha = 105;
        int unknown = (int) MathUtil.clamp(unknownAlpha.get(), 0.0, 255.0);
        for (Map.Entry<Long, ChunkData> entry : chunks.entrySet()) {
            ChunkData data = entry.getValue();
            if (!data.scanned) {
                continue;
            }
            long key = entry.getKey();
            int cx = (int) (key >> 32);
            int cz = (int) key;
            boolean candidate = data.flags >= minimum;
            if (candidate && smartAdjustment.get() && neighbourFlags(cx, cz) < minimum) {
                candidate = false;
            }
            if (candidate && enclosure.get() && clearedSides(cx, cz) < 3) {
                candidate = false;
            }
            if (candidate && holeFilter.get() && holeNear(cx, cz, MathUtil.clamp(holeDistance.getInt(), 0, 4))) {
                candidate = false;
            }
            if (candidate) {
                drawChunk(context, cx, cz, data.groundY, flaggedColor, flaggedAlpha, 0.22);
            } else if (!data.cleared() && data.flags > 0 && unknown > 0) {
                drawChunk(context, cx, cz, data.groundY, new Color(190, 190, 190), unknown, 0.12);
            }
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (key == keybind.getInt()) {
            visible = !visible;
        }
    }

    @Override
    public void onDisable() {
        chunks.clear();
        holeCache.clear();
        holeCacheTime.clear();
        nearHoleCache.clear();
        nearHoleTime.clear();
        scanIndex = 0;
        scanRadius = -1;
        centerChunkX = Integer.MIN_VALUE;
        centerChunkZ = Integer.MIN_VALUE;
        visible = true;
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void scanChunk(World world, PlayerEntity player, int chunkX, int chunkZ) {
        ChunkData data = chunks.computeIfAbsent(chunkKey(chunkX, chunkZ), ignored -> new ChunkData());
        data.flags = 0;
        int baseX = chunkX * 16;
        int baseZ = chunkZ * 16;
        int top = player.getBlockPos().y() + 28;
        int bottom = Math.max(-64, player.getBlockPos().y() - 52);
        for (int x = baseX; x < baseX + 16; x++) {
            for (int z = baseZ; z < baseZ + 16; z++) {
                for (int y = top; y >= bottom; y -= 2) {
                    data.flags += flagWeight(world.getBlockState(x, y, z).getBlock().getPath());
                }
            }
        }
        data.groundY = world.getHighestBlockY(baseX + 8, baseZ + 8, player.getBlockPos().y() + 12);
        if (data.groundY < -60) {
            data.groundY = player.getBlockPos().y() - 1;
        }
        data.scanned = true;
    }

    private static int flagWeight(String path) {
        return switch (path) {
            case "spawner" -> 6;
            case "chest", "trapped_chest", "barrel", "shulker_box", "hopper", "dropper", "dispenser",
                    "furnace", "blast_furnace", "smoker", "ender_chest" -> 3;
            case "enchanting_table", "anvil", "beacon", "crafting_table" -> 2;
            case "torch", "wall_torch", "lantern", "soul_lantern", "glowstone", "sea_lantern",
                    "shroomlight", "campfire", "soul_campfire", "jack_o_lantern", "redstone_lamp" -> 1;
            default -> 0;
        };
    }

    private int neighbourFlags(int chunkX, int chunkZ) {
        int total = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) {
                    continue;
                }
                ChunkData other = chunks.get(chunkKey(chunkX + dx, chunkZ + dz));
                if (other != null && other.scanned) {
                    total += other.flags;
                }
            }
        }
        return total;
    }

    private int clearedSides(int chunkX, int chunkZ) {
        int cleared = 0;
        long[] neighbours = {
                chunkKey(chunkX - 1, chunkZ), chunkKey(chunkX + 1, chunkZ),
                chunkKey(chunkX, chunkZ - 1), chunkKey(chunkX, chunkZ + 1)
        };
        for (long key : neighbours) {
            ChunkData data = chunks.get(key);
            if (data != null && data.scanned && data.cleared()) {
                cleared++;
            }
        }
        return cleared;
    }

    private boolean holeNear(int chunkX, int chunkZ, int radius) {
        HoleQuery query = new HoleQuery(chunkX, chunkZ, radius);
        long now = System.currentTimeMillis();
        Long cachedAt = nearHoleTime.get(query);
        if (cachedAt != null && now - cachedAt < 5000L) {
            return nearHoleCache.getOrDefault(query, false);
        }
        boolean found = false;
        for (int dx = -radius; dx <= radius && !found; dx++) {
            for (int dz = -radius; dz <= radius && !found; dz++) {
                if (chunkHasHole(chunkX + dx, chunkZ + dz)) {
                    found = true;
                }
            }
        }
        nearHoleCache.put(query, found);
        nearHoleTime.put(query, now);
        return found;
    }

    private boolean chunkHasHole(int chunkX, int chunkZ) {
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        if (world == null || client.getPlayer() == null) {
            return false;
        }
        long key = chunkKey(chunkX, chunkZ);
        long now = System.currentTimeMillis();
        Long cachedAt = holeCacheTime.get(key);
        if (cachedAt != null && now - cachedAt < 5000L) {
            return holeCache.getOrDefault(key, false);
        }
        int top = client.getPlayer().getBlockPos().y() + 2;
        int bottom = client.getPlayer().getBlockPos().y() - 20;
        boolean result = false;
        int baseX = chunkX * 16;
        int baseZ = chunkZ * 16;
        for (int x = baseX; x < baseX + 16 && !result; x += 4) {
            for (int z = baseZ; z < baseZ + 16 && !result; z += 4) {
                for (int y = top; y >= bottom; y--) {
                    if (isHoleCell(world, x, y, z, top)) {
                        result = true;
                        break;
                    }
                }
            }
        }
        holeCache.put(key, result);
        holeCacheTime.put(key, now);
        return result;
    }

    private static boolean isHoleCell(World world, int x, int y, int z, int top) {
        if (!world.getBlockState(x, y, z).isAir() || !world.getBlockState(x, y - 1, z).isSolid()) {
            return false;
        }
        if (!world.getBlockState(x - 1, y, z).isSolid() || !world.getBlockState(x + 1, y, z).isSolid()
                || !world.getBlockState(x, y, z - 1).isSolid() || !world.getBlockState(x, y, z + 1).isSolid()) {
            return false;
        }
        for (int check = y + 1; check <= top; check++) {
            if (!world.getBlockState(x, check, z).isAir()) {
                return false;
            }
        }
        return true;
    }

    private static void drawChunk(RenderContext context, int chunkX, int chunkZ, int groundY, Color color, int alpha, double height) {
        Box box = new Box(chunkX * 16.0, groundY + 0.02, chunkZ * 16.0,
                chunkX * 16.0 + 16.0, groundY + 0.02 + height, chunkZ * 16.0 + 16.0);
        Color fill = new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
        Color outline = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.min(255, alpha + 90));
        context.drawBox(box, outline, fill, true, true);
    }

    private void pruneChunks(int centerX, int centerZ, int keepRadius) {
        Iterator<Map.Entry<Long, ChunkData>> iterator = chunks.entrySet().iterator();
        while (iterator.hasNext()) {
            long key = iterator.next().getKey();
            int cx = (int) (key >> 32);
            int cz = (int) key;
            if (Math.abs(cx - centerX) > keepRadius || Math.abs(cz - centerZ) > keepRadius) {
                iterator.remove();
            }
        }
    }

    private static long chunkKey(int x, int z) {
        return ((long) x << 32) ^ (z & 0xFFFFFFFFL);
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
                case "green" -> new Color(70, 200, 90);
                case "blue" -> new Color(80, 140, 255);
                case "purple" -> new Color(180, 100, 240);
                case "yellow" -> new Color(240, 210, 60);
                case "orange" -> new Color(240, 150, 50);
                default -> fallback;
            };
        }
    }

    private static final class ChunkData {
        private int flags;
        private int groundY;
        private boolean scanned;

        private boolean cleared() {
            return scanned && flags == 0;
        }
    }

    private record HoleQuery(int x, int z, int radius) {
    }
}
