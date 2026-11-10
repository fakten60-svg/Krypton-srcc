package com.krypton.clean.modules.donut;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Krypton module: Netherite Finder
 * Original native class: dev.krypton.5J
 * Category: Donut
 * Confidence: inferred
 */
public final class NetheriteFinder extends Module {
    private final SliderSetting alpha = new SliderSetting("Alpha", 125.0, 0.0, 100.0, 1.0);
    private final SliderSetting range = new SliderSetting("Range", 5.0, 0.0, 100.0, 1.0);

    private final List<BlockPos> found = new ArrayList<>();
    private final Timer scanTimer = new Timer();

    public NetheriteFinder() {
        super("Netherite Finder", "Finds netherites", Category.DONUT);
        registerSettings(alpha, range);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        if (world == null || client.getPlayer() == null) {
            return;
        }
        if (!scanTimer.hasElapsed(500L)) {
            return;
        }
        scanTimer.reset();
        scan(world, client);
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null || found.isEmpty()) {
            return;
        }
        int alphaValue = (int) MathUtil.clamp(alpha.get(), 0.0, 255.0);
        Color fill = new Color(92, 74, 108, alphaValue);
        Color outline = new Color(178, 148, 200, Math.min(255, alphaValue + 80));
        for (BlockPos pos : found) {
            Box box = new Box(pos.x(), pos.y(), pos.z(), pos.x() + 1.0, pos.y() + 1.0, pos.z() + 1.0);
            context.drawBox(box, outline, fill, true, true);
        }
    }

    @Override
    public void onWorldLeave() {
        found.clear();
        scanTimer.reset();
    }

    @Override
    public void onDisable() {
        found.clear();
    }

    private void scan(World world, MinecraftClient client) {
        found.clear();
        BlockPos origin = client.getPlayer().getBlockPos();
        int radius = MathUtil.clamp(range.getInt(), 1, 16);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    if (world.getBlockState(pos).isOf(Blocks.ANCIENT_DEBRIS)
                            || world.getBlockState(pos).isOf(Blocks.NETHERITE_BLOCK)) {
                        found.add(pos);
                    }
                }
            }
        }
    }
}
