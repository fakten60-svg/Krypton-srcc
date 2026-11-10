package com.krypton.clean.modules.client;

import com.krypton.clean.event.PacketEvent;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Krypton+
 * Original class: dev.krypton.5K
 * Category: Client
 *
 * Keeps the client screen alive on freeze servers by cancelling incoming
 * close-screen packets, and exposes the client status for other client modules.
 * Confidence: inferred
 */
public final class Krypton extends Module {
    // For servers with freeze plugins that don't let you open the GUI
    private final BoolSetting preventClose = new BoolSetting("Prevent Close", false);

    private final Timer restoreTimer = new Timer();
    private Object lastScreen;
    private boolean restorePending;
    private boolean statusActive;

    public Krypton() {
        super("Krypton+", "Settings for the client", Category.CLIENT);
        registerSettings(preventClose);
    }

    @Override
    public void onEnable() {
        statusActive = true;
        restorePending = false;
        lastScreen = MinecraftClient.getInstance().getCurrentScreen();
        restoreTimer.reset();
    }

    @Override
    public void onDisable() {
        statusActive = false;
        restorePending = false;
        lastScreen = null;
    }

    @Override
    public void onWorldLeave() {
        restorePending = false;
        lastScreen = null;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        Object screen = client.getCurrentScreen();
        if (screen != null) {
            lastScreen = screen;
            restorePending = false;
            return;
        }

        // Only re-install a screen that was closed by a cancelled server packet.
        // A screen the user closed normally is not restored.
        if (restorePending && lastScreen != null && restoreTimer.hasElapsed(50L)) {
            client.setCurrentScreen(lastScreen);
            restorePending = false;
        }
    }

    @Override
    public void onPacket(PacketEvent event) {
        if (!isEnabled() || !preventClose.get() || event == null) {
            return;
        }
        if (!isScreenClosePacket(event)) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        Object screen = client.getCurrentScreen();
        if (screen == null) {
            return;
        }

        lastScreen = screen;
        event.cancel();
        restorePending = true;
        restoreTimer.reset();
    }

    /**
     * Status reported to the HUD and to other client modules.
     */
    public boolean isActive() {
        return isEnabled() && statusActive;
    }

    public boolean isGuiProtected() {
        return isActive() && preventClose.get();
    }

    public String getStatusText() {
        if (!isEnabled()) {
            return "Krypton+ disabled";
        }
        return preventClose.get() ? "Krypton+ | GUI lock active" : "Krypton+ active";
    }

    public Object getLastScreen() {
        return lastScreen;
    }

    private boolean isScreenClosePacket(PacketEvent event) {
        if (!event.isIncoming()) {
            return false;
        }
        String name = event.getPacketName().toLowerCase(Locale.ROOT);
        boolean closes = name.contains("close");
        boolean screen = name.contains("screen") || name.contains("container") || name.contains("window");
        return closes && screen;
    }
}
