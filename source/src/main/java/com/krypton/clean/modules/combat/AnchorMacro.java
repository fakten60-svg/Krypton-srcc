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

import java.util.HashSet;
import java.util.Set;

/**
 * Krypton module: Anchor Macro
 * Original native class: dev.krypton.55
 * Category: Combat
 * Confidence: inferred
 *
 * Finds a nearby respawn anchor, charges it with glowstone and detonates it.
 * When no anchor exists it places one on the closest valid support block.
 */
public final class AnchorMacro extends Module {
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting glowstoneDelay = new SliderSetting("Glowstone Delay", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting keybind = new SliderSetting("Keybind", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting totemSlot = new SliderSetting("Totem Slot", 1.0, 0.0, 100.0, 1.0);

    private final Timer switchTimer = new Timer();
    private final Timer glowstoneTimer = new Timer();
    private final Set<BlockPos> chargedAnchors = new HashSet<>();
    private BlockPos cachedAnchor;

    public AnchorMacro() {
        super("Anchor Macro", "Automatically blows up respawn anchors for you", Category.COMBAT);
        registerSettings(switchDelay, glowstoneDelay, keybind, totemSlot);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !activationAllowed(client)) {
            return;
        }

        if (cachedAnchor == null || !world.getBlockState(cachedAnchor).isOf(Blocks.RESPAWN_ANCHOR)) {
            cachedAnchor = findNearbyAnchor(player, world, 5.0);
        }
        if (cachedAnchor != null) {
            handleAnchor(player, world, cachedAnchor);
            return;
        }

        if (!switchTimer.hasElapsed(delayMillis(switchDelay.get()))) {
            return;
        }
        BlockPos placement = findPlacement(player, world);
        if (placement == null) {
            return;
        }
        int slot = ensureHotbarItem(player, "respawn_anchor");
        if (slot < 0) {
            return;
        }
        player.setSelectedSlot(slot);
        rotateTo(player, placement.center());
        InteractionManager.getInstance().placeBlock(placement, slot);
        switchTimer.reset();
    }

    @Override
    public void onDisable() {
        cachedAnchor = null;
        chargedAnchors.clear();
        switchTimer.reset();
        glowstoneTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private void handleAnchor(ClientPlayerEntity player, World world, BlockPos anchor) {
        int slot = findHotbarItem(player, "glowstone");
        if (slot < 0) {
            return;
        }
        if (!switchTimer.hasElapsed(delayMillis(switchDelay.get()))) {
            return;
        }
        ItemStack glowstone = player.getInventory().getStack(slot);
        if (!chargedAnchors.contains(anchor)) {
            player.setSelectedSlot(slot);
            rotateTo(player, anchor.center());
            InteractionManager.getInstance().useItemOnBlock(anchor, glowstone, slot);
            chargedAnchors.add(anchor);
            glowstoneTimer.reset();
            switchTimer.reset();
            return;
        }
        if (!glowstoneTimer.hasElapsed(delayMillis(glowstoneDelay.get()))) {
            return;
        }
        player.setSelectedSlot(slot);
        rotateTo(player, anchor.center());
        InteractionManager.getInstance().useItemOnBlock(anchor, glowstone, slot);
        chargedAnchors.remove(anchor);
        if (world.getBlockState(anchor).isOf(Blocks.RESPAWN_ANCHOR)) {
            world.setBlockState(anchor, new BlockState(Blocks.AIR));
        }
        cachedAnchor = null;
        switchTimer.reset();
        selectTotem(player);
    }

    private BlockPos findNearbyAnchor(PlayerEntity player, World world, double range) {
        BlockPos origin = player.getBlockPos();
        BlockPos best = null;
        double bestDistance = range * range;
        int radius = (int) Math.ceil(range);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    if (!world.getBlockState(pos).isOf(Blocks.RESPAWN_ANCHOR)) {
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

    private BlockPos findPlacement(PlayerEntity player, World world) {
        Vec3d eyes = player.getEyePos();
        Vec3d end = eyes.add(RotationUtil.lookVector(player.getYaw(), player.getPitch()).multiply(4.5));
        BlockHit hit = world.raycast(eyes, end, 0.2);
        if (!hit.isEmpty() && hit.pos() != null) {
            BlockPos placement = hit.pos().up();
            if (world.isReplaceable(placement)) {
                return placement;
            }
        }

        BlockPos origin = player.getBlockPos();
        BlockPos best = null;
        double bestDistance = 4.5 * 4.5;
        for (int dx = -3; dx <= 3; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -3; dz <= 3; dz++) {
                    BlockPos support = origin.add(dx, dy, dz);
                    if (!world.getBlockState(support).isSolid()) {
                        continue;
                    }
                    BlockPos placement = support.up();
                    if (!world.isReplaceable(placement) || placement.equals(origin) || placement.equals(origin.up())) {
                        continue;
                    }
                    double distance = placement.center().squaredDistanceTo(eyes);
                    if (distance <= bestDistance) {
                        bestDistance = distance;
                        best = placement;
                    }
                }
            }
        }
        return best;
    }

    private void selectTotem(PlayerEntity player) {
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

    private int findHotbarItem(PlayerEntity player, String path) {
        return player.getInventory().findHotbarSlot(path);
    }

    private void rotateTo(PlayerEntity player, Vec3d point) {
        player.setRotation(
                RotationUtil.yawTo(player.getEyePos(), point),
                RotationUtil.pitchTo(player.getEyePos(), point)
        );
    }

    private boolean activationAllowed(MinecraftClient client) {
        int code = keybind.getInt();
        return code <= 0 || client.isKeyDown(code);
    }

    private long delayMillis(double ticks) {
        return Math.max(100L, (long) (ticks * 50.0));
    }
}
