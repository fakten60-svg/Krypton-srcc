package com.krypton.clean.modules.misc;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Tool
 * Original native class: dev.krypton.6o
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoTool extends Module {
    private final BoolSetting antiBreak = new BoolSetting("Anti Break", false);
    private final SliderSetting antiBreakPercentage = new SliderSetting("Anti Break Percentage", 5.0, 0.0, 100.0, 1.0);

    private final Timer switchTimer = new Timer();

    public AutoTool() {
        super("Auto Tool", "Module that automatically switches to best tool", Category.MISC);
        registerSettings(antiBreak, antiBreakPercentage);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !player.isAlive() || client.getCurrentScreen() != null) {
            return;
        }
        if (!switchTimer.hasElapsed(100L)) {
            return;
        }
        switchTimer.reset();

        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        BlockHit hit = world.raycast(eye, eye.add(look.multiply(4.5)), 0.1);
        if (hit == null || hit.isEmpty() || !hit.state().isSolid()) {
            return;
        }

        ToolKind kind = requiredTool(hit.state());
        if (kind == ToolKind.NONE) {
            return;
        }

        int bestSlot = findBestTool(player, kind);
        if (bestSlot < 0 || bestSlot == player.getSelectedSlot()) {
            return;
        }
        player.setSelectedSlot(bestSlot);
    }

    @Override
    public void onDisable() {
        switchTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        switchTimer.reset();
    }

    private enum ToolKind {
        NONE,
        PICKAXE,
        AXE,
        SHOVEL
    }

    private ToolKind requiredTool(BlockState state) {
        String path = state.getBlockId().path();
        if (path.contains("leaves") || path.contains("chest") || path.contains("barrel")) {
            return ToolKind.NONE;
        }
        if (isWood(path)) {
            return ToolKind.AXE;
        }
        if (isSoftGround(path)) {
            return ToolKind.SHOVEL;
        }
        if (isStoneLike(path)) {
            return ToolKind.PICKAXE;
        }
        return ToolKind.NONE;
    }

    private boolean isWood(String path) {
        return path.endsWith("_log") || path.endsWith("_wood") || path.endsWith("_planks")
                || path.endsWith("_stem") || path.endsWith("_hyphae")
                || path.contains("fence") || path.endsWith("_door") || path.endsWith("_trapdoor")
                || path.equals("bookshelf") || path.equals("crafting_table");
    }

    private boolean isSoftGround(String path) {
        return path.equals("sand") || path.endsWith("_sand")
                || path.equals("gravel") || path.equals("clay")
                || path.equals("snow") || path.equals("snow_block")
                || path.equals("dirt") || path.endsWith("_dirt")
                || path.equals("grass_block") || path.equals("podzol") || path.equals("mycelium")
                || path.equals("farmland") || path.equals("soul_soil") || path.equals("mud");
    }

    private boolean isStoneLike(String path) {
        return path.contains("stone") || path.contains("ore") || path.contains("deepslate")
                || path.contains("obsidian") || path.contains("netherrack") || path.contains("basalt")
                || path.contains("blackstone") || path.contains("terracotta") || path.contains("brick")
                || path.contains("concrete") || path.contains("quartz") || path.contains("amethyst")
                || path.contains("furnace") || path.contains("anvil") || path.contains("spawner")
                || path.contains("respawn_anchor") || path.contains("ancient_debris")
                || path.contains("iron_block") || path.contains("gold_block") || path.contains("diamond_block")
                || path.contains("netherite_block") || path.contains("emerald_block") || path.contains("lapis_block")
                || path.contains("coal_block") || path.contains("redstone_block") || path.contains("copper_block")
                || path.equals("ice") || path.equals("packed_ice") || path.equals("blue_ice");
    }

    private int findBestTool(ClientPlayerEntity player, ToolKind kind) {
        int bestSlot = -1;
        int bestTier = -1;
        int bestDurability = -1;
        int hotbarSize = Math.min(9, player.getInventory().getMain().size());

        for (int slot = 0; slot < hotbarSize; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            if (stack.isEmpty() || !matchesTool(stack, kind)) {
                continue;
            }
            if (antiBreak.get() && durabilityPercent(stack) < antiBreakPercentage.get()) {
                continue;
            }
            int tier = toolTier(stack);
            int durability = remainingDurability(stack);
            if (tier > bestTier || (tier == bestTier && durability > bestDurability)) {
                bestTier = tier;
                bestDurability = durability;
                bestSlot = slot;
            }
        }
        return bestSlot;
    }

    private boolean matchesTool(ItemStack stack, ToolKind kind) {
        return switch (kind) {
            case PICKAXE -> stack.isPickaxe();
            case AXE -> stack.isAxe();
            case SHOVEL -> stack.isShovel();
            case NONE -> false;
        };
    }

    private int toolTier(ItemStack stack) {
        String name = stack.getItemName();
        if (name.startsWith("netherite_")) {
            return 6;
        }
        if (name.startsWith("diamond_")) {
            return 5;
        }
        if (name.startsWith("iron_")) {
            return 4;
        }
        if (name.startsWith("golden_")) {
            return 3;
        }
        if (name.startsWith("stone_")) {
            return 2;
        }
        return 1;
    }

    private int remainingDurability(ItemStack stack) {
        if (!stack.isDamageable() || stack.getMaxDamage() <= 0) {
            return Integer.MAX_VALUE;
        }
        return stack.getMaxDamage() - stack.getDamage();
    }

    private double durabilityPercent(ItemStack stack) {
        if (!stack.isDamageable() || stack.getMaxDamage() <= 0) {
            return 100.0;
        }
        return 100.0 * remainingDurability(stack) / stack.getMaxDamage();
    }
}
