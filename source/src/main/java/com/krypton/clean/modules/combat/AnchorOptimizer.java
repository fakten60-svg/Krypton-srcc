package com.krypton.clean.modules.combat;

import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.event.SoundEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.util.Timer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Krypton module: Anchor Optimizer
 * Original native class: dev.krypton.50
 * Category: Combat
 * Confidence: inferred
 *
 * Keeps a small client-side cache of nearby respawn anchors. When an explosion
 * sound arrives the matching anchor block is removed locally right away so a
 * new anchor can be placed without waiting for the block update.
 */
public final class AnchorOptimizer extends Module {
    private final Set<BlockPos> anchors = new HashSet<>();
    private final Timer scanTimer = new Timer();

    public AnchorOptimizer() {
        super("Anchor Optimizer", "Makes exploded anchors disappear instantly client-side so you can place the next one faster", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !scanTimer.hasElapsed(250L)) {
            return;
        }
        BlockPos origin = player.getBlockPos();
        Set<BlockPos> found = new HashSet<>();
        for (int dx = -6; dx <= 6 && found.size() < 128; dx++) {
            for (int dy = -3; dy <= 3 && found.size() < 128; dy++) {
                for (int dz = -6; dz <= 6 && found.size() < 128; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    if (world.getBlockState(pos).isOf(Blocks.RESPAWN_ANCHOR)) {
                        found.add(pos);
                    }
                }
            }
        }
        anchors.clear();
        anchors.addAll(found);
        scanTimer.reset();
    }

    @Override
    public void onBlockUpdate(BlockUpdateEvent event) {
        if (event == null || event.getPos() == null) {
            return;
        }
        if (event.getState() != null && event.getState().isOf(Blocks.RESPAWN_ANCHOR)) {
            if (anchors.size() < 128) {
                anchors.add(event.getPos());
            }
        } else {
            anchors.remove(event.getPos());
        }
    }

    @Override
    public void onSound(SoundEvent event) {
        if (event == null || event.getPosition() == null) {
            return;
        }
        String identifier = event.getIdentifier() == null ? "" : event.getIdentifier().toLowerCase();
        if (!identifier.contains("explode") && !identifier.contains("explosion")) {
            return;
        }
        World world = MinecraftClient.getInstance().getWorld();
        if (world == null) {
            return;
        }

        List<BlockPos> snapshot = new ArrayList<>(anchors);
        for (BlockPos pos : snapshot) {
            if (pos.center().squaredDistanceTo(event.getPosition()) <= 36.0) {
                clearAnchor(world, pos);
            }
        }

        Vec3d soundPos = event.getPosition();
        BlockPos center = new BlockPos((int) Math.floor(soundPos.x), (int) Math.floor(soundPos.y), (int) Math.floor(soundPos.z));
        for (int dx = -4; dx <= 4; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -4; dz <= 4; dz++) {
                    BlockPos pos = center.add(dx, dy, dz);
                    if (world.getBlockState(pos).isOf(Blocks.RESPAWN_ANCHOR)
                            && pos.center().squaredDistanceTo(soundPos) <= 36.0) {
                        clearAnchor(world, pos);
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        anchors.clear();
        scanTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void clearAnchor(World world, BlockPos pos) {
        if (world.getBlockState(pos).isOf(Blocks.RESPAWN_ANCHOR)) {
            world.setBlockState(pos, new BlockState(Blocks.AIR));
        }
        anchors.remove(pos);
    }
}
