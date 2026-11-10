package com.krypton.clean.modules.render;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Ore Sim
 * Original native class: dev.krypton.6i
 * Category: Render
 *
 * Confidence: inferred
 */
public final class OreSim extends Module {
    private final TextSetting serverSeed = new TextSetting("Server Seed", "");
    private final SliderSetting keybind = new SliderSetting("Keybind", 5.0, 0.0, 100.0, 1.0);
    private final BoolSetting airCheckOnLoad = new BoolSetting("Air Check On Load", false);
    private final BoolSetting airCheckRecheck = new BoolSetting("Air Check Recheck", false);
    private final BoolSetting tracers = new BoolSetting("Tracers", false);
    private final TextSetting selectedOres = new TextSetting("Selected Ores", "");

    private static final String[] ALL_ORES = {
            "diamond", "gold", "iron", "coal", "redstone", "lapis", "emerald", "copper",
            "ancient_debris", "nether_gold", "nether_quartz"
    };

    private final Timer scanTimer = new Timer();
    private final Map<BlockPos, String> oreCache = new HashMap<>();
    private BlockPos lastCenter;
    private long cachedSeed = Long.MIN_VALUE;

    public OreSim() {
        super("Ore Sim", "Find ores using server seed", Category.RENDER);
        registerSettings(serverSeed, keybind, airCheckOnLoad, airCheckRecheck, tracers, selectedOres);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            oreCache.clear();
            lastCenter = null;
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            oreCache.clear();
            lastCenter = null;
            return;
        }

        long seed = parseSeed(serverSeed.get());
        boolean forced = keybind.getInt() > 0 && client.isKeyDown(keybind.getInt());
        boolean moved = lastCenter == null || player.getBlockPos().distanceTo(lastCenter) > 8.0;
        if (!forced && !moved && !scanTimer.hasElapsed(1500L)) {
            return;
        }
        scanTimer.reset();
        lastCenter = player.getBlockPos();

        if (forced || moved || seed != cachedSeed || oreCache.isEmpty()) {
            regenerate(world, player, seed);
            cachedSeed = seed;
        }
        if (airCheckRecheck.get()) {
            oreCache.entrySet().removeIf(entry -> !world.isAir(entry.getKey()));
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || oreCache.isEmpty()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        Vec3d eye = player.getEyePos();
        for (Map.Entry<BlockPos, String> entry : oreCache.entrySet()) {
            BlockPos pos = entry.getKey();
            Vec3d center = pos.center();
            double distance = center.distanceTo(player.getPos());
            if (distance > 64.0) {
                continue;
            }
            Color color = oreColor(entry.getValue());
            int alpha = distance < 24.0 ? 185 : 120;
            Box box = new Box(pos.x() + 0.22, pos.y() + 0.22, pos.z() + 0.22,
                    pos.x() + 0.78, pos.y() + 0.78, pos.z() + 0.78);
            context.drawBox(box, color, ColorUtil.withAlpha(color, Math.max(18, alpha / 4)),
                    true, true, 1.4f);
            if (tracers.get()) {
                context.drawLine(eye, center, ColorUtil.withAlpha(color, alpha), 1.0f);
            }
        }
    }

    @Override
    public void onDisable() {
        oreCache.clear();
        lastCenter = null;
    }

    @Override
    public void onWorldLeave() {
        oreCache.clear();
        lastCenter = null;
    }

