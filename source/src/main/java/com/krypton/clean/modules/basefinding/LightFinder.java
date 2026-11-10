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
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Light Finder
 * Original native class: dev.krypton.58
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class LightFinder extends Module {
    private final TextSetting keybind = new TextSetting("Keybind", "");
    private final SliderSetting alpha = new SliderSetting("Alpha", 76.0, 0.0, 100.0, 1.0);
    // Chunks around you that are drawn
    private final SliderSetting renderDistance = new SliderSetting("Render Distance", 8.0, 0.0, 100.0, 1.0);
    // Darken the colour with the light level, so a source reads brighter than the falloff around it. Off draws every lit block flat
    private final BoolSetting shadeByLevel = new BoolSetting("Shade By Level", false);

    private static final Set<String> LIGHT_BLOCKS = Set.of(
            "torch", "wall_torch", "lantern", "soul_lantern", "glowstone", "sea_lantern",
            "shroomlight", "campfire", "soul_campfire", "fire", "soul_fire", "magma_block",
            "lava", "beacon", "jack_o_lantern", "redstone_lamp", "end_rod"
    );

    private final Map<Long, List<BlockPos>> sourcesByColumn = new HashMap<>();
    private final Map<SectionKey, Integer> sectionCounts = new HashMap<>();
    private int scanIndex;
    private int baseX;
    private int baseZ;
    private int width;
    private int lastChunkX = Integer.MIN_VALUE;
    private int lastChunkZ = Integer.MIN_VALUE;
    private int lastRadius = -1;
    private boolean visible = true;

    public LightFinder() {
        super("Light Finder", "Renders all light sections for base finding", Category.BASE_FINDING);
        registerSettings(keybind, alpha, renderDistance, shadeByLevel);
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
        int budget = 128;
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
        if (!isEnabled() || !visible || context == null || sectionCounts.isEmpty()) {
            return;
        }
        int alphaValue = (int) MathUtil.clamp(alpha.get(), 0.0, 255.0);
        for (Map.Entry<SectionKey, Integer> entry : sectionCounts.entrySet()) {
            int count = entry.getValue();
            if (count <= 0) {
                continue;
            }
            SectionKey key = entry.getKey();
            double minX = key.x * 16.0;
            double minY = key.y * 16.0;
            double minZ = key.z * 16.0;
            Box box = new Box(minX, minY, minZ, minX + 16.0, minY + 16.0, minZ + 16.0);
            float strength = shadeByLevel.get() ? MathUtil.clamp(count / 6.0f, 0.25f, 1.0f) : 1.0f;
            int fillAlpha = (int) MathUtil.clamp(alphaValue * strength, 0.0, 255.0);
            Color fill = new Color(255, (int) (205 * strength), (int) (80 * strength), fillAlpha);
            Color outline = new Color(255, 235, 150, Math.min(255, fillAlpha + 70));
            context.drawBox(box, outline, fill, true, true);
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (matchesKey(keybind.get(), key)) {
            visible = !visible;
        }
    }

    @Override
    public void onDisable() {
        sourcesByColumn.clear();
        sectionCounts.clear();
        scanIndex = 0;
        width = 0;
        lastChunkX = Integer.MIN_VALUE;
        lastChunkZ = Integer.MIN_VALUE;
        lastRadius = -1;
        visible = true;
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void resetScan(int chunkX, int chunkZ, int radius) {
        sourcesByColumn.clear();
        sectionCounts.clear();
        width = (radius * 2 + 1) * 16;
        baseX = (chunkX - radius) * 16;
        baseZ = (chunkZ - radius) * 16;
        scanIndex = 0;
    }

    private void scanColumn(World world, PlayerEntity player, int x, int z) {
        long key = columnKey(x, z);
        List<BlockPos> previous = sourcesByColumn.remove(key);
        if (previous != null) {
            for (BlockPos pos : previous) {
                removeFromSection(pos);
            }
        }
        int top = player.getBlockPos().y() + 24;
        int bottom = Math.max(-64, player.getBlockPos().y() - 40);
        List<BlockPos> sources = new ArrayList<>();
        for (int y = top; y >= bottom; y--) {
            String path = world.getBlockState(x, y, z).getBlock().getPath();
            if (LIGHT_BLOCKS.contains(path)) {
                BlockPos pos = new BlockPos(x, y, z);
                sources.add(pos);
                addToSection(pos);
            }
        }
        if (!sources.isEmpty()) {
            sourcesByColumn.put(key, sources);
        }
    }

    private void addToSection(BlockPos pos) {
        SectionKey key = new SectionKey(Math.floorDiv(pos.x(), 16), Math.floorDiv(pos.y(), 16), Math.floorDiv(pos.z(), 16));
        sectionCounts.merge(key, 1, Integer::sum);
    }

    private void removeFromSection(BlockPos pos) {
        SectionKey key = new SectionKey(Math.floorDiv(pos.x(), 16), Math.floorDiv(pos.y(), 16), Math.floorDiv(pos.z(), 16));
        Integer current = sectionCounts.get(key);
        if (current == null || current <= 1) {
            sectionCounts.remove(key);
        } else {
            sectionCounts.put(key, current - 1);
        }
    }

    private static long columnKey(int x, int z) {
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

    private record SectionKey(int x, int y, int z) {
    }
}
