package com.krypton.clean.modules.misc;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;

/**
 * Krypton module: Sprint
 * Original native class: dev.krypton.6F
 * Category: Misc
 * Confidence: inferred
 */
public final class Sprint extends Module {

    public Sprint() {
        super("Sprint", "Module that automatically sprints for you", Category.MISC);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null) {
            return;
        }
        if (player.isSneaking() || player.isUsingItem() || player.getFoodLevel() <= 6) {
            player.setSprinting(false);
            return;
        }
        player.setSprinting(true);
    }

    @Override
    public void onDisable() {
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player != null) {
            player.setSprinting(false);
        }
    }

    @Override
    public void onWorldLeave() {
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player != null) {
            player.setSprinting(false);
        }
    }

    public boolean isSprinting() {
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        return player != null && player.isSprinting();
    }
}
