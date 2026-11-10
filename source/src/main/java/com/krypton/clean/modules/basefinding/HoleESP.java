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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Krypton module: Hole ESP
 * Original native class: dev.krypton.5y
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class HoleESP extends Module {
    // Chunk radius around the player that gets scanned and kept
    private final SliderSetting renderDistance = new SliderSetting("Render Distance", 8.0, 0.0, 100.0, 1.0);
    private final SliderSetting minDepth = new SliderSetting("Min Depth", 4.0, 0.0, 100.0, 1.0);
    private final BoolSetting s1x1Holes = new BoolSetting("1x1 Holes", false);
    private final BoolSetting s3x1Holes = new BoolSetting("3x1 Holes", false);
    private final SliderSetting alpha = new SliderSetting("Alpha", 120.0, 0.0, 100.0, 1.0);

    private final Map<Long, List<Hole>> holesByColumn = new HashMap<>();
    private int scanIndex;
    private int baseX;
    private int baseZ;
    private int width;
    private int lastChunkX = Integer.MIN_VALUE;
    private int lastChunkZ = Integer.MIN_VALUE;
    private int lastRadius = -1;

    public HoleESP() {
        super("Hole ESP", "Shows holes to check if someone has already found the base", Category.BASE_FINDING);
        registerSettings(renderDistance, minDepth, s1x1Holes, s3x1Holes, alpha);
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
        if (!s1x1Holes.get() && !s3x1Holes.get()) {
            if (!holesByColumn.isEmpty()) {
                holesByColumn.clear();
            }
            scanIndex = 0;
            return;
        }
        int radius = MathUtil.clamp(renderDistance.getInt(), 1, 12);
        int chunkX = Math.floorDiv(player.getBlockPos().x(), 16);
        int chunkZ = Math.floorDiv(player.getBlockPos().z(), 16);
        if (chunkX != lastChunkX || chunkZ != lastChunkZ || radius != lastRadius) {
            lastChunkX = chunkX;
            lastChunkZ = chunkZ;
            lastRadius = radius;
            resetScan(chunkX, chunkZ, radius);
        }
        int total = width * width;
        if (total <= 0) {
            return;
        }
        int budget = 192;
        for (int i = 0; i < budget && scanIndex < total; i++, scanIndex++) {
            int x = baseX + scanIndex % width;
            int z = baseZ + scanIndex / width;
            scanColumn(world, player, x, z);
        }
        if (scanIndex >= total) {
            scanIndex = 0;
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null || holesByColumn.isEmpty()) {
            return;
        }
        int alphaValue = (int) MathUtil.clamp(alpha.get(), 0.0, 255.0);
        Color fill = new Color(70, 190, 255, alphaValue);
        Color outline = new Color(160, 230, 255, Math.min(255, alphaValue + 70));
        double maxDistance = Math.max(16, lastRadius * 16 + 16);
        for (List<Hole> holes : holesByColumn.values()) {
            for (Hole hole : holes) {
                BlockPos pos = hole.pos;
                if (Math.abs(pos.x() - context.cameraPos().x) > maxDistance || Math.abs(pos.z() - context.cameraPos().z) > maxDistance) {
                    continue;
                }
                double minX = pos.x() - (hole.sizeX - 1) / 2.0;
                double minZ = pos.z() - (hole.sizeZ - 1) / 2.0;
                Box box = new Box(minX, pos.y() + 0.02, minZ, minX + hole.sizeX, pos.y() + 0.16, minZ + hole.sizeZ);
                context.drawBox(box, outline, fill, true, true);
            }
        }
    }

    @Override
    public void onDisable() {
        holesByColumn.clear();
        scanIndex = 0;
        width = 0;
        lastChunkX = Integer.MIN_VALUE;
        lastChunkZ = Integer.MIN_VALUE;
        lastRadius = -1;
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void resetScan(int chunkX, int chunkZ, int radius) {
        holesByColumn.clear();
        width = (radius * 2 + 1) * 16;
        baseX = (chunkX - radius) * 16;
        baseZ = (chunkZ - radius) * 16;
        scanIndex = 0;
    }

    private void scanColumn(World world, PlayerEntity player, int x, int z) {
        long key = columnKey(x, z);
        holesByColumn.remove(key);
        int top = player.getBlockPos().y() + 2;
        int bottom = Math.max(-64, player.getBlockPos().y() - 24);
        int depth = Math.max(1, minDepth.getInt());
        List<Hole> holes = new ArrayList<>();
        for (int y = top; y >= bottom && holes.size() < 4; y--) {
            if (s1x1Holes.get() && isHole1x1(world, x, y, z, top, depth)) {
                holes.add(new Hole(new BlockPos(x, y, z), 1, 1));
            }
            if (s3x1Holes.get()) {
                if (isHole3x1(world, x, y, z, top, depth, true)) {
                    holes.add(new Hole(new BlockPos(x, y, z), 3, 1));
                } else if (isHole3x1(world, x, y, z, top, depth, false)) {
                    holes.add(new Hole(new BlockPos(x, y, z), 1, 3));
                }
            }
        }
        if (!holes.isEmpty()) {
            holesByColumn.put(key, holes);
        }
    }

    private static boolean isHole1x1(World world, int x, int y, int z, int top, int depth) {
        if (y + depth > top) {
            return false;
        }
        if (!isAir(world, x, y, z) || !isSolid(world, x, y - 1, z)) {
            return false;
        }
        if (!isSolid(world, x - 1, y, z) || !isSolid(world, x + 1, y, z)
                || !isSolid(world, x, y, z - 1) || !isSolid(world, x, y, z + 1)) {
            return false;
        }
        return isOpenColumn(world, x, y, z, top);
    }

    private static boolean isHole3x1(World world, int x, int y, int z, int top, int depth, boolean alongX) {
        if (y + depth > top) {
            return false;
        }
        for (int offset = -1; offset <= 1; offset++) {
            int cx = alongX ? x + offset : x;
            int cz = alongX ? z : z + offset;
            if (!isAir(world, cx, y, cz) || !isSolid(world, cx, y - 1, cz)) {
                return false;
            }
            if (!isOpenColumn(world, cx, y, cz, top)) {
                return false;
            }
            int wx1 = alongX ? cx : cx - 1;
            int wz1 = alongX ? cz - 1 : cz;
            int wx2 = alongX ? cx : cx + 1;
            int wz2 = alongX ? cz + 1 : cz;
            if (!isSolid(world, wx1, y, wz1) || !isSolid(world, wx2, y, wz2)) {
                return false;
            }
        }
        int endAX = alongX ? x - 2 : x;
        int endAZ = alongX ? z : z - 2;
        int endBX = alongX ? x + 2 : x;
        int endBZ = alongX ? z : z + 2;
        return isSolid(world, endAX, y, endAZ) && isSolid(world, endBX, y, endBZ);
    }

    private static boolean isOpenColumn(World world, int x, int y, int z, int top) {
        for (int check = y + 1; check <= top; check++) {
            if (!isAir(world, x, check, z)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isAir(World world, int x, int y, int z) {
        return world.getBlockState(x, y, z).isAir();
    }

    private static boolean isSolid(World world, int x, int y, int z) {
        return world.getBlockState(x, y, z).isSolid();
    }

    private static long columnKey(int x, int z) {
        return ((long) x << 32) ^ (z & 0xFFFFFFFFL);
    }

    private record Hole(BlockPos pos, int sizeX, int sizeZ) {
    }
}
