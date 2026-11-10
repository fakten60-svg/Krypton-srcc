package com.krypton.clean.modules.render;

import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Identifier;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Block ESP
 * Original native class: dev.krypton.6v
 * Category: Render
 *
 * Confidence: inferred
 *
 * Blocks are discovered by a bounded, round-robin chunk scan. Results are kept
 * in a small cache with a lifetime and are refreshed when a matching block
 * update arrives. The render pass only walks the cache, never the world.
 */
public final class BlockESP extends Module {
    private static final long SCAN_INTERVAL_MS = 250L;
    private static final long CACHE_TTL_MS = 5000L;
    private static final int CHUNKS_PER_SCAN = 4;
    private static final int MAX_MATCHES = 4096;
    private static final int VERTICAL_RADIUS = 24;
    private static final String[] DEFAULT_BLOCKS = {
            "diamond_ore", "deepslate_diamond_ore", "emerald_ore", "deepslate_emerald_ore",
            "ancient_debris", "netherite_block", "spawner", "chest", "ender_chest", "shulker_box"
    };

    private final SliderSetting alpha = new SliderSetting("Alpha", 125.0, 0.0, 100.0, 1.0);
    // Draws a line from your crosshair to the block
    private final BoolSetting tracers = new BoolSetting("Tracers", false);
    // Chunk radius around the player that gets scanned and kept
    private final SliderSetting renderDistance = new SliderSetting("Render Distance", 8.0, 0.0, 100.0, 1.0);
    private final TextSetting blocks = new TextSetting("Blocks", "");

    private final Set<String> tracked = new HashSet<>();
    private final Map<BlockPos, Long> matches = new HashMap<>();
    private final Timer scanTimer = new Timer();
    private final Timer cleanupTimer = new Timer();
    private String loadedBlockText;
    private int chunkCursor;

    public BlockESP() {
        super("Block ESP", "Highlights specific blocks through walls", Category.RENDER);
        registerSettings(alpha, tracers, renderDistance, blocks);
    }

    @Override
    public void onEnable() {
        tracked.clear();
        matches.clear();
        loadedBlockText = null;
        chunkCursor = 0;
        scanTimer.reset();
        cleanupTimer.reset();
        reloadBlocks();
    }

    @Override
    public void onDisable() {
        tracked.clear();
        matches.clear();
        loadedBlockText = null;
        chunkCursor = 0;
    }

