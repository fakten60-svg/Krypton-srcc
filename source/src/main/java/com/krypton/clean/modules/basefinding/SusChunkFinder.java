package com.krypton.clean.modules.basefinding;

import com.krypton.clean.game.BlockPos;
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
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Sus Chunk Finder
 * Original native class: dev.krypton.5F
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class SusChunkFinder extends Module {
    // IF YOU ARE ON DONUTSMP DOOO NOOOT TOUCH IT keep it 4 this is view distance server side
    private final SliderSetting simulationDistance = new SliderSetting("Simulation Distance", 4.0, 0.0, 100.0, 1.0);
    // Minimum grown things needed to mark chunk as sus
    private final SliderSetting sensitivity = new SliderSetting("Sensitivity", 3.0, 0.0, 100.0, 1.0);
    // In areas with heavy overlap, only show the most-overlapped chunks instead of the whole flooded area
    private final BoolSetting smartAdjustment = new BoolSetting("Smart Adjustment", false);
    // Draw every detection as its own colored overlay instead of adding them into one score where an ungrown find from one wipes out the others
    private final BoolSetting separateDetections = new BoolSetting("Separate Detections", false);
    private final BoolSetting kelp = new BoolSetting("Kelp", false);
    private final TextSetting kelpColor = new TextSetting("Kelp Color", "");
    private final BoolSetting caveVines = new BoolSetting("Cave Vines", false);
    private final TextSetting caveVinesColor = new TextSetting("Cave Vines Color", "");
    private final BoolSetting vines = new BoolSetting("Vines", false);
    private final TextSetting vinesColor = new TextSetting("Vines Color", "");
    private final BoolSetting amethyst = new BoolSetting("Amethyst", false);
    private final TextSetting keybind = new TextSetting("Keybind", "");
    private final BoolSetting bamboo = new BoolSetting("Bamboo", false);
    private final TextSetting bambooColor = new TextSetting("Bamboo Color", "");
    private final BoolSetting cocoa = new BoolSetting("Cocoa", false);
    private final TextSetting cocoaColor = new TextSetting("Cocoa Color", "");
    // Bee nests with honey means someone loaded the chunk
    private final BoolSetting beeNest = new BoolSetting("Bee Nest", false);
    private final TextSetting beeNestColor = new TextSetting("Bee Nest Color", "");
    private final SliderSetting alpha = new SliderSetting("Alpha", 80.0, 0.0, 100.0, 1.0);
    private final TextSetting keybind2 = new TextSetting("Keybind", "");
    // Hide a whole connected group of sus chunks once a dug hole turns up near any chunk in it
    private final BoolSetting holeFilter = new BoolSetting("Hole Filter", false);
    // How far a hole may sit from a sus chunk and still throw its group away: 0 is inside the chunk itself, 1 is the ring around it
    private final SliderSetting holeDistance = new SliderSetting("Hole Distance", 1.0, 0.0, 100.0, 1.0);

    private static final int TYPE_KELP = 0;
    private static final int TYPE_CAVE_VINES = 1;
    private static final int TYPE_VINES = 2;
    private static final int TYPE_AMETHYST = 3;
    private static final int TYPE_BAMBOO = 4;
    private static final int TYPE_COCOA = 5;
    private static final int TYPE_BEE_NEST = 6;

    private final Map<Long, ChunkData> chunks = new HashMap<>();
    private final Map<Long, Boolean> holeCache = new HashMap<>();
    private final Map<Long, Long> holeCacheTime = new HashMap<>();
    private int scanIndex;
    private int scanRadius = -1;
    private int centerChunkX = Integer.MIN_VALUE;
    private int centerChunkZ = Integer.MIN_VALUE;
    private boolean visible = true;

    public SusChunkFinder() {
        super("Sus Chunk Finder", "Finds probable base locations using plant and amethyst growth", Category.BASE_FINDING);
        registerSettings(simulationDistance, sensitivity, smartAdjustment, separateDetections, kelp, kelpColor, caveVines, caveVinesColor, vines, vinesColor, amethyst, keybind, bamboo, bambooColor, cocoa, cocoaColor, beeNest, beeNestColor, alpha, keybind2, holeFilter, holeDistance);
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
        int radius = MathUtil.clamp(Math.max(2, simulationDistance.getInt() * 2), 2, 16);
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
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || !visible || context == null || chunks.isEmpty()) {
            return;
        }
        List<Long> suspicious = collectSuspicious();
        if (suspicious.isEmpty()) {
            return;
        }
        Set<Long> members = new HashSet<>(suspicious);
        Set<Long> visibleChunks = new HashSet<>(suspicious);
        if (smartAdjustment.get()) {
            filterOverlap(visibleChunks, members);
        }
        if (holeFilter.get()) {
            removeHoleGroups(visibleChunks);
        }
        int alphaValue = (int) MathUtil.clamp(alpha.get(), 0.0, 255.0);
        for (long key : visibleChunks) {
            ChunkData data = chunks.get(key);
            if (data == null) {
                continue;
            }
            int cx = (int) (key >> 32);
            int cz = (int) key;
            double baseY = data.groundY + 0.02;
            if (separateDetections.get()) {
                int slot = 0;
                for (int type = 0; type < 7; type++) {
                    if (!enabled(type) || data.counts[type] <= 0) {
                        continue;
                    }
                    double minX = cx * 16.0 + 1.0 + (slot % 4) * 3.6;
                    double minZ = cz * 16.0 + 1.0 + (slot / 4) * 5.0;
                    Box box = new Box(minX, baseY, minZ, minX + 3.2, baseY + 0.16, minZ + 4.6);
                    Color color = typeColor(type);
                    Color fill = new Color(color.getRed(), color.getGreen(), color.getBlue(), alphaValue);
                    Color outline = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.min(255, alphaValue + 90));
                    context.drawBox(box, outline, fill, true, true);
                    slot++;
                }
            } else {
                Color color = combinedColor(data);
                Box box = new Box(cx * 16.0, baseY, cz * 16.0, cx * 16.0 + 16.0, baseY + 0.2, cz * 16.0 + 16.0);
                Color fill = new Color(color.getRed(), color.getGreen(), color.getBlue(), alphaValue);
                Color outline = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.min(255, alphaValue + 90));
                context.drawBox(box, outline, fill, true, true);
            }
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (matchesKey(keybind.get(), key) || matchesKey(keybind2.get(), key)) {
            visible = !visible;
        }
    }

    @Override
    public void onDisable() {
        chunks.clear();
        holeCache.clear();
        holeCacheTime.clear();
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
        data.clear();
        int baseX = chunkX * 16;
        int baseZ = chunkZ * 16;
        int top = player.getBlockPos().y() + 32;
        int bottom = Math.max(-64, player.getBlockPos().y() - 56);
        for (int x = baseX; x < baseX + 16; x++) {
            for (int z = baseZ; z < baseZ + 16; z++) {
                for (int y = top; y >= bottom; y -= 2) {
                    String path = world.getBlockState(x, y, z).getBlock().getPath();
                    int type = classify(path);
                    if (type >= 0) {
                        data.counts[type]++;
                    }
                }
            }
        }
        data.groundY = world.getHighestBlockY(baseX + 8, baseZ + 8, player.getBlockPos().y() + 12);
        if (data.groundY < -60) {
            data.groundY = player.getBlockPos().y() - 1;
        }
        data.scanned = true;
    }

    private List<Long> collectSuspicious() {
        List<Long> result = new ArrayList<>();
        int minimum = Math.max(1, sensitivity.getInt());
        for (Map.Entry<Long, ChunkData> entry : chunks.entrySet()) {
            ChunkData data = entry.getValue();
            if (!data.scanned || score(data) < minimum) {
                continue;
            }
            result.add(entry.getKey());
        }
        return result;
    }

    private void filterOverlap(Set<Long> visible, Set<Long> members) {
        for (long key : new ArrayList<>(visible)) {
            ChunkData data = chunks.get(key);
            if (data == null) {
                visible.remove(key);
                continue;
            }
            int cx = (int) (key >> 32);
            int cz = (int) key;
            int neighbours = 0;
            int maxScore = 0;
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dz == 0) {
                        continue;
                    }
                    long neighbour = chunkKey(cx + dx, cz + dz);
                    ChunkData other = chunks.get(neighbour);
                    if (other != null && members.contains(neighbour)) {
                        neighbours++;
                        maxScore = Math.max(maxScore, score(other));
                    }
                }
            }
            if (neighbours >= 4 && score(data) < maxScore) {
                visible.remove(key);
            }
        }
    }

    private void removeHoleGroups(Set<Long> visible) {
        Set<Long> visited = new HashSet<>();
        int distance = MathUtil.clamp(holeDistance.getInt(), 0, 4);
        for (long key : new ArrayList<>(visible)) {
            if (visited.contains(key)) {
                continue;
            }
            List<Long> group = connectedGroup(key, visible);
            visited.addAll(group);
            boolean hasHole = false;
            for (long member : group) {
                int cx = (int) (member >> 32);
                int cz = (int) member;
                if (holeNear(cx, cz, distance)) {
                    hasHole = true;
                    break;
                }
            }
            if (hasHole) {
                visible.removeAll(group);
            }
        }
    }

    private List<Long> connectedGroup(long start, Set<Long> members) {
        List<Long> group = new ArrayList<>();
        ArrayDeque<Long> queue = new ArrayDeque<>();
        Set<Long> seen = new HashSet<>();
        queue.add(start);
        seen.add(start);
        while (!queue.isEmpty() && group.size() < 256) {
            long current = queue.poll();
            group.add(current);
            int cx = (int) (current >> 32);
            int cz = (int) current;
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dz == 0) {
                        continue;
                    }
                    long neighbour = chunkKey(cx + dx, cz + dz);
                    if (members.contains(neighbour) && seen.add(neighbour)) {
                        queue.add(neighbour);
                    }
                }
            }
        }
        return group;
    }

    private boolean holeNear(int chunkX, int chunkZ, int radius) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (chunkHasHole(chunkX + dx, chunkZ + dz)) {
                    return true;
                }
            }
        }
        return false;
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

    private int score(ChunkData data) {
        int total = 0;
        for (int type = 0; type < 7; type++) {
            if (enabled(type)) {
                total += data.counts[type];
            }
        }
        return total;
    }

    private boolean enabled(int type) {
        return switch (type) {
            case TYPE_KELP -> kelp.get();
            case TYPE_CAVE_VINES -> caveVines.get();
            case TYPE_VINES -> vines.get();
            case TYPE_AMETHYST -> amethyst.get();
            case TYPE_BAMBOO -> bamboo.get();
            case TYPE_COCOA -> cocoa.get();
            case TYPE_BEE_NEST -> beeNest.get();
            default -> false;
        };
    }

    private Color typeColor(int type) {
        return switch (type) {
            case TYPE_KELP -> parseColor(kelpColor.get(), new Color(30, 150, 70));
            case TYPE_CAVE_VINES -> parseColor(caveVinesColor.get(), new Color(60, 190, 90));
            case TYPE_VINES -> parseColor(vinesColor.get(), new Color(80, 170, 55));
            case TYPE_AMETHYST -> parseColor("", new Color(170, 90, 230));
            case TYPE_BAMBOO -> parseColor(bambooColor.get(), new Color(160, 200, 70));
            case TYPE_COCOA -> parseColor(cocoaColor.get(), new Color(150, 95, 45));
            case TYPE_BEE_NEST -> parseColor(beeNestColor.get(), new Color(235, 170, 50));
            default -> Color.WHITE;
        };
    }

    private Color combinedColor(ChunkData data) {
        int red = 0;
        int green = 0;
        int blue = 0;
        int weight = 0;
        for (int type = 0; type < 7; type++) {
            int count = data.counts[type];
            if (!enabled(type) || count <= 0) {
                continue;
            }
            Color color = typeColor(type);
            red += color.getRed() * count;
            green += color.getGreen() * count;
            blue += color.getBlue() * count;
            weight += count;
        }
        if (weight == 0) {
            return new Color(255, 80, 80);
        }
        return new Color(red / weight, green / weight, blue / weight);
    }

    private static int classify(String path) {
        return switch (path) {
            case "kelp", "kelp_plant" -> TYPE_KELP;
            case "cave_vines", "cave_vines_plant" -> TYPE_CAVE_VINES;
            case "vine" -> TYPE_VINES;
            case "amethyst_cluster", "budding_amethyst" -> TYPE_AMETHYST;
            case "bamboo", "bamboo_sapling" -> TYPE_BAMBOO;
            case "cocoa" -> TYPE_COCOA;
            case "bee_nest", "beehive" -> TYPE_BEE_NEST;
            default -> -1;
        };
    }

    private static long chunkKey(int x, int z) {
        return ((long) x << 32) ^ (z & 0xFFFFFFFFL);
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
        private final int[] counts = new int[7];
        private int groundY;
        private boolean scanned;

        private void clear() {
            for (int index = 0; index < counts.length; index++) {
                counts[index] = 0;
            }
            scanned = false;
        }
    }
}
