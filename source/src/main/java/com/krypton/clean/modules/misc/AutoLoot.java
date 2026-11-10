package com.krypton.clean.modules.misc;

import com.krypton.clean.game.Block;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;
import java.util.Set;

/**
 * Krypton module: Auto Loot
 * Original native class: dev.krypton.6V
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoLoot extends Module {
    // Hold this key to loot
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    private final SliderSetting keybind = new SliderSetting("Keybind", 0.0, 0.0, 100.0, 1.0);
    // Minimum Pearls to drop
    // Kept for registry parity: the clean API has no inventory drop call to apply this threshold.
    private final SliderSetting minimumPearls = new SliderSetting("Minimum Pearls", 0.0, 0.0, 100.0, 1.0);

    private static final Set<Block> CONTAINERS = Set.of(
            Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST, Blocks.BARREL,
            Blocks.SHULKER_BOX, Blocks.HOPPER, Blocks.DROPPER, Blocks.DISPENSER,
            Blocks.FURNACE, Blocks.BLAST_FURNACE, Blocks.SMOKER);

    private final Timer lootTimer = new Timer();
    private String lastOpened = "";

    public AutoLoot() {
        super("Auto Loot", "Automatically Loots for you", Category.MISC);
        registerSettings(activateKey, keybind, minimumPearls);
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
        if (!isKeyDown(activateKey.get())) {
            return;
        }

        long cooldown = Math.max(150L, (long) keybind.get());
        if (!lootTimer.hasElapsed(cooldown)) {
            return;
        }

        BlockPos container = findNearestContainer(world, player, 4.5);
        if (container == null) {
            return;
        }

        InteractionManager.getInstance().useItemOnBlock(
                container, player.getHeldItem(), player.getSelectedSlot());
        lastOpened = container.toString();
        lootTimer.reset();
    }

    @Override
    public void onDisable() {
        lootTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        lootTimer.reset();
        lastOpened = "";
    }

    public String getLastOpened() {
        return lastOpened;
    }

    /**
     * Bounded cube scan around the player. Pulses are spaced by the loot timer so a busy area
     * with many containers cannot turn into a per-tick scan.
     */
    private BlockPos findNearestContainer(World world, ClientPlayerEntity player, double range) {
        BlockPos origin = player.getBlockPos();
        int horizontal = (int) Math.ceil(range);
        int vertical = 3;
        BlockPos best = null;
        double bestDistance = range * range;

        for (int dx = -horizontal; dx <= horizontal; dx++) {
            for (int dy = -vertical; dy <= vertical; dy++) {
                for (int dz = -horizontal; dz <= horizontal; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    BlockState state = world.getBlockState(pos);
                    if (state.isAir() || !CONTAINERS.contains(state.getBlock())) {
                        continue;
                    }
                    double distance = pos.center().squaredDistanceTo(player.getEyePos());
                    if (distance <= bestDistance) {
                        bestDistance = distance;
                        best = pos;
                    }
                }
            }
        }
        return best;
    }

    private boolean isKeyDown(String binding) {
        int code = keyCode(binding);
        return code >= 0 && MinecraftClient.getInstance().isKeyDown(code);
    }

    private static int keyCode(String binding) {
        if (binding == null) {
            return -1;
        }
        String key = binding.trim().toLowerCase(Locale.ROOT);
        if (key.isEmpty() || key.equals("unbound") || key.equals("none")) {
            return -1;
        }
        if (key.startsWith("key.keyboard.")) {
            key = key.substring("key.keyboard.".length());
        }

        if (key.length() == 1) {
            char character = key.charAt(0);
            if (character >= 'a' && character <= 'z') {
                return 65 + (character - 'a');
            }
            if (character >= '0' && character <= '9') {
                return 48 + (character - '0');
            }
        }
        if (key.length() <= 3 && key.startsWith("f")) {
            try {
                int number = Integer.parseInt(key.substring(1));
                if (number >= 1 && number <= 12) {
                    return 289 + number;
                }
            } catch (NumberFormatException ignored) {
                return -1;
            }
        }

        switch (key) {
            case "space":
                return 32;
            case "tab":
                return 258;
            case "enter":
                return 257;
            case "escape":
                return 256;
            case "left shift":
                return 340;
            case "left control":
                return 341;
            case "left alt":
                return 342;
            default:
                return -1;
        }
    }
}
