package com.krypton.clean.modules.misc;

import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.event.PacketEvent;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Auto Reconnect
 * Original native class: dev.krypton.6Q
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoReconnect extends Module {
    // The amount of seconds to wait before reconnecting to the server
    private final SliderSetting delay = new SliderSetting("Delay", 0.0, 0.0, 100.0, 1.0);
    // Will hide the buttons related to Auto Reconnect
    private final BoolSetting hideButtons = new BoolSetting("Hide Buttons", false);
    // Send a command when you reconnect to the server
    private final BoolSetting sendOnJoin = new BoolSetting("Send On Join", false);
    // The command to send when you reconnect
    private final TextSetting onJoinCommand = new TextSetting("On Join Command", "");

    private final Timer reconnectTimer = new Timer();

    private boolean waitingForReconnect;
    private boolean joinCommandPending;
    private boolean sawWorld;
    private int attempts;
    private String lastStatus = "Idle";

    public AutoReconnect() {
        super("Auto Reconnect", "Automatically reconnects when disconnected from a server", Category.MISC);
        registerSettings(delay, hideButtons, sendOnJoin, onJoinCommand);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        boolean inWorld = client.getWorld() != null && client.getPlayer() != null;

        if (inWorld) {
            if (joinCommandPending) {
                sendJoinCommand(client);
                joinCommandPending = false;
            }
            if (waitingForReconnect) {
                waitingForReconnect = false;
                lastStatus = "Connected";
            }
            sawWorld = true;
            return;
        }

        if (!sawWorld) {
            return;
        }

        if (!waitingForReconnect) {
            waitingForReconnect = true;
            reconnectTimer.reset();
            joinCommandPending = true;
            lastStatus = "Disconnected from " + client.getServerAddress();
            return;
        }

        long delayMillis = Math.max(0L, (long) (delay.get() * 1000.0));
        if (!reconnectTimer.hasElapsed(delayMillis)) {
            return;
        }

        attempts++;
        reconnectTimer.reset();
        lastStatus = "Reconnect attempt " + attempts + " for " + client.getServerAddress();
        // MinecraftClient has no connect()/disconnect() method in the clean API. The countdown and
        // target address are tracked here so the host connection layer can perform the actual
        // connect; the on-join command is dispatched by the in-world branch above.
    }

    @Override
    public void onPacket(PacketEvent event) {
        if (!isEnabled() || event == null || !event.isIncoming()) {
            return;
        }
        String name = event.getPacketName().toLowerCase(Locale.ROOT);
        if (name.contains("disconnect")) {
            markDisconnected("Disconnect packet received");
        }
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || event == null || event.getMessage() == null) {
            return;
        }
        String message = event.getMessage().toLowerCase(Locale.ROOT);
        if (message.contains("disconnected") || message.contains("connection lost")
                || message.contains("timed out") || message.contains("server closed")
                || message.contains("kicked")) {
            markDisconnected("Disconnect message detected");
        }
    }

    @Override
    public void onWorldLeave() {
        if (!isEnabled()) {
            return;
        }
        markDisconnected("World left");
    }

    @Override
    public void onEnable() {
        waitingForReconnect = false;
        joinCommandPending = false;
        sawWorld = MinecraftClient.getInstance().getWorld() != null;
        attempts = 0;
        lastStatus = "Idle";
        reconnectTimer.reset();
    }

    @Override
    public void onDisable() {
        waitingForReconnect = false;
        joinCommandPending = false;
        attempts = 0;
        lastStatus = "Idle";
        reconnectTimer.reset();
    }

    public boolean isWaitingForReconnect() {
        return waitingForReconnect;
    }

    public boolean areButtonsHidden() {
        return hideButtons.get();
    }

    public String getLastStatus() {
        return lastStatus;
    }

    public int getAttempts() {
        return attempts;
    }

    private void markDisconnected(String reason) {
        sawWorld = true;
        if (!waitingForReconnect) {
            reconnectTimer.reset();
        }
        waitingForReconnect = true;
        joinCommandPending = true;
        lastStatus = reason;
    }

    private void sendJoinCommand(MinecraftClient client) {
        if (!sendOnJoin.get()) {
            return;
        }
        String command = onJoinCommand.get();
        if (command == null || command.trim().isEmpty()) {
            return;
        }
        client.sendCommand(command.trim());
    }
}
