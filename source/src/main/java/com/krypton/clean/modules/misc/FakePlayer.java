package com.krypton.clean.modules.misc;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TargetManager;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: FakePlayer
 * Original native class: dev.krypton.6S
 * Category: Misc
 * Confidence: inferred
 */
public final class FakePlayer extends Module {
    // Health of the fake player
    private final SliderSetting health = new SliderSetting("Health", 20.0, 0.0, 100.0, 1.0);
    // Copies your armor and held items onto the fake player
    private final BoolSetting copyInventory = new BoolSetting("Copy Inventory", false);
    // Respawns the fake player if it gets removed
    private final BoolSetting respawn = new BoolSetting("Respawn", false);

    private final Timer respawnTimer = new Timer();
    private PlayerEntity fakePlayer;
    private boolean spawnedOnce;
    private int nextFakeId = -10_000;

    public FakePlayer() {
        super("FakePlayer", "Spawns a client-side fake player you can hit and interact with", Category.MISC);
        registerSettings(health, copyInventory, respawn);
    }

    @Override
    public void onEnable() {
        spawnedOnce = false;
        fakePlayer = null;
        trySpawn();
    }

    @Override
    public void onDisable() {
        removeFake();
        spawnedOnce = false;
    }

    @Override
    public void onWorldLeave() {
        removeFake();
        spawnedOnce = false;
        respawnTimer.reset();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        PlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            return;
        }

        if (fakePlayer != null && (fakePlayer.isRemoved()
                || !world.getEntities().contains(fakePlayer))) {
            removeFake();
            respawnTimer.reset();
        }

        if (fakePlayer == null) {
            if (!spawnedOnce) {
                trySpawn();
            } else if (respawn.get() && respawnTimer.hasElapsed(1000L)) {
                trySpawn();
            }
        }
    }

    @Override
    public void onEntityRemove(Entity entity) {
        if (entity == fakePlayer) {
            dropFakeReference();
        }
    }

    @Override
    public void onEntityDeath(LivingEntity entity) {
        if (entity == fakePlayer) {
            removeFake();
            respawnTimer.reset();
        }
    }

    public PlayerEntity getFakePlayer() {
        return fakePlayer;
    }

    public boolean isSpawned() {
        return fakePlayer != null && !fakePlayer.isRemoved();
    }

    private void trySpawn() {
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        PlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            return;
        }

        Vec3d spawnPos = spawnPosition(world, player);
        int id = nextFakeId--;
        while (world.getEntityById(id) != null) {
            id = nextFakeId--;
        }

        PlayerEntity fake = new PlayerEntity(id, "FakePlayer");
        float healthValue = (float) Math.max(1.0, health.get());
        fake.setMaxHealth(Math.max(20.0f, healthValue));
        fake.setHealth(healthValue);
        fake.setPos(spawnPos);
        fake.setBox(new Box(
                spawnPos.x - 0.3, spawnPos.y, spawnPos.z - 0.3,
                spawnPos.x + 0.3, spawnPos.y + 1.8, spawnPos.z + 0.3));
        fake.setYaw(player.getYaw() + 180.0f);
        fake.setPitch(0.0f);
        fake.setOnGround(true);
        fake.setSneaking(false);
        fake.setInvisible(false);
        fake.setAlive(true);

        if (copyInventory.get()) {
            copyInventory(player, fake);
        }

        world.getEntities().add(fake);
        world.getPlayers().add(fake);
        fakePlayer = fake;
        spawnedOnce = true;
        respawnTimer.reset();
    }

    private Vec3d spawnPosition(World world, PlayerEntity player) {
        Vec3d look = RotationUtil.lookVector(player.getYaw(), 0.0f).normalize().multiply(2.5);
        Vec3d preferred = player.getPos().add(look);
        BlockPos feet = new BlockPos(
                (int) Math.floor(preferred.x),
                (int) Math.floor(preferred.y),
                (int) Math.floor(preferred.z));
        if (world.isSolid(feet) || world.isSolid(feet.up())) {
            return player.getPos();
        }
        return preferred;
    }

    private void copyInventory(PlayerEntity from, PlayerEntity to) {
        ItemStack[] sourceArmor = from.getArmorItems();
        ItemStack[] targetArmor = to.getArmorItems();
        for (int i = 0; i < sourceArmor.length && i < targetArmor.length; i++) {
            targetArmor[i] = sourceArmor[i] == null ? ItemStack.EMPTY : sourceArmor[i];
        }
        to.setMainHandStack(from.getMainHandStack() == null ? ItemStack.EMPTY : from.getMainHandStack());
        to.setOffHandStack(from.getOffHandStack() == null ? ItemStack.EMPTY : from.getOffHandStack());
        for (int i = 0; i < from.getInventory().getMain().size(); i++) {
            to.getInventory().setStack(i, from.getInventory().getStack(i));
        }
        to.setSelectedSlot(from.getSelectedSlot());
    }

    private void dropFakeReference() {
        if (fakePlayer != null && TargetManager.current() == fakePlayer) {
            TargetManager.setCurrent(null);
        }
        fakePlayer = null;
        respawnTimer.reset();
    }

    private void removeFake() {
        PlayerEntity fake = fakePlayer;
        if (fake == null) {
            return;
        }
        World world = MinecraftClient.getInstance().getWorld();
        if (world != null) {
            world.getEntities().remove(fake);
            world.getPlayers().remove(fake);
        }
        if (TargetManager.current() == fake) {
            TargetManager.setCurrent(null);
        }
        fake.setAlive(false);
        fakePlayer = null;
    }
}
