package com.krypton.clean.modules.misc;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Fast Place
 * Original native class: dev.krypton.6c
 * Category: Misc
 * Confidence: inferred
 */
public final class FastPlace extends Module {
    private final BoolSetting onlyXP = new BoolSetting("Only XP", false);
    private final BoolSetting blocks = new BoolSetting("Blocks", false);
    private final BoolSetting items = new BoolSetting("Items", false);
    private final SliderSetting delay = new SliderSetting("Delay", 0.0, 0.0, 100.0, 1.0);

    private final Timer actionTimer = new Timer();

    public FastPlace() {
        super("Fast Place", "Spams use action.", Category.MISC);
        registerSettings(onlyXP, blocks, items, delay);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null) {
            return;
        }
        if (!actionTimer.hasElapsed(delayMilliseconds())) {
            return;
        }

        ItemStack held = player.getMainHandStack();
        if (held == null || held.isEmpty()) {
            return;
        }
        boolean experienceBottle = held.is("experience_bottle");
        boolean block = held.isBlockItem();
        boolean noFilters = !onlyXP.get() && !blocks.get() && !items.get();
        boolean allowed;
        if (onlyXP.get()) {
            allowed = experienceBottle;
        } else if (noFilters) {
            allowed = true;
        } else if (block) {
            allowed = blocks.get();
        } else {
            allowed = items.get();
        }
        if (!allowed) {
            return;
        }

        InteractionManager interaction = InteractionManager.getInstance();
        if (block) {
            Vec3d eye = player.getEyePos();
            Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch()).normalize();
            BlockHit hit = world.raycast(eye, eye.add(look.multiply(4.5)), 0.2);
            if (hit.isEmpty()) {
                interaction.useItem(held, player.getSelectedSlot());
            } else {
                interaction.useItemOnBlock(hit.pos(), held, player.getSelectedSlot());
            }
        } else {
            interaction.useItem(held, player.getSelectedSlot());
        }
        actionTimer.reset();
    }

    @Override
    public void onDisable() {
        actionTimer.reset();
    }

    public boolean shouldFastPlace(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        if (onlyXP.get()) {
            return stack.is("experience_bottle");
        }
        if (!blocks.get() && !items.get()) {
            return true;
        }
        return stack.isBlockItem() ? blocks.get() : items.get();
    }

    private long delayMilliseconds() {
        return Math.max(0L, (long) delay.get());
    }
}
