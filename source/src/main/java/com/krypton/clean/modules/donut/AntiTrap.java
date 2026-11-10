package com.krypton.clean.modules.donut;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.ArrayList;
import java.util.List;

/**
 * Krypton module: Anti Trap
 * Original native class: dev.krypton.59
 * Category: Donut
 * Confidence: inferred
 */
public final class AntiTrap extends Module {
    private final Timer actionTimer = new Timer();
    private final Timer commandTimer = new Timer();
    private int trappedTicks;
    private int hazardTicks;

    public AntiTrap() {
        super("Anti Trap", "Module that helps you escape Polish traps", Category.DONUT);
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
        BlockPos feet = floorPos(client.getPlayer().getPos().x, client.getPlayer().getPos().y + 0.1, client.getPlayer().getPos().z);
        BlockPos head = feet.up();

        List<BlockPos> hazards = new ArrayList<>();
        if (isHazard(world.getBlockState(feet))) {
            hazards.add(feet);
        }
        if (isHazard(world.getBlockState(head))) {
            hazards.add(head);
        }
        if (!hazards.isEmpty()) {
            hazardTicks++;
            if (actionTimer.hasElapsed(180L)) {
                actionTimer.reset();
                for (BlockPos hazard : hazards) {
                    breakAt(client, hazard);
                }
            }
            if (hazardTicks > 40 && commandTimer.hasElapsed(8000L)) {
                commandTimer.reset();
                client.sendCommand("spawn");
            }
            return;
        }
        hazardTicks = 0;

        if (isEnclosed(world, feet, head)) {
            trappedTicks++;
        } else {
            trappedTicks = 0;
            return;
        }

        if (actionTimer.hasElapsed(220L)) {
            actionTimer.reset();
            BlockPos escape = findEscapeBlock(world, feet, head);
            if (escape != null) {
                breakAt(client, escape);
            }
        }
        if (trappedTicks > 50 && commandTimer.hasElapsed(7000L)) {
            commandTimer.reset();
            client.sendChat("\u00a7c[Krypton] \u00a7fTrap detected, requesting spawn.");
            client.sendCommand("spawn");
        }
    }

    @Override
    public void onWorldLeave() {
        trappedTicks = 0;
        hazardTicks = 0;
        actionTimer.reset();
        commandTimer.reset();
    }

    @Override
    public void onDisable() {
        trappedTicks = 0;
        hazardTicks = 0;
    }

    private static void breakAt(MinecraftClient client, BlockPos pos) {
        if (client.getPlayer() == null) {
            return;
        }
        InteractionManager interaction = InteractionManager.getInstance();
        client.setRotation(
                (float) Math.toDegrees(Math.atan2(pos.z() + 0.5 - client.getPlayer().getZ(), pos.x() + 0.5 - client.getPlayer().getX())) - 90.0f,
                (float) -Math.toDegrees(Math.atan2(pos.y() + 0.5 - (client.getPlayer().getY() + 1.62),
                        Math.hypot(pos.x() + 0.5 - client.getPlayer().getX(), pos.z() + 0.5 - client.getPlayer().getZ()))));
        interaction.swingHand(true);
        interaction.breakBlock(pos);
    }

    private static boolean isEnclosed(World world, BlockPos feet, BlockPos head) {
        if (!isSolid(world, feet.down())) {
            return false;
        }
        if (!isSolid(world, head.up())) {
            return false;
        }
        return isSolid(world, feet.north()) && isSolid(world, feet.south())
                && isSolid(world, feet.west()) && isSolid(world, feet.east())
                && isSolid(world, head.north()) && isSolid(world, head.south())
                && isSolid(world, head.west()) && isSolid(world, head.east());
    }

    private static BlockPos findEscapeBlock(World world, BlockPos feet, BlockPos head) {
        BlockPos[] blocks = {
                feet.up(2), feet.north(), feet.south(), feet.west(), feet.east(), feet.down(),
                head.north(), head.south(), head.west(), head.east()
        };
        BlockPos[] exits = {
                feet.up(3), feet.north().north(), feet.south().south(), feet.west().west(), feet.east().east(),
                feet.down().down(),
                head.north().north(), head.south().south(), head.west().west(), head.east().east()
        };
        for (int i = 0; i < blocks.length; i++) {
            if (isSolid(world, blocks[i]) && !isSolid(world, exits[i])) {
                return blocks[i];
            }
        }
        return null;
    }

    private static boolean isHazard(BlockState state) {
        if (state == null || state.isAir()) {
            return false;
        }
        String path = state.getBlock().getPath();
        return path.equals("cobweb") || path.equals("scaffolding") || path.equals("respawn_anchor")
                || path.equals("powder_snow") || path.equals("lava") || path.equals("fire")
                || path.equals("soul_fire") || path.equals("magma_block");
    }

    private static boolean isSolid(World world, BlockPos pos) {
        return world.getBlockState(pos).isSolid();
    }

    private static BlockPos floorPos(double x, double y, double z) {
        return new BlockPos((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
    }
}
