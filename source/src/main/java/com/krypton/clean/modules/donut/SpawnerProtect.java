package com.krypton.clean.modules.donut;

import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Krypton module: Spawner Protect
 * Original native class: dev.krypton.5G
 * Category: Donut
 * Confidence: inferred
 */
public final class SpawnerProtect extends Module {
    private final SliderSetting keybind = new SliderSetting("Keybind", 8.0, 0.0, 100.0, 1.0);
    private final SliderSetting emergencyDistance = new SliderSetting("Emergency Distance", 4.0, 0.0, 100.0, 1.0);
    // Ticks to wait before confirming spawner is broken (for high ping)
    private final SliderSetting confirmationDelay = new SliderSetting("Confirmation Delay", 30.0, 0.0, 100.0, 1.0);
    // Ticks to wait after teleport for world to load
    private final SliderSetting worldLoadDelay = new SliderSetting("World Load Delay", 60.0, 0.0, 100.0, 1.0);
    private final BoolSetting ignoreFriends = new BoolSetting("Ignore Friends", false);
    private final BoolSetting clearInventory = new BoolSetting("Clear Inventory", false);
    private final BoolSetting storeInEchest = new BoolSetting("Store In Echest", false);
    // Detects blocks being broken in loaded chunks and logs out after threshold
    private final BoolSetting blockBreakDetection = new BoolSetting("Block Break Detection", false);
    // Number of block breaks before logging out
    private final SliderSetting breakThreshold = new SliderSetting("Break Threshold", 5.0, 0.0, 100.0, 1.0);
    private final TextSetting webhook = new TextSetting("Webhook", "");

    private final Timer scanTimer = new Timer();
    private final Timer breakTimer = new Timer();
    private final Timer confirmTimer = new Timer();
    private final Timer panicTimer = new Timer();
    private final Timer echestTimer = new Timer();
    private final Set<BlockPos> knownSpawners = new HashSet<>();
    private BlockPos target;
    private int ticksEnabled;
    private int brokenCount;
    private int panicTicks;

    public SpawnerProtect() {
        super("Spawner Protect", "Automatically mines spawners when someone is close", Category.DONUT);
        registerSettings(keybind, emergencyDistance, confirmationDelay, worldLoadDelay, ignoreFriends, clearInventory, storeInEchest, blockBreakDetection, breakThreshold, webhook);
    }

    @Override
    public void onEnable() {
        ticksEnabled = 0;
        brokenCount = 0;
        panicTicks = 0;
        target = null;
        knownSpawners.clear();
        scanTimer.reset();
        breakTimer.reset();
        confirmTimer.reset();
        panicTimer.reset();
        echestTimer.reset();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        PlayerEntity self = client.getPlayer();
        if (world == null || self == null) {
            return;
        }
        ticksEnabled++;
        if (panicTicks > 0) {
            panicTicks--;
        }
        if (ticksEnabled < worldLoadDelay.getInt()) {
            return;
        }
        if (scanTimer.hasElapsed(500L)) {
            scanTimer.reset();
            refreshSpawners(world, self);
        }

        boolean threat = panicTicks > 0 || threatNear(world, self);
        if (!threat) {
            target = null;
            return;
        }

        if (target == null || !isSpawner(world, target)) {
            target = nearestSpawner(world, self);
            confirmTimer.reset();
        }
        if (target == null) {
            return;
        }

        if (breakTimer.hasElapsed(180L)) {
            breakTimer.reset();
            lookAt(client, target);
            InteractionManager.getInstance().breakBlock(target);
        }

        long confirmMillis = Math.max(1, confirmationDelay.getInt()) * 50L;
        if (confirmTimer.hasElapsed(confirmMillis)) {
            confirmTimer.reset();
            if (isSpawner(world, target)) {
                breakTimer.reset();
            } else {
                knownSpawners.remove(target);
                target = null;
            }
        }

        if (clearInventory.get() && panicTimer.hasElapsed(10_000L)) {
            panicTimer.reset();
            client.sendCommand("clear");
        }
        if (storeInEchest.get() && echestTimer.hasElapsed(3000L)) {
            echestTimer.reset();
            BlockPos echest = findBlock(world, self, "ender_chest", 8);
            if (echest != null) {
                InteractionManager.getInstance().useItemOnBlock(echest, self.getMainHandStack(), self.getSelectedSlot());
            }
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (key == keybind.getInt()) {
            panicTicks = 200;
            panicTimer.reset();
        }
    }

    @Override
    public void onBlockUpdate(BlockUpdateEvent event) {
        if (!isEnabled() || !blockBreakDetection.get() || event == null || event.getPos() == null) {
            return;
        }
        BlockPos pos = event.getPos();
        BlockState state = event.getState();
        if (state != null && state.getBlock().getPath().equals("spawner")) {
            knownSpawners.add(pos);
            return;
        }
        if ((state == null || state.isAir()) && knownSpawners.remove(pos)) {
            if (pos.equals(target)) {
                target = null;
                return;
            }
            onSpawnerLost(pos, "a watched spawner disappeared");
        }
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || event == null || event.getMessage() == null) {
            return;
        }
        String lower = event.getMessage().toLowerCase(Locale.ROOT);
        if (lower.contains("spawner") && (lower.contains("destroy") || lower.contains("broke") || lower.contains("broken"))) {
            onSpawnerLost(null, event.getMessage());
        }
    }

