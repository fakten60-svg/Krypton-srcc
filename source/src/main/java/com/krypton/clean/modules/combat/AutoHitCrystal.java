package com.krypton.clean.modules.combat;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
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
 * Krypton module: Auto Hit Crystal
 * Original native class: dev.krypton.5i
 * Category: Combat
 * Confidence: inferred
 *
 * Places obsidian, puts a crystal on it and immediately hits the crystal.
 * The sequence is a small state machine driven by place/switch timers.
 */
public final class AutoHitCrystal extends Module {
    // Key that does hit crystalling
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    // Checks if you can place the obsidian on that block
    private final BoolSetting checkPlace = new BoolSetting("Check Place", false);
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting placeDelay = new SliderSetting("Place Delay", 0.0, 0.0, 100.0, 1.0);
    private final BoolSetting workWithTotem = new BoolSetting("Work With Totem", false);
    private final BoolSetting workWithCrystal = new BoolSetting("Work With Crystal", false);
    private final BoolSetting swordSwap = new BoolSetting("Sword Swap", false);

    private final Timer placeTimer = new Timer();
    private final Timer attackTimer = new Timer();
    private final Timer targetTimer = new Timer();
    private boolean activationHeld;
    private boolean crystalSelected;
    private boolean obsidianPlaced;
    private PlayerEntity target;
    private BlockPos support;

    public AutoHitCrystal() {
        super("Auto Hit Crystal", "Automatically hit-crystals for you", Category.COMBAT);
        registerSettings(activateKey, checkPlace, switchDelay, placeDelay, workWithTotem, workWithCrystal, swordSwap);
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

        ItemStack held = player.getMainHandStack();
        if (!workWithTotem.get() && held.isTotem()) {
            return;
        }
        if (!workWithCrystal.get() && held.isCrystal() && !crystalSelected) {
            return;
        }

        if (target == null || targetTimer.hasElapsed(200L) || !isValidTarget(target, player)) {
            target = findTarget(player, world);
            targetTimer.reset();
            support = null;
            obsidianPlaced = false;
        }
        if (target == null) {
            return;
        }
        TargetManager.setCurrent(target);

        Entity crystal = findCrystal(world, target.getPos(), 6.5);
        if (crystal != null) {
            if (attackTimer.hasElapsed(Math.max(100L, delayMillis(switchDelay.get())))
                    && client.getAttackCooldown() >= 0.85) {
                if (swordSwap.get()) {
                    int sword = findSwordSlot(player);
                    if (sword >= 0) {
                        player.setSelectedSlot(sword);
                    }
                }
                rotateTo(player, crystal.getPos().add(0.0, 0.5, 0.0));
                InteractionManager.getInstance().attack(crystal);
                InteractionManager.getInstance().swingHand(true);
                attackTimer.reset();
                crystalSelected = false;
            }
            return;
        }

        if (support == null || !isValidSupport(world, support)) {
            support = findSupport(player, target, world);
            obsidianPlaced = support != null && world.getBlockState(support.up()).isOf(Blocks.OBSIDIAN);
        }
        if (support == null) {
            crystalSelected = false;
            obsidianPlaced = false;
            return;
        }

        BlockPos placement = support.up();
        if (!obsidianPlaced) {
            if (checkPlace.get() && (!world.getBlockState(support).isSolid() || !world.isReplaceable(placement))) {
                return;
            }
            if (!placeTimer.hasElapsed(Math.max(100L, delayMillis(placeDelay.get())))) {
                return;
            }
            int slot = ensureHotbarItem(player, "obsidian");
            if (slot < 0) {
                return;
            }
            player.setSelectedSlot(slot);
            rotateTo(player, placement.center());
            obsidianPlaced = InteractionManager.getInstance().placeBlock(placement, slot);
            placeTimer.reset();
            crystalSelected = false;
            return;
        }

        if (!placeTimer.hasElapsed(Math.max(100L, delayMillis(placeDelay.get())))) {
            return;
        }
        int slot = ensureHotbarItem(player, "end_crystal");
        if (slot < 0) {
            return;
        }
        ItemStack crystalStack = player.getInventory().getStack(slot);
        player.setSelectedSlot(slot);
        rotateTo(player, placement.center());
        InteractionManager.getInstance().useItemOnBlock(placement, crystalStack, slot);
        placeTimer.reset();
        crystalSelected = true;
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (bindingMatches(key)) {
            activationHeld = pressed;
        }
    }

    @Override
    public void onDisable() {
        resetState();
    }

    @Override
    public void onWorldLeave() {
        resetState();
    }

    private void resetState() {
        activationHeld = false;
        crystalSelected = false;
        obsidianPlaced = false;
        target = null;
        support = null;
        placeTimer.reset();
        attackTimer.reset();
        targetTimer.reset();
    }

    private boolean activationAllowed(MinecraftClient client) {
        String binding = activateKey.get();
        boolean unbound = binding == null || binding.trim().isEmpty() || binding.equalsIgnoreCase("Unbound");
        return unbound || activationHeld;
    }

    private PlayerEntity findTarget(ClientPlayerEntity player, World world) {
        PlayerEntity best = null;
        double bestDistance = 5.5 * 5.5;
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
                && !TeamManager.isTeammate(candidate);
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
        for (int dx = -5; dx <= 5; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -5; dz <= 5; dz++) {
                    BlockPos candidate = center.add(dx, dy, dz);
                    if (!isValidSupport(world, candidate)) {
                        continue;
                    }
                    if (candidate.center().squaredDistanceTo(player.getEyePos()) > reachSquared) {
                        continue;
                    }
                    if (candidate.up().equals(player.getBlockPos()) || candidate.up().equals(player.getBlockPos().up())) {
                        continue;
                    }
                    double score = candidate.center().squaredDistanceTo(target.getEyePos());
                    if (score < bestScore) {
                        bestScore = score;
                        best = candidate;
                    }
                }
            }
        }
        return best;
    }

    private boolean isValidSupport(World world, BlockPos support) {
        BlockState above = world.getBlockState(support.up());
        return world.getBlockState(support).isSolid()
                && (above.isReplaceable() || above.isOf(Blocks.OBSIDIAN));
    }

    private boolean isCrystalEntity(Entity entity) {
        String name = entity.getDisplayName().toLowerCase();
        return name.contains("end_crystal") || name.contains("end crystal") || name.equals("crystal");
    }

    private int findSwordSlot(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int end = Math.min(9, inventory.getMain().size());
        for (int i = 0; i < end; i++) {
            if (inventory.getStack(i).isSword()) {
                return i;
            }
        }
        return -1;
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