    @Override
    public void onWorldLeave() {
        matches.clear();
        chunkCursor = 0;
        loadedBlockText = null;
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
        long now = System.currentTimeMillis();
        if (cleanupTimer.hasElapsed(1000L)) {
            cleanup(world, player, now);
            cleanupTimer.reset();
        }
        if (!scanTimer.hasElapsed(SCAN_INTERVAL_MS)) {
            return;
        }
        scanTimer.reset();
        scanChunks(world, player, now);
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
            Collections.addAll(tracked, DEFAULT_BLOCKS);
        }
    }

    private String normalize(String token) {
        String value = token == null ? "" : token.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) {
            return "";
        }
        return Identifier.of(value).path();
    }

    private void scanChunks(World world, PlayerEntity player, long now) {
        int radius = MathUtil.clamp(renderDistance.getInt(), 1, 16);
        int diameter = radius * 2 + 1;
        int total = diameter * diameter;
        BlockPos origin = player.getBlockPos();
        int minY = Math.max(origin.y() - VERTICAL_RADIUS, -64);
        int maxY = Math.min(origin.y() + VERTICAL_RADIUS, 319);
        for (int step = 0; step < CHUNKS_PER_SCAN; step++) {
            int index = chunkCursor % total;
            chunkCursor = (chunkCursor + 1) % total;
            int chunkX = Math.floorDiv(origin.x(), 16) + (index % diameter - radius);
            int chunkZ = Math.floorDiv(origin.z(), 16) + (index / diameter - radius);
            scanChunk(world, chunkX, chunkZ, minY, maxY, now);
        }
    }

    private void scanChunk(World world, int chunkX, int chunkZ, int minY, int maxY, long now) {
        if (!world.isChunkLoaded(chunkX, chunkZ)) {
            return;
        }
        int baseX = chunkX << 4;
        int baseZ = chunkZ << 4;
        for (int x = baseX; x < baseX + 16; x++) {
            for (int z = baseZ; z < baseZ + 16; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    BlockState state = world.getBlockState(pos);
                    if (tracked.contains(state.getBlock().getPath())) {
                        remember(pos, now);
                    }
                }
            }
        }
    }

    private void remember(BlockPos pos, long now) {
        if (matches.size() >= MAX_MATCHES && !matches.containsKey(pos)) {
            Iterator<BlockPos> iterator = matches.keySet().iterator();
            if (iterator.hasNext()) {
                iterator.next();
                iterator.remove();
            }
        }
        matches.put(pos, now);
    }

    private void cleanup(World world, PlayerEntity player, long now) {
        int radius = MathUtil.clamp(renderDistance.getInt(), 1, 16);
        double maxDistance = (radius + 2) * 16.0;
        double maxDistanceSquared = maxDistance * maxDistance;
        Vec3d eye = player.getPos();
        Iterator<Map.Entry<BlockPos, Long>> iterator = matches.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<BlockPos, Long> entry = iterator.next();
            BlockPos pos = entry.getKey();
            if (now - entry.getValue() > CACHE_TTL_MS || pos.center().squaredDistanceTo(eye) > maxDistanceSquared) {
                iterator.remove();
                continue;
            }
            if (!tracked.contains(world.getBlockState(pos).getBlock().getPath())) {
                iterator.remove();
            }
        }
    }

    @Override
    public void onBlockUpdate(BlockUpdateEvent event) {
        if (!isEnabled() || event == null || event.getPos() == null) {
            return;
        }
        reloadBlocks();
        BlockPos pos = event.getPos();
        BlockState state = event.getState();
        if (state == null || state.isAir() || !tracked.contains(state.getBlock().getPath())) {
            matches.remove(pos);
        } else {
            remember(pos, System.currentTimeMillis());
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null || matches.isEmpty()) {
            return;
        }
        int alphaValue = MathUtil.clamp(alpha.getInt(), 0, 255);
        if (alphaValue <= 0) {
            return;
        }
        int radius = MathUtil.clamp(renderDistance.getInt(), 1, 16);
        double maxDistance = (radius + 2) * 16.0;
        double maxDistanceSquared = maxDistance * maxDistance;
        Vec3d camera = context.cameraPos();
        long now = System.currentTimeMillis();
        Iterator<Map.Entry<BlockPos, Long>> iterator = matches.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<BlockPos, Long> entry = iterator.next();
            BlockPos pos = entry.getKey();
            if (now - entry.getValue() > CACHE_TTL_MS) {
                iterator.remove();
                continue;
            }
            Vec3d center = pos.center();
            if (camera.squaredDistanceTo(center) > maxDistanceSquared) {
                iterator.remove();
                continue;
            }
            BlockState state = context.world() == null ? null : context.world().getBlockState(pos);
            if (state == null || !tracked.contains(state.getBlock().getPath())) {
                iterator.remove();
                continue;
            }
            Color color = colorFor(state.getBlock().getPath());
            Color outline = withAlpha(color, alphaValue);
            Color fill = withAlpha(color, Math.max(20, alphaValue / 3));
            Box box = new Box(pos.x(), pos.y(), pos.z(), pos.x() + 1.0, pos.y() + 1.0, pos.z() + 1.0);
            context.drawBox(box, outline, fill, true, true, 1.5f);
            if (tracers.get()) {
                context.drawTracer(camera, center, outline, 1.2f);
            }
        }
    }

    private Color colorFor(String path) {
        String name = path == null ? "" : path;
        if (name.contains("diamond")) {
            return new Color(0, 220, 255);
        }
        if (name.contains("emerald")) {
            return new Color(40, 255, 120);
        }
        if (name.contains("gold") || name.contains("nether_quartz")) {
            return new Color(255, 210, 55);
        }
        if (name.contains("iron")) {
            return new Color(220, 210, 190);
        }
        if (name.contains("coal")) {
            return new Color(130, 130, 140);
        }
        if (name.contains("redstone")) {
            return new Color(255, 55, 55);
        }
        if (name.contains("lapis")) {
            return new Color(60, 110, 255);
        }
        if (name.contains("copper")) {
            return new Color(255, 135, 70);
        }
        if (name.contains("ancient_debris") || name.contains("netherite")) {
            return new Color(205, 120, 85);
        }
        if (name.contains("spawner")) {
            return new Color(255, 90, 200);
        }
        if (name.contains("chest") || name.contains("barrel") || name.contains("shulker")
                || name.contains("hopper") || name.contains("furnace") || name.contains("dispenser")
                || name.contains("dropper")) {
            return new Color(255, 190, 70);
        }
        float hue = (Math.floorMod(name.hashCode(), 360)) / 360.0f;
        return Color.getHSBColor(hue, 0.62f, 1.0f);
    }

    private Color withAlpha(Color color, int alphaValue) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), MathUtil.clamp(alphaValue, 0, 255));
    }
}
