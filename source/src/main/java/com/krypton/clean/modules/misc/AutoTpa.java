package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Random;

/**
 * Krypton module: Auto Tpa
 * Original native class: dev.krypton.61
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoTpa extends Module {
    private final RangeSetting delay = new RangeSetting("Delay", 0.0, 1.0, 0.0, 10.0, 0.1);
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    private final TextSetting player = new TextSetting("Player", "");

    private final Timer sendTimer = new Timer();
    private final Random random = new Random();

    private int sent;

    public AutoTpa() {
        super("Auto Tpa", "Module that helps you teleport streamers to you", Category.MISC);
        registerSettings(delay, mode, player);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity self = client.getPlayer();
        if (self == null || client.getWorld() == null || !self.isAlive() || client.getCurrentScreen() != null) {
            return;
        }

        String target = player.get() == null ? "" : player.get().trim();
        if (target.isEmpty()) {
            return;
        }
        String name = target.split("\\s+")[0];
        if (name.isEmpty()) {
            return;
        }

        if (!sendTimer.hasElapsed(nextDelayMillis())) {
            return;
        }

        client.sendCommand(buildCommand(name));
        sent++;
        sendTimer.reset();
    }

    @Override
    public void onEnable() {
        sent = 0;
        sendTimer.reset();
    }

    @Override
    public void onDisable() {
        sendTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        sendTimer.reset();
    }

    public int getSentCount() {
        return sent;
    }

    private long nextDelayMillis() {
        double low = Math.min(delay.getLow(), delay.getHigh());
        double high = Math.max(delay.getLow(), delay.getHigh());
        double seconds = low + random.nextDouble() * (high - low);
        return Math.max(250L, (long) (seconds * 1000.0));
    }

    /**
     * "Default" issues a normal /tpa. Alternate mode names are accepted so servers that use
     * /tpahere or /tpaccept can reuse the same module.
     */
    private String buildCommand(String name) {
        String selected = mode.get() == null ? "Default" : mode.get();
        if (selected.equalsIgnoreCase("Here") || selected.equalsIgnoreCase("TpaHere")) {
            return "tpahere " + name;
        }
        if (selected.equalsIgnoreCase("Accept")) {
            return "tpaccept " + name;
        }
        return "tpa " + name;
    }
}