    private void regenerate(World world, ClientPlayerEntity player, long seed) {
        oreCache.clear();
        Set<String> selected = selectedTypes(selectedOres.get());
        int chunkRadius = 3;
        int chunkX = player.getBlockPos().x() >> 4;
        int chunkZ = player.getBlockPos().z() >> 4;
        int oreIndex = 0;
        for (String ore : ALL_ORES) {
            if (!selected.isEmpty() && !matchesSelection(selected, ore)) {
                oreIndex++;
                continue;
            }
            int minY = minY(ore);
            int maxY = maxY(ore);
            for (int cx = -chunkRadius; cx <= chunkRadius; cx++) {
                for (int cz = -chunkRadius; cz <= chunkRadius; cz++) {
                    long base = mix(seed ^ ((long) (chunkX + cx) * 341873128712L)
                            ^ ((long) (chunkZ + cz) * 132897987541L) ^ ((long) oreIndex * 0x9E3779B97F4A7C15L));
                    for (int vein = 0; vein < 3; vein++) {
                        long hash = mix(base + vein * 0xBF58476D1CE4E5B9L);
                        int x = (chunkX + cx) * 16 + (int) Math.floorMod(hash, 16L);
                        int z = (chunkZ + cz) * 16 + (int) Math.floorMod(hash >>> 8, 16L);
                        int y = minY + (int) Math.floorMod(hash >>> 16, (long) (maxY - minY + 1));
                        int size = 1 + (int) Math.floorMod(hash >>> 32, 4L);
                        for (int part = 0; part < size; part++) {
                            int ox = (int) Math.floorMod(hash >>> (36 + part * 5), 3L) - 1;
                            int oy = (int) Math.floorMod(hash >>> (38 + part * 5), 3L) - 1;
                            int oz = (int) Math.floorMod(hash >>> (40 + part * 5), 3L) - 1;
                            BlockPos pos = new BlockPos(x + ox, y + oy, z + oz);
                            if (pos.center().distanceTo(player.getPos()) > 56.0) {
                                continue;
                            }
                            if (airCheckOnLoad.get() && !world.isAir(pos)) {
                                continue;
                            }
                            oreCache.putIfAbsent(pos, ore);
                            if (oreCache.size() >= 4096) {
                                return;
                            }
                        }
                    }
                }
            }
            oreIndex++;
        }
    }

    private static Set<String> selectedTypes(String raw) {
        Set<String> result = new HashSet<>();
        if (raw == null || raw.isBlank()) {
            return result;
        }
        for (String part : raw.split(",")) {
            String value = part.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
            if (!value.isEmpty()) {
                result.add(value);
            }
        }
        return result;
    }

    private static boolean matchesSelection(Set<String> selected, String ore) {
        for (String value : selected) {
            if (value.equals(ore) || ore.contains(value) || value.contains(ore)) {
                return true;
            }
        }
        return false;
    }

    private static long parseSeed(String raw) {
        if (raw == null || raw.isBlank()) {
            return 0L;
        }
        try {
            return Long.parseLong(raw.trim());
        } catch (NumberFormatException ignored) {
            return raw.trim().hashCode();
        }
    }

    private static long mix(long value) {
        value ^= value >>> 33;
        value *= 0xFF51AFD7ED558CCDL;
        value ^= value >>> 33;
        value *= 0xC4CEB9FE1A85EC53L;
        value ^= value >>> 33;
        return value;
    }

    private static int minY(String ore) {
        return switch (ore) {
            case "diamond", "redstone" -> -59;
            case "gold" -> -48;
            case "iron" -> -24;
            case "coal" -> 0;
            case "lapis" -> -32;
            case "emerald" -> -16;
            case "copper" -> -16;
            case "ancient_debris" -> -8;
            default -> 0;
        };
    }

    private static int maxY(String ore) {
        return switch (ore) {
            case "diamond", "redstone" -> 15;
            case "gold" -> 30;
            case "iron" -> 56;
            case "coal", "nether_gold", "nether_quartz" -> 90;
            case "lapis" -> 32;
            case "emerald" -> 80;
            case "copper" -> 64;
            case "ancient_debris" -> 8;
            default -> 64;
        };
    }

    private static Color oreColor(String ore) {
        return switch (ore) {
            case "diamond" -> new Color(80, 235, 235);
            case "gold" -> new Color(255, 205, 60);
            case "iron" -> new Color(215, 190, 170);
            case "coal" -> new Color(80, 80, 85);
            case "redstone" -> new Color(255, 55, 55);
            case "lapis" -> new Color(70, 110, 255);
            case "emerald" -> new Color(55, 230, 110);
            case "copper" -> new Color(235, 130, 80);
            case "ancient_debris" -> new Color(180, 100, 70);
            case "nether_gold" -> new Color(255, 160, 50);
            case "nether_quartz" -> new Color(245, 235, 225);
            default -> new Color(200, 200, 200);
        };
    }
}
