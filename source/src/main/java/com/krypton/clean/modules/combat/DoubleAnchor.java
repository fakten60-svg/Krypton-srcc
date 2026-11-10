package com.krypton.clean.modules.combat;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Krypton module: Double Anchor
 * Original native class: dev.krypton.5h
 * Category: Combat
 * Confidence: inferred
 *
 * Runs a six-step anchor sequence: place, charge, detonate, then repeat the
 * same sequence on a second support block and finally switch back to a totem.
 */
public final class DoubleAnchor extends Module {
    // Key that starts double anchoring
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting totemSlot = new SliderSetting("Totem Slot", 1.0, 0.0, 100.0, 1.0);

    private final Timer phaseTimer = new Timer();
    private final List<BlockPos> placements = new ArrayList<>();
    private boolean activationRequested;
    private int phase;

    public DoubleAnchor() {
        super("Double Anchor", "Automatically Places 2 anchors", Category.COMBAT);
        registerSettings(activateKey, switchDelay, totemSlot);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null) {
            return;
        }

        if (phase == 0) {
            if (!activationRequested) {
                return;
            }
            placements.clear();
            findPlacements(player, world, placements);
            if (placements.isEmpty()) {
                finishSequence();
                return;
            }
            if (placements.size() == 1) {
                placements.add(placements.get(0));
            }
            phase = 1;
            phaseTimer.reset();
            return;
        }

        if (!phaseTimer.hasElapsed(Math.max(100L, delayMillis(switchDelay.get())))) {
            return;
        }

