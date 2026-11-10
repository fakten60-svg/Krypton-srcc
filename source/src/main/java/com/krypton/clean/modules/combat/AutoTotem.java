package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Totem
 * Original native class: dev.krypton.5T
 * Category: Combat
 * Confidence: inferred
 *
 * Replaces the offhand with a totem from the inventory using the configured
 * delay. The swap is a direct inventory move; no packet spam is generated.
 */
public final class AutoTotem extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    private final SliderSetting delay = new SliderSetting("Delay", 1.0, 0.0, 100.0, 1.0);

    private final Timer swapTimer = new Timer();

    public AutoTotem() {
        super("Auto Totem", "Automatically holds totem in your off hand", Category.COMBAT);
        registerSettings(mode, delay);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        if (player.getOffHandStack().isTotem()) {
            return;
        }
        if (mode.is("Health") && player.getHealth() > 10.0f) {
            return;
        }

        long cooldown = (long) (Math.max(0.0, delay.get()) * 50.0);
        if (!swapTimer.hasElapsed(cooldown)) {
            return;
        }

        PlayerInventory inventory = player.getInventory();
        int source = inventory.findSlot("totem_of_undying");
        if (source >= 0) {
            ItemStack totem = inventory.getStack(source);
            ItemStack previous = player.getOffHandStack();
            inventory.setStack(source, previous == null ? ItemStack.EMPTY : previous);
            player.setOffHandStack(totem);
        }
        swapTimer.reset();
    }

    @Override
    public void onDisable() {
        swapTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        swapTimer.reset();
    }
}
