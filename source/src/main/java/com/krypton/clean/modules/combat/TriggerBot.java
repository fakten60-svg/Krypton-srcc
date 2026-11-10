package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TeamManager;
import com.krypton.clean.game.World;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.util.Random;

/**
 * Krypton module: Trigger Bot
 * Original native class: dev.krypton.5D
 * Category: Combat
 *
 * Picks the entity closest to the crosshair inside attack reach and attacks it
 * when the vanilla cooldown and the configured random delay allow. The hit
 * delay slider is interpreted as seconds (its range is 0-10).
 *
 * Confidence: inferred
 */
public final class TriggerBot extends Module {
    private static final double ATTACK_RANGE = 3.6;
    private static final double MIN_AIM_DOT = 0.5;

    // Only gets triggered if holding down left click
    private final BoolSetting onLeftClick = new BoolSetting("On Left Click", false);
    private final RangeSetting hitDelay = new RangeSetting("Hit Delay", 0.0, 1.0, 0.0, 10.0, 0.1);
    // Checks if the player is blocking your hits with a shield (Recommended with Shield Disabler)
    private final BoolSetting checkShield = new BoolSetting("Check Shield", false);
    // Only does critical hits with a sword
    private final BoolSetting onlyCrit = new BoolSetting("Only Crit", false);
    // Wont hit if you're ascending from a jump, only if on ground or falling
    private final BoolSetting whileAscending = new BoolSetting("While Ascending", false);
    // Will attack all entities
    private final BoolSetting allEntities = new BoolSetting("All Entities", false);
    // Doesn't target players in your friends list
    private final BoolSetting ignoreFriends = new BoolSetting("Ignore Friends", false);
    // Hits the player that was recently attacked, good for FFA
    private final BoolSetting samePlayer = new BoolSetting("Same Player", false);
    // Only trigger when holding a specific item
    private final BoolSetting onlyItem = new BoolSetting("Only Item", false);
    private final ItemSetting item = new ItemSetting("Item", "minecraft:air");

    private final Timer attackTimer = new Timer();
    private final Random random = new Random();
    private long nextDelay;
    private int lastTargetId = -1;

    public TriggerBot() {
        super("Trigger Bot", "Automatically hits players for you", Category.COMBAT);
        registerSettings(onLeftClick, hitDelay, checkShield, onlyCrit, whileAscending, allEntities, ignoreFriends, samePlayer, onlyItem, item);
    }

    @Override
    public void onEnable() {
        lastTargetId = -1;
        nextDelay = 0L;
        attackTimer.reset();
    }

    @Override
    public void onDisable() {
        lastTargetId = -1;
    }

    @Override
    public void onWorldLeave() {
        lastTargetId = -1;
    }

    @Override
    public void onEntityRemove(Entity entity) {
        if (entity != null && entity.getId() == lastTargetId) {
            lastTargetId = -1;
        }
    }

    @Override
    public void onEntityDeath(LivingEntity entity) {
        if (entity != null && entity.getId() == lastTargetId) {
            lastTargetId = -1;
        }
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.getPlayer();
        World world = mc.getWorld();
        if (player == null || world == null) {
            lastTargetId = -1;
            return;
        }
        if (mc.getCurrentScreen() != null) {
            return;
        }
        if (onLeftClick.get() && !mc.isMouseDown(0)) {
            return;
        }
        if (onlyItem.get() && !matchesConfiguredItem(player.getMainHandStack())) {
            return;
        }
        if (whileAscending.get() && player.getVelocity().y > 0.05) {
            return;
        }
        if (onlyCrit.get() && !isCriticalHit(player)) {
            return;
        }
        if (mc.getAttackCooldown() < 0.9 || !attackTimer.hasElapsed(nextDelay)) {
            return;
        }

        Entity target = findTarget(player, world);
        if (target == null) {
            return;
        }
        if (checkShield.get() && target instanceof PlayerEntity other && other.isShielded()) {
            return;
        }
        if (InteractionManager.getInstance().attack(target)) {
            lastTargetId = target.getId();
            nextDelay = randomHitDelay();
            attackTimer.reset();
        }
    }

    private Entity findTarget(ClientPlayerEntity player, World world) {
        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        Entity best = null;
        double bestDot = MIN_AIM_DOT;
        Entity preferred = samePlayer.get() && lastTargetId >= 0 ? world.getEntityById(lastTargetId) : null;

        for (Entity entity : world.getEntitiesInRange(eye, ATTACK_RANGE)) {
            if (!isValidTarget(player, entity)) {
                continue;
            }
            Vec3d toTarget = entity.getEyePos().subtract(eye);
            if (toTarget.length() < 1.0e-4 || toTarget.length() > ATTACK_RANGE) {
                continue;
            }
            double dot = look.dot(toTarget.normalize());
            if (dot < MIN_AIM_DOT) {
                continue;
            }
            if (entity == preferred) {
                return preferred;
            }
            if (dot > bestDot) {
                bestDot = dot;
                best = entity;
            }
        }
        return best;
    }

    private boolean isValidTarget(ClientPlayerEntity player, Entity entity) {
        if (entity == player || !entity.isAlive()) {
            return false;
        }
        if (!allEntities.get() && !(entity instanceof PlayerEntity)) {
            return false;
        }
        if (entity instanceof LivingEntity living && living.getHealth() <= 0.0f) {
            return false;
        }
        if (entity instanceof PlayerEntity other) {
            if (ignoreFriends.get() && FriendManager.isFriend(other)) {
                return false;
            }
            if (TeamManager.isTeammate(other)) {
                return false;
            }
        }
        return true;
    }

    private boolean isCriticalHit(ClientPlayerEntity player) {
        return player.getMainHandStack().isSword()
                && player.getFallDistance() > 0.0
                && !player.isOnGround()
                && !player.isInWater()
                && player.getVelocity().y < 0.0;
    }

    private long randomHitDelay() {
        double low = Math.max(0.0, hitDelay.getLow());
        double high = Math.max(low, hitDelay.getHigh());
        double seconds = low + (high > low ? random.nextDouble() * (high - low) : 0.0);
        return Math.max(0L, Math.round(seconds * 1000.0));
    }

    private boolean matchesConfiguredItem(ItemStack held) {
        String configured = item.get();
        if (configured == null || configured.isBlank() || configured.equals("minecraft:air")) {
            return true;
        }
        String path = configured;
        int colon = path.indexOf(':');
        if (colon >= 0) {
            path = path.substring(colon + 1);
        }
        return held.is(path);
    }
}