        switch (phase) {
            case 1 -> {
                if (!placeAnchor(player, placements.get(0))) {
                    finishSequence();
                    return;
                }
                phase = 2;
            }
            case 2 -> {
                if (!useGlowstone(player, placements.get(0))) {
                    phase = 4;
                } else {
                    phase = 3;
                }
            }
            case 3 -> {
                useGlowstone(player, placements.get(0));
                world.setBlockState(placements.get(0), new BlockState(Blocks.AIR));
                phase = 4;
            }
            case 4 -> {
                if (!placeAnchor(player, placements.get(1))) {
                    finishSequence();
                    return;
                }
                phase = 5;
            }
            case 5 -> {
                if (!useGlowstone(player, placements.get(1))) {
                    phase = 7;
                } else {
                    phase = 6;
                }
            }
            case 6 -> {
                useGlowstone(player, placements.get(1));
                world.setBlockState(placements.get(1), new BlockState(Blocks.AIR));
                phase = 7;
            }
            case 7 -> {
                selectTotemSlot(player);
                finishSequence();
                return;
            }
            default -> finishSequence();
        }
        phaseTimer.reset();
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (pressed && bindingMatches(key)) {
            activationRequested = true;
        }
    }

    @Override
    public void onDisable() {
        finishSequence();
    }

    @Override
    public void onWorldLeave() {
        finishSequence();
    }

    private boolean placeAnchor(PlayerEntity player, BlockPos placement) {
        int slot = ensureHotbarItem(player, "respawn_anchor");
        if (slot < 0) {
            return false;
        }
        player.setSelectedSlot(slot);
        rotateTo(player, placement.center());
        InteractionManager.getInstance().placeBlock(placement, slot);
        return true;
    }

    private boolean useGlowstone(PlayerEntity player, BlockPos anchor) {
        int slot = player.getInventory().findHotbarSlot("glowstone");
        if (slot < 0) {
            return false;
        }
        ItemStack glowstone = player.getInventory().getStack(slot);
        player.setSelectedSlot(slot);
        rotateTo(player, anchor.center());
        InteractionManager.getInstance().useItemOnBlock(anchor, glowstone, slot);
        return true;
    }

    private void findPlacements(PlayerEntity player, World world, List<BlockPos> result) {
        Vec3d eyes = player.getEyePos();
        Vec3d end = eyes.add(RotationUtil.lookVector(player.getYaw(), player.getPitch()).multiply(5.0));
        BlockHit hit = world.raycast(eyes, end, 0.2);
        if (!hit.isEmpty() && hit.pos() != null) {
            BlockPos placement = hit.pos().up();
            if (isValidPlacement(world, placement, player)) {
                result.add(placement);
            }
        }

        BlockPos origin = player.getBlockPos();
        List<BlockPos> candidates = new ArrayList<>();
        for (int dx = -4; dx <= 4; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -4; dz <= 4; dz++) {
                    BlockPos placement = origin.add(dx, dy, dz);
                    if (isValidPlacement(world, placement, player) && !result.contains(placement)) {
                        candidates.add(placement);
                    }
                }
            }
        }
        candidates.sort(Comparator.comparingDouble(pos -> pos.center().squaredDistanceTo(end)));
        for (BlockPos candidate : candidates) {
            if (result.size() >= 2) {
                break;
            }
            if (!result.contains(candidate)) {
                result.add(candidate);
            }
        }
    }

    private boolean isValidPlacement(World world, BlockPos placement, PlayerEntity player) {
        return world.isReplaceable(placement)
                && world.getBlockState(placement.down()).isSolid()
                && !placement.equals(player.getBlockPos())
                && !placement.equals(player.getBlockPos().up());
    }

    private void selectTotemSlot(PlayerEntity player) {
        int slot = MathUtil.clamp(totemSlot.getInt() - 1, 0, 8);
        PlayerInventory inventory = player.getInventory();
        if (inventory.getStack(slot).isTotem()) {
            player.setSelectedSlot(slot);
            return;
        }
        int found = inventory.findHotbarSlot("totem_of_undying");
        if (found >= 0) {
            player.setSelectedSlot(found);
        }
    }

    private int ensureHotbarItem(PlayerEntity player, String path) {
        PlayerInventory inventory = player.getInventory();
        int selected = inventory.getSelectedSlot();
        if (inventory.getStack(selected).is(path)) {
            return selected;
        }
        int hotbar = inventory.findHotbarSlot(path);
        if (hotbar >= 0) {
            return hotbar;
        }
        int source = inventory.findSlot(path);
        if (source >= 9) {
            ItemStack old = inventory.getStack(selected);
            inventory.setStack(selected, inventory.getStack(source));
            inventory.setStack(source, old);
            return selected;
        }
        return -1;
    }

    private void rotateTo(PlayerEntity player, Vec3d point) {
        player.setRotation(
                RotationUtil.yawTo(player.getEyePos(), point),
                RotationUtil.pitchTo(player.getEyePos(), point)
        );
    }

    private void finishSequence() {
        phase = 0;
        activationRequested = false;
        placements.clear();
        phaseTimer.reset();
    }

    private long delayMillis(double ticks) {
        return (long) (Math.max(0.0, ticks) * 50.0);
    }

    private boolean bindingMatches(int key) {
        String binding = activateKey.get();
        if (binding == null) {
            return false;
        }
        String normalized = binding.trim().toLowerCase();
        if (normalized.isEmpty() || normalized.equals("unbound")) {
            return false;
        }
        if (normalized.startsWith("key.keyboard.")) {
            normalized = normalized.substring("key.keyboard.".length());
        } else if (normalized.startsWith("keyboard.")) {
            normalized = normalized.substring("keyboard.".length());
        } else if (normalized.startsWith("key.")) {
            normalized = normalized.substring("key.".length());
        }
        return normalized.equals(keyName(key)) || normalized.equals(String.valueOf(key));
    }

    private String keyName(int key) {
        if (key >= 65 && key <= 90) {
            return String.valueOf((char) key).toLowerCase();
        }
        if (key >= 48 && key <= 57) {
            return String.valueOf((char) key);
        }
        return switch (key) {
            case 32 -> "space";
            case 256 -> "escape";
            case 257 -> "enter";
            case 258 -> "tab";
            case 259 -> "backspace";
            case 262 -> "right";
            case 263 -> "left";
            case 264 -> "down";
            case 265 -> "up";
            case 340 -> "left_shift";
            case 341 -> "left_control";
            case 342 -> "left_alt";
            case 344 -> "right_shift";
            case 345 -> "right_control";
            case 346 -> "right_alt";
            default -> "key_" + key;
        };
    }
}
