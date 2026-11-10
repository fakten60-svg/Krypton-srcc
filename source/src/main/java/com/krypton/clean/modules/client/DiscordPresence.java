package com.krypton.clean.modules.client;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Discord Presence
 * Original class: dev.krypton.54
 * Category: Client
 *
 * Builds the presence payload locally. The stub API has no Discord client, so the
 * module keeps a safe, inspectable presence state instead of opening a connection.
 * Confidence: inferred
 */
public final class DiscordPresence extends Module {
    // Shows current server in presence
    private final BoolSetting showServer = new BoolSetting("Show Server", false);

    private static final long REFRESH_INTERVAL_MS = 15_000L;

    private final Timer refreshTimer = new Timer();
    private String details = "KRYPTON+";
    private String state = "Idle";
    private long sessionStart;
    private int partySize;
    private boolean presenceActive;
    private boolean lastShowServer;

    public DiscordPresence() {
        super("Discord Presence", "Displays Krypton as your presence on Discord.", Category.CLIENT);
        registerSettings(showServer);
    }

    @Override
    public void onEnable() {
        presenceActive = true;
        sessionStart = System.currentTimeMillis();
        lastShowServer = showServer.get();
        refreshPresence();
        refreshTimer.reset();
    }

    @Override
    public void onDisable() {
        presenceActive = false;
        details = "";
        state = "";
        partySize = 0;
        sessionStart = 0L;
    }

    @Override
    public void onWorldLeave() {
        if (isEnabled()) {
            refreshPresence();
            refreshTimer.reset();
        }
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        boolean showServerNow = showServer.get();
        if (showServerNow != lastShowServer || refreshTimer.hasElapsed(REFRESH_INTERVAL_MS)) {
            lastShowServer = showServerNow;
            refreshPresence();
            refreshTimer.reset();
        }
    }

    @Override
    public void onPlayerJoin(PlayerEntity player) {
        if (isEnabled()) {
            refreshPresence();
        }
    }

    @Override
    public void onPlayerLeave(PlayerEntity player) {
        if (isEnabled()) {
            refreshPresence();
        }
    }

    public boolean isPresenceActive() {
        return isEnabled() && presenceActive;
    }

    public String getDetails() {
        return details;
    }

    public String getState() {
        return state;
    }

    public String getPresenceLine() {
        if (!isPresenceActive()) {
            return "";
        }
        return details + " | " + state;
    }

    public long getSessionStart() {
        return sessionStart;
    }

    public int getPartySize() {
        return partySize;
    }

    public long getElapsedSeconds() {
        if (!isPresenceActive() || sessionStart <= 0L) {
            return 0L;
        }
        return Math.max(0L, (System.currentTimeMillis() - sessionStart) / 1000L);
    }

    private void refreshPresence() {
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        PlayerEntity player = client.getPlayer();

        partySize = world == null ? 0 : world.getPlayers().size();

        if (world == null || player == null) {
            details = "KRYPTON+";
            state = showServer.get() ? "Main menu" : "Idle";
            return;
        }

        String playerName = player.getName();
        details = playerName == null || playerName.isEmpty()
                ? "KRYPTON+ | Playing"
                : "KRYPTON+ | " + playerName;

        if (!showServer.get()) {
            state = "Playing Minecraft";
            return;
        }

        String server = client.getServerAddress();
        if (server == null || server.trim().isEmpty()) {
            server = client.isSingleplayer() ? "Singleplayer" : "Unknown server";
        }
        String dimension = world.getDimension();
        if (dimension != null && !dimension.isEmpty()) {
            state = server + " | " + shortDimension(dimension);
        } else {
            state = server;
        }
    }

    private String shortDimension(String dimension) {
        int separator = dimension.indexOf(':');
        if (separator >= 0 && separator < dimension.length() - 1) {
            return dimension.substring(separator + 1);
        }
        return dimension;
    }
}