    @Override
    public void onWorldLeave() {
        target = null;
        knownSpawners.clear();
        panicTicks = 0;
    }

    @Override
    public void onDisable() {
        target = null;
        knownSpawners.clear();
        panicTicks = 0;
        brokenCount = 0;
    }

    private void refreshSpawners(World world, PlayerEntity self) {
        knownSpawners.clear();
        BlockPos origin = self.getBlockPos();
        for (int dx = -8; dx <= 8; dx++) {
            for (int dy = -6; dy <= 6; dy++) {
                for (int dz = -8; dz <= 8; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    if (isSpawner(world, pos)) {
                        knownSpawners.add(pos);
                    }
                }
            }
        }
        if (target != null && !knownSpawners.contains(target)) {
            target = null;
        }
    }

    private boolean threatNear(World world, PlayerEntity self) {
        double distance = Math.max(1.0, emergencyDistance.get());
        List<PlayerEntity> players = world.getPlayersInRange(self.getPos(), distance);
        for (PlayerEntity player : players) {
            if (player == null || player == self || !player.isAlive()) {
                continue;
            }
            if (ignoreFriends.get() && (FriendManager.isFriend(player) || TeamManager.isTeammate(player))) {
                continue;
            }
            return true;
        }
        return false;
    }

    private BlockPos nearestSpawner(World world, PlayerEntity self) {
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;
        for (BlockPos pos : knownSpawners) {
            if (!isSpawner(world, pos)) {
                continue;
            }
            double distance = pos.squaredDistanceTo(self.getBlockPos());
            if (distance < bestDistance) {
                bestDistance = distance;
                best = pos;
            }
        }
        return best;
    }

    private void onSpawnerLost(BlockPos pos, String reason) {
        brokenCount++;
        int threshold = Math.max(1, breakThreshold.getInt());
        if (pos != null) {
            knownSpawners.remove(pos);
        }
        MinecraftClient.getInstance().sendChat("\u00a7c[Krypton] \u00a7fSpawner alert: \u00a77" + reason
                + " \u00a78(" + brokenCount + "/" + threshold + ")");
        if (brokenCount >= threshold) {
            brokenCount = 0;
            MinecraftClient.getInstance().sendChat("\u00a7c[Krypton] \u00a7fBreak threshold reached, logging out.");
            MinecraftClient.getInstance().sendCommand("logout");
        }
    }

    private static boolean isSpawner(World world, BlockPos pos) {
        return world.getBlockState(pos).getBlock().getPath().equals("spawner");
    }

    private static BlockPos findBlock(World world, PlayerEntity self, String path, int radius) {
        BlockPos origin = self.getBlockPos();
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -4; dy <= 4; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    if (!world.getBlockState(pos).getBlock().getPath().equals(path)) {
                        continue;
                    }
                    double distance = pos.squaredDistanceTo(origin);
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        best = pos;
                    }
                }
            }
        }
        return best;
    }

    private static void lookAt(MinecraftClient client, BlockPos pos) {
        if (client.getPlayer() == null) {
            return;
        }
        client.setRotation(
                (float) Math.toDegrees(Math.atan2(pos.z() + 0.5 - client.getPlayer().getZ(), pos.x() + 0.5 - client.getPlayer().getX())) - 90.0f,
                (float) -Math.toDegrees(Math.atan2(pos.y() + 0.5 - (client.getPlayer().getY() + 1.62),
                        Math.hypot(pos.x() + 0.5 - client.getPlayer().getX(), pos.z() + 0.5 - client.getPlayer().getZ()))));
    }
}
