package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;

/**
 * Krypton module: Auto Respawn
 * Original native class: dev.krypton.6H
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoRespawn extends Module {
    // Ticks to wait on the death screen before respawning (20 = 1 second)
    private final SliderSetting delay = new SliderSetting("Delay", 0.0, 0.0, 100.0, 1.0);

    private int deadTicks;

    public AutoRespawn() {
        super("Auto Respawn", "Automatically respawns you when you die", Category.MISC);
        registerSettings(delay);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            deadTicks = 0;
            return;
        }

        boolean dead = !player.isAlive() || player.getHealth() <= 0.0f;
        if (!dead) {
            deadTicks = 0;
            return;
        }

        deadTicks++;
        if (deadTicks < Math.max(0, delay.getInt())) {
            return;
        }

        deadTicks = 0;
        respawn(client);
    }

    @Override
    public void onEnable() {
        deadTicks = 0;
    }

    @Override
    public void onDisable() {
        deadTicks = 0;
    }

    @Override
    public void onWorldLeave() {
        deadTicks = 0;
    }

    /**
     * Vanilla respawning is a client status packet, which the clean API does not expose.
     * Closing the death screen and issuing the conventional respawn command is the supported
     * equivalent; the server remains authoritative over the actual respawn.
     */
    private void respawn(MinecraftClient client) {
        client.closeScreen();
        client.sendCommand("respawn");
    }
}
