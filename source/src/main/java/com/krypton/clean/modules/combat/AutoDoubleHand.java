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
 * Krypton module: Auto Double Hand
 * Original native class: dev.krypton.5f
 * Category: Combat
 * Confidence: inferred
 *
 * Keeps a totem in the offhand and fills an empty main hand with a spare
 * totem when a configured trigger fires. Trigger state is derived from
 * health, offhand contents and ground state.
 */
public final class AutoDoubleHand extends Module {
    // Checks if you're blocking with a shield
    private final BoolSetting checkShield = new BoolSetting("Check Shield", false);
    // Switches to a totem if you pop
    private final BoolSetting onPop = new BoolSetting("On Pop", false);
    // Switches to totem if low on health
    private final BoolSetting onHealth = new BoolSetting("On Health", false);
    // Switches to totem when not on ground
    private final BoolSetting doubleHandOnAir = new BoolSetting("Double Hand On Air", false);
    // Health to trigger at
    private final SliderSetting health = new SliderSetting("Health", 2.0, 0.0, 100.0, 1.0);

    private final Timer equipTimer = new Timer();
    private float lastHealth = -1.0f;
    private boolean lastOffhandTotem;

    public AutoDoubleHand() {
        super("Auto Double Hand", "Automatically manages totems in offhand", Category.COMBAT);
        registerSettings(checkShield, onPop, onHealth, doubleHandOnAir, health);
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

        boolean offhandTotem = player.getOffHandStack().isTotem();
        boolean shieldBlocking = checkShield.get() && player.isShielded();
        boolean popped = (lastOffhandTotem && !offhandTotem)
                || (lastHealth >= 0.0f && player.getHealth() < lastHealth - 4.0f);
        boolean lowHealth = onHealth.get() && player.getHealth() <= health.get();
        boolean onAir = doubleHandOnAir.get() && !player.isOnGround();
        boolean missing = !offhandTotem;

        if (!shieldBlocking && (popped || lowHealth || onAir || missing) && equipTimer.hasElapsed(150L)) {
            boolean equipped = equipOffhandTotem(player);
            if (equipped || lowHealth || onAir || onPop.get()) {
                equipMainhandTotem(player);
            }
            equipTimer.reset();
        }

        lastHealth = player.getHealth();
        lastOffhandTotem = player.getOffHandStack().isTotem();
    }

    @Override
    public void onDisable() {
        lastHealth = -1.0f;
        lastOffhandTotem = false;
        equipTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private boolean equipOffhandTotem(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        if (player.getOffHandStack().isTotem()) {
            return false;
        }
        int source = inventory.findSlot("totem_of_undying");
        if (source < 0) {
            return false;
        }
        ItemStack totem = inventory.getStack(source);
        ItemStack previous = player.getOffHandStack();
        inventory.setStack(source, previous == null ? ItemStack.EMPTY : previous);
        player.setOffHandStack(totem);
        return true;
    }

    private boolean equipMainhandTotem(PlayerEntity player) {
        if (player.isShielded() || !player.getMainHandStack().isEmpty()) {
            return false;
        }
        PlayerInventory inventory = player.getInventory();
        int source = inventory.findSlot("totem_of_undying");
        if (source < 0) {
            return false;
        }
        ItemStack totem = inventory.getStack(source);
        inventory.setStack(source, ItemStack.EMPTY);
        player.setMainHandStack(totem);
        return true;
    }
}
