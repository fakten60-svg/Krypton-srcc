package com.krypton.clean.modules.basefinding;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/**
 * Krypton module: Seed Chunk Finder
 * Original native class: dev.krypton.5v
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class SeedChunkFinder extends Module {
    private final TextSetting serverSeed = new TextSetting("Server Seed", "");

    private final List<ChunkMark> marks = new ArrayList<>();
    private final Timer scanTimer = new Timer();
    private long seed;
    private String cachedSeed = "";
    private int lastChunkX = Integer.MIN_VALUE;
    private int lastChunkZ = Integer.MIN_VALUE;

    public SeedChunkFinder() {
        super("Seed Chunk Finder", "Finds suspicious chunks using configurable server seed", Category.BASE_FINDING);
        registerSettings(serverSeed);
    }

    @Override
    public void onEnable() {
        scanTimer.reset();
        marks.clear();
        cachedSeed = "";
        lastChunkX = Integer.MIN_VALUE;
        lastChunkZ = Integer.MIN_VALUE;
        if (serverSeed.get() == null || serverSeed.get().isBlank()) {
            MinecraftClient.getInstance().sendChat("\u00a7e[Krypton] \u00a77Set Server Seed to start chunk prediction.");
        }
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
        String configured = serverSeed.get() == null ? "" : serverSeed.get().trim();
        if (configured.isEmpty()) {
            if (!marks.isEmpty()) {
                marks.clear();
            }
            return;
        }
        int chunkX = Math.floorDiv(player.getBlockPos().x(), 16);
        int chunkZ = Math.floorDiv(player.getBlockPos().z(), 16);
        boolean seedChanged = !configured.equals(cachedSeed);
        if (seedChanged) {
            cachedSeed = configured;
            seed = parseSeed(configured);
        }
        if (!seedChanged && chunkX == lastChunkX && chunkZ == lastChunkZ && !scanTimer.hasElapsed(2000L)) {
            return;
        }
        scanTimer.reset();
        lastChunkX = chunkX;
        lastChunkZ = chunkZ;
        rebuild(world, player, chunkX, chunkZ);
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null || marks.isEmpty()) {
            return;
        }
        Color outline = new Color(85, 235, 120, 210);
        Color fill = new Color(85, 235, 120, 95);
        for (ChunkMark mark : marks) {
            Box box = new Box(mark.x * 16.0, mark.y + 0.02, mark.z * 16.0,
                    mark.x * 16.0 + 16.0, mark.y + 0.18, mark.z * 16.0 + 16.0);
            context.drawBox(box, outline, fill, true, true);
            context.drawText("Seed chunk", new Box(mark.x * 16.0, mark.y + 0.3, mark.z * 16.0,
                    mark.x * 16.0 + 16.0, mark.y + 0.3, mark.z * 16.0 + 16.0).center(), outline, 1.0f, true);
        }
    }

    @Override
    public void onDisable() {
        marks.clear();
        cachedSeed = "";
        lastChunkX = Integer.MIN_VALUE;
        lastChunkZ = Integer.MIN_VALUE;
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void rebuild(World world, PlayerEntity player, int chunkX, int chunkZ) {
        marks.clear();
        int radius = 8;
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                int cx = chunkX + dx;
                int cz = chunkZ + dz;
                if (!isSlimeChunk(seed, cx, cz)) {
                    continue;
                }
                int ground = world.getHighestBlockY(cx * 16 + 8, cz * 16 + 8, player.getBlockPos().y() + 16);
                if (ground < -60) {
                    ground = player.getBlockPos().y() - 1;
                }
                marks.add(new ChunkMark(cx, cz, ground));
            }
        }
    }

    private static boolean isSlimeChunk(long seed, int chunkX, int chunkZ) {
        long value = seed
                + (long) chunkX * chunkX * 0x4c1906L
                + (long) chunkX * 0x5ac0dbL
                + (long) chunkZ * chunkZ * 0x4307a7L
                + (long) chunkZ * 0x5f24fL
                ^ 0x3ad8025fL;
        Random random = new Random(value);
        return random.nextInt(10) == 0;
    }

    private static long parseSeed(String text) {
        String value = text.trim().toLowerCase(Locale.ROOT).replace(",", "");
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException ignored) {
            return value.hashCode();
        }
    }

    private record ChunkMark(int x, int z, int y) {
    }
}
