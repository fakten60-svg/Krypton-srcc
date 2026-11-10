package com.krypton.clean.modules.render;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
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
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Krypton module: Storage ESP
 * Original native class: dev.krypton.6T
 * Category: Render
 *
 * Confidence: inferred
 */
public final class StorageESP extends Module {
    private final SliderSetting alpha = new SliderSetting("Alpha", 125.0, 0.0, 100.0, 1.0);
    // Draws a line from your player to the storage block
    private final BoolSetting tracers = new BoolSetting("Tracers", false);
    // Chunk radius around the player that gets walked for storage blocks
    private final SliderSetting renderDistance = new SliderSetting("Render Distance", 8.0, 0.0, 100.0, 1.0);
    private final TextSetting keybind = new TextSetting("Keybind", "");

    private final Timer scanTimer = new Timer();
    private final Map<BlockPos, String> storageCache = new HashMap<>();
    private boolean scanning;
    private BlockPos scanCenter;
    private int scanRadius;
    private int cursorX;
    private int cursorY;
    private int cursorZ;
    private int minY;
    private int maxY;

    public StorageESP() {
        super("Storage ESP", "Renders storage blocks through walls", Category.RENDER);
        registerSettings(alpha, tracers, renderDistance, keybind);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            storageCache.clear();
            scanning = false;
            scanCenter = null;
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            storageCache.clear();
            scanning = false;
            scanCenter = null;
            return;
        }

        if (scanning && scanCenter != null && scanCenter.distanceTo(player.getBlockPos()) > 32.0) {
            scanning = false;
        }
        if (!scanning && (scanCenter == null || scanTimer.hasElapsed(2500L)
                || scanCenter.distanceTo(player.getBlockPos()) > 16.0)) {
            startScan(player.getBlockPos());
        }

        if (scanning) {
            int budget = 8000;
            while (budget-- > 0 && scanning) {
                BlockPos pos = new BlockPos(scanCenter.x() + cursorX, cursorY, scanCenter.z() + cursorZ);
                String id = storageId(world.getBlockState(pos));
                if (id != null) {
                    storageCache.put(pos, id);
                }
                advanceCursor();
            }
        }

        double keepRange = scanRadius + 16.0;
        storageCache.entrySet().removeIf(entry -> entry.getKey().center().distanceTo(player.getPos()) > keepRange);
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || storageCache.isEmpty()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        int opacity = (int) Math.round(MathUtil.clamp(alpha.get(), 0.0, 100.0) * 2.55);
        if (opacity <= 2) {
            return;
        }
        Vec3d eye = player.getEyePos();
        for (Map.Entry<BlockPos, String> entry : storageCache.entrySet()) {
            BlockPos pos = entry.getKey();
            if (pos.center().distanceTo(player.getPos()) > scanRadius + 8.0) {
                continue;
            }
            Color base = storageColor(entry.getValue());
            Color outline = ColorUtil.withAlpha(base, opacity);
            Color fill = ColorUtil.withAlpha(base, Math.max(10, opacity / 5));
            Box box = new Box(pos.x() + 0.03, pos.y() + 0.03, pos.z() + 0.03,
                    pos.x() + 0.97, pos.y() + 0.97, pos.z() + 0.97);
            context.drawBox(box, outline, fill, true, true, 1.5f);
            if (tracers.get()) {
                context.drawTracer(eye, pos.center(), outline, 1.0f);
            }
        }
    }

    @Override
    public void onDisable() {
        storageCache.clear();
        scanning = false;
        scanCenter = null;
    }

    @Override
    public void onWorldLeave() {
        storageCache.clear();
        scanning = false;
        scanCenter = null;
    }

    private void startScan(BlockPos center) {
        scanCenter = center;
        scanRadius = (int) MathUtil.clamp(renderDistance.get() * 8.0, 8.0, 64.0);
        minY = center.y() - 24;
        maxY = center.y() + 24;
        cursorX = -scanRadius;
        cursorY = minY;
        cursorZ = -scanRadius;
        scanning = true;
        scanTimer.reset();
    }

    private void advanceCursor() {
        cursorY++;
        if (cursorY <= maxY) {
            return;
        }
        cursorY = minY;
        cursorZ++;
        if (cursorZ <= scanRadius) {
            return;
        }
        cursorZ = -scanRadius;
        cursorX++;
        if (cursorX > scanRadius) {
            scanning = false;
        }
    }

    private static String storageId(BlockState state) {
        if (state == null || state.isAir()) {
            return null;
        }
        String path = state.getBlock().getPath().toLowerCase(Locale.ROOT);
        if (path.endsWith("shulker_box")) {
            return "shulker_box";
        }
        return switch (path) {
            case "chest", "trapped_chest", "ender_chest", "barrel", "hopper", "dropper",
                    "dispenser", "furnace", "blast_furnace", "smoker" -> path;
            default -> null;
        };
    }

    private static Color storageColor(String id) {
        return switch (id) {
            case "ender_chest" -> new Color(155, 80, 255);
            case "barrel" -> new Color(205, 150, 80);
            case "shulker_box" -> new Color(230, 100, 220);
            case "hopper" -> new Color(150, 155, 165);
            case "furnace", "blast_furnace", "smoker" -> new Color(120, 125, 135);
            case "dropper", "dispenser" -> new Color(110, 160, 180);
            default -> new Color(255, 175, 65);
        };
    }
}
