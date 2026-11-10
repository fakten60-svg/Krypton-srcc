package com.krypton.clean.modules.combat;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.TargetManager;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Crystal
 * Original native class: dev.krypton.5a
 * Category: Combat
 * Confidence: inferred
 *
 * Selects a crystal, places it on obsidian/bedrock near the target and breaks
 * crystals that are close enough to damage that target. All actions are gated
 * by cooldowns so nothing is sent every tick.
 */
public final class AutoCrystal extends Module {
    // Key that does the crystalling
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    // Won't crystal if a dead player is nearby
    private final BoolSetting stopOnKill = new BoolSetting("Stop on Kill", false);
    // Will hit every entity and block if you miss a hitcrystal
    private final BoolSetting fakePunch = new BoolSetting("Fake Punch", false);
    // Breaks crystals only when they deal damage.
    private final BoolSetting damageTick = new BoolSetting("Damage Tick", false);
    private final SliderSetting placeDelay = new SliderSetting("Place Delay", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting keybind = new SliderSetting("Keybind", 0.0, 0.0, 100.0, 1.0);

    private final Timer placeTimer = new Timer();
    private final Timer attackTimer = new Timer();
    private final Timer targetTimer = new Timer();
    private final Timer fakePunchTimer = new Timer();
    private boolean activationHeld;
    private PlayerEntity target;

    public AutoCrystal() {
        super("Auto Crystal", "Automatically crystals fast for you", Category.COMBAT);
        registerSettings(activateKey, stopOnKill, fakePunch, damageTick, placeDelay, keybind);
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
        if (stopOnKill.get() && hasDeadPlayerNearby(player, world, 8.0)) {
            return;
        }

        if (target == null || targetTimer.hasElapsed(200L) || !isValidTarget(target, player)) {
            target = findTarget(player, world);
            targetTimer.reset();
        }
        if (target == null) {
            TargetManager.setCurrent(null);
            return;
        }
        TargetManager.setCurrent(target);

        Entity crystal = findCrystal(world, target.getPos(), 6.5);
        if (crystal != null && (!damageTick.get() || crystal.getPos().distanceTo(target.getPos()) <= 3.5)) {
            if (attackTimer.hasElapsed(100L) && client.getAttackCooldown() >= 0.85) {
                rotateTo(player, crystal.getPos().add(0.0, 0.5, 0.0));
                InteractionManager.getInstance().attack(crystal);
                InteractionManager.getInstance().swingHand(true);
                attackTimer.reset();
            }
            return;
        }

        if (!placeTimer.hasElapsed(Math.max(100L, delayMillis(placeDelay.get())))) {
            return;
        }
        BlockPos support = findSupport(player, target, world);
        if (support == null) {
            if (fakePunch.get() && fakePunchTimer.hasElapsed(250L)) {
                InteractionManager.getInstance().swingHand(true);
                fakePunchTimer.reset();
            }
            return;
        }
        int slot = ensureHotbarItem(player, "end_crystal");
        if (slot < 0) {
            return;
        }
        ItemStack crystalStack = player.getInventory().getStack(slot);
        if (crystalStack.isEmpty()) {
            return;
        }
        player.setSelectedSlot(slot);
        rotateTo(player, support.up().center());
        InteractionManager.getInstance().useItemOnBlock(support, crystalStack, slot);
        placeTimer.reset();
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (bindingMatches(key)) {
            activationHeld = pressed;
        }
    }

    @Override
    public void onWorldLeave() {
        target = null;
        activationHeld = false;
        resetTimers();
    }

    @Override
    public void onDisable() {
        target = null;
        activationHeld = false;
        resetTimers();
    }

    private void resetTimers() {
        targetTimer.reset();
        placeTimer.reset();
        attackTimer.reset();
        fakePunchTimer.reset();
    }

    private boolean activationAllowed(MinecraftClient client) {
        String binding = activateKey.get();
        boolean unbound = binding == null || binding.trim().isEmpty() || binding.equalsIgnoreCase("Unbound");
        if (!unbound && !activationHeld) {
            return false;
        }
        int code = keybind.getInt();
        return code <= 0 || client.isKeyDown(code);
    }

    private PlayerEntity findTarget(ClientPlayerEntity player, World world) {
        PlayerEntity best = null;
        double bestDistance = 6.0 * 6.0;
        for (PlayerEntity candidate : world.getPlayers()) {
            if (!isValidTarget(candidate, player)) {
                continue;
            }
            double distance = candidate.getPos().squaredDistanceTo(player.getPos());
            if (distance <= bestDistance) {
                bestDistance = distance;
                best = candidate;
            }
        }
        return best;
    }

    private boolean isValidTarget(PlayerEntity candidate, ClientPlayerEntity self) {
        return candidate != null
                && candidate != self
                && candidate.isAlive()
                && !candidate.isInvisible()
                && !FriendManager.isFriend(candidate)
                && !TeamManager.isTeammate(candidate);
    }

    private boolean hasDeadPlayerNearby(PlayerEntity self, World world, double range) {
        for (PlayerEntity candidate : world.getPlayersInRange(self.getPos(), range)) {
            if (candidate != self && (!candidate.isAlive() || candidate.getHealth() <= 0.0f)) {
                return true;
            }
        }
        return false;
    }

    private Entity findCrystal(World world, Vec3d center, double range) {
        Entity best = null;
        double bestDistance = range * range;
        for (Entity entity : world.getEntitiesInRange(center, range)) {
            if (!isCrystalEntity(entity) || !entity.isAlive()) {
                continue;
            }
            double distance = entity.getPos().squaredDistanceTo(center);
            if (distance <= bestDistance) {
                bestDistance = distance;
                best = entity;
            }
        }
        return best;
    }

    private BlockPos findSupport(PlayerEntity player, PlayerEntity target, World world) {
        BlockPos center = target.getBlockPos();
        BlockPos best = null;
        double bestScore = Double.MAX_VALUE;
        double reachSquared = 4.5 * 4.5;
        for (int dx = -4; dx <= 4; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -4; dz <= 4; dz++) {
                    BlockPos support = center.add(dx, dy, dz);
                    if (!isCrystalBase(world.getBlockState(support))) {
                        continue;
                    }
                    BlockPos placement = support.up();
                    if (!world.isReplaceable(placement)
                            || placement.equals(player.getBlockPos())
                            || placement.equals(player.getBlockPos().up())) {
                        continue;
                    }
                    if (support.center().squaredDistanceTo(player.getEyePos()) > reachSquared) {
                        continue;
                    }
                    double score = support.center().squaredDistanceTo(target.getEyePos());
                    if (score < bestScore) {
                        bestScore = score;
                        best = support;
                    }
                }
            }
        }
        return best;
    }

    private boolean isCrystalBase(com.krypton.clean.game.BlockState state) {
        return state.isOf(Blocks.OBSIDIAN)
                || state.isOf(Blocks.CRYING_OBSIDIAN)
                || state.isOf(Blocks.BEDROCK);
    }

    private boolean isCrystalEntity(Entity entity) {
        String name = entity.getDisplayName().toLowerCase();
        return name.contains("end_crystal") || name.contains("end crystal") || name.equals("crystal");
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
