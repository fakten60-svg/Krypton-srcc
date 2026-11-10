package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

import java.util.Random;

/**
 * Krypton module: Auto Clicker
 * Original native class: dev.krypton.5L
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoClicker extends Module {
    // Only clicks when mouse button is held
    private final BoolSetting onClick = new BoolSetting("On Click", false);
    // Delay between clicks in milliseconds
    private final SliderSetting delay = new SliderSetting("Delay", 0.0, 0.0, 100.0, 1.0);
    // Chance of clicking (percentage)
    private final SliderSetting chance = new SliderSetting("Chance", 100.0, 0.0, 100.0, 1.0);
    // Which mouse buttons to auto-click
    private final ModeSetting actions = new ModeSetting("Actions", "Default", "Default");

    private final Timer clickTimer = new Timer();
    private final Random random = new Random();

    public AutoClicker() {
        super("Auto Clicker", "Automatically clicks for you", Category.MISC);
        registerSettings(onClick, delay, chance, actions);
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

        long interval = Math.max(1L, (long) delay.get());
        if (!clickTimer.hasElapsed(interval)) {
            return;
        }

        boolean left = wantsAction("Left");
        boolean right = wantsAction("Right");
        if (onClick.get()) {
            left = left && client.isMouseDown(0);
            right = right && client.isMouseDown(1);
            if (!left && !right) {
                return;
            }
        }

        if (random.nextDouble() * 100.0 >= chance.get()) {
            clickTimer.reset();
            return;
        }

        boolean clicked = false;
        if (left) {
            clicked |= clickLeft(world, player);
        }
        if (right) {
            clicked |= clickRight(player);
        }
        if (clicked) {
            clickTimer.reset();
        }
    }

    @Override
    public void onDisable() {
        clickTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        clickTimer.reset();
    }

    /**
     * Resolves the action mode into the mouse buttons it represents. "Default" keeps the
     * common left-click behavior, while "Both" enables both buttons.
     */
    private boolean wantsAction(String action) {
        String mode = actions.get();
        if (mode == null || mode.equalsIgnoreCase("Default")) {
            return action.equalsIgnoreCase("Left");
        }
        if (mode.equalsIgnoreCase("Both")) {
            return true;
        }
        return mode.equalsIgnoreCase(action);
    }

    private boolean clickLeft(World world, ClientPlayerEntity player) {
        Entity target = findTarget(world, player);
        if (target == null) {
            return false;
        }
        InteractionManager.getInstance().swingHand(true);
        return InteractionManager.getInstance().attack(target);
    }

    private boolean clickRight(ClientPlayerEntity player) {
        ItemStack held = player.getHeldItem();
        if (held == null || held.isEmpty()) {
            return false;
        }
        return InteractionManager.getInstance().useItem(held, player.getSelectedSlot());
    }

    /**
     * Finds the closest living entity inside the vanilla attack cone. A bounded scan over the
     * loaded entity list keeps the clicker from attacking entities behind the player.
     */
    private Entity findTarget(World world, ClientPlayerEntity player) {
        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        Entity best = null;
        double bestDistance = 3.4 * 3.4;

        for (Entity entity : world.getEntities()) {
            if (!(entity instanceof LivingEntity) || entity == player || entity.getId() == player.getId()) {
                continue;
            }
            if (!entity.isAlive()) {
                continue;
            }
            double distance = entity.getPos().squaredDistanceTo(eye);
            if (distance > bestDistance) {
                continue;
            }
            Vec3d center = entity.getPos().add(0.0, entity.getHeight() * 0.5, 0.0);
            Vec3d toEntity = center.subtract(eye).normalize();
            if (look.dot(toEntity) < 0.985) {
                continue;
            }
            bestDistance = distance;
            best = entity;
        }
        return best;
    }
}
