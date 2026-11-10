package com.krypton.clean.modules.client;

import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Arrays;
import java.util.Locale;

/**
 * Krypton module: Radio
 * Original class: dev.krypton.5n
 * Category: Client
 *
 * Holds the station, volume and playback state for the radio. The stub API has
 * no audio output, so the module never opens a stream and exposes its state
 * through getters for the HUD or a future audio backend.
 * Confidence: inferred
 */
public final class Radio extends Module {
    private final SliderSetting volume = new SliderSetting("Volume", 50.0, 0.0, 100.0, 1.0);
    private final ModeSetting chanel = new ModeSetting("Chanel", "Default", "Default");

    private static final String[] STATIONS = {
            "1LIVE",
            "N-JOY",
            "Radio Bob!",
            "Rock Antenne",
            "Sunshine Live"
    };

    private final Timer playbackTimer = new Timer();
    private boolean playing;
    private int playbackSeconds;
    private long lastSample;

    public Radio() {
        super("Radio", "Plays fire music straight from German radio stations", Category.CLIENT);
        registerSettings(volume, chanel);
    }

    @Override
    public void onEnable() {
        playing = true;
        playbackSeconds = 0;
        lastSample = System.currentTimeMillis();
        playbackTimer.reset();
    }

    @Override
    public void onDisable() {
        playing = false;
        playbackSeconds = 0;
        lastSample = 0L;
    }

    @Override
    public void onWorldLeave() {
        // The station keeps running across worlds, but the next tick must not
        // count the whole world-loading pause as listening time.
        lastSample = 0L;
        playbackTimer.reset();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        if (playbackTimer.hasElapsed(1_000L)) {
            long now = System.currentTimeMillis();
            long elapsed = lastSample <= 0L ? 1_000L : now - lastSample;
            playbackSeconds += (int) Math.max(0L, elapsed / 1_000L);
            lastSample = now;
            playbackTimer.reset();
        }
    }

    public boolean isPlaying() {
        return isEnabled() && playing;
    }

    public String getChannel() {
        String configured = chanel.get();
        if (configured == null || configured.trim().isEmpty() || configured.equalsIgnoreCase("Default")) {
            return STATIONS[0];
        }
        for (String station : STATIONS) {
            if (station.equalsIgnoreCase(configured)) {
                return station;
            }
        }
        return configured;
    }

    public int getStationIndex() {
        String channel = getChannel();
        for (int index = 0; index < STATIONS.length; index++) {
            if (STATIONS[index].equalsIgnoreCase(channel)) {
                return index;
            }
        }
        return -1;
    }

    public int getStationCount() {
        return STATIONS.length;
    }

    public String getStationName(int index) {
        if (index < 0 || index >= STATIONS.length) {
            return "";
        }
        return STATIONS[index];
    }

    public String[] getStations() {
        return Arrays.copyOf(STATIONS, STATIONS.length);
    }

    public int getVolumePercent() {
        return (int) Math.max(0, Math.min(100, Math.round(volume.get())));
    }

    public float getVolume() {
        return getVolumePercent() / 100.0f;
    }

    public int getPlaybackSeconds() {
        return playbackSeconds;
    }

    public String getStatusText() {
        if (!isPlaying()) {
            return "Radio stopped";
        }
        return "Radio: " + getChannel() + " (" + getVolumePercent() + "%)";
    }

    public String getChannelKey() {
        String configured = chanel.get();
        return configured == null || configured.trim().isEmpty()
                ? "default"
                : configured.toLowerCase(Locale.ROOT);
    }
}
