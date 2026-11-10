package com.krypton.clean.modules.misc;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Weather Notifier
 * Original native class: dev.krypton.6W
 * Category: Misc
 * Confidence: inferred
 */
public final class WeatherNotifier extends Module {
    private final TextSetting keybind = new TextSetting("Keybind", "");
    private final TextSetting keybind2 = new TextSetting("Keybind", "");
    private final TextSetting keybind3 = new TextSetting("Keybind", "");
    private final TextSetting position = new TextSetting("Position", "");

    private final Timer notifyTimer = new Timer();
    private String lastWeather = "";
    private String lastNotification = "";
    private boolean initialized;

    public WeatherNotifier() {
        super("Weather Notifier", "Notifies you when the weather changes", Category.MISC);
        registerSettings(keybind, keybind2, keybind3, position);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        if (world == null) {
            return;
        }
        String weather = normalize(world.getWeather());
        if (!initialized) {
            lastWeather = weather;
            initialized = true;
            return;
        }
        if (weather.equalsIgnoreCase(lastWeather)) {
            return;
        }

        String message = messageFor(weather);
        if (!message.isEmpty() && (lastNotification.isEmpty() || notifyTimer.hasElapsed(500L))) {
            lastNotification = format(message, weather, client.getPlayer(), world);
            client.sendChat(lastNotification);
            notifyTimer.reset();
        }
        lastWeather = weather;
    }

    @Override
    public void onDisable() {
        initialized = false;
        lastWeather = "";
    }

    @Override
    public void onWorldLeave() {
        initialized = false;
        lastWeather = "";
        lastNotification = "";
    }

    public String getLastWeather() {
        return lastWeather;
    }

    public String getCurrentWeather() {
        World world = MinecraftClient.getInstance().getWorld();
        return world == null ? "" : normalize(world.getWeather());
    }

    public String getLastNotification() {
        return lastNotification;
    }

    private String messageFor(String weather) {
        String lower = weather.toLowerCase(Locale.ROOT);
        String template;
        String fallback;
        if (lower.contains("thunder")) {
            template = keybind2.get();
            fallback = "[Weather] Thunder started at {position}";
        } else if (lower.contains("rain")) {
            template = keybind.get();
            fallback = "[Weather] Rain started at {position}";
        } else {
            template = keybind3.get();
            fallback = "[Weather] Weather cleared at {position}";
        }
        return template == null || template.trim().isEmpty() ? fallback : template.trim();
    }

    private String format(String template, String weather, PlayerEntity player, World world) {
        Vec3d pos = player == null ? new Vec3d(0, 0, 0) : player.getPos();
        String configuredPosition = position.get();
        String positionText = configuredPosition == null ? "" : configuredPosition.trim();
        if (positionText.isEmpty()) {
            positionText = String.format(Locale.ROOT, "%.1f, %.1f, %.1f", pos.x, pos.y, pos.z);
        } else {
            positionText = replaceTokens(positionText, weather, player, world, pos);
        }
        return replaceTokens(template, weather, player, world, pos)
                .replace("{position}", positionText);
    }

    private String replaceTokens(String value, String weather, PlayerEntity player, World world, Vec3d pos) {
        String playerName = player == null ? "" : player.getName();
        return value
                .replace("{weather}", weather)
                .replace("{player}", playerName == null ? "" : playerName)
                .replace("{world}", world.getDimension())
                .replace("{dimension}", world.getDimension())
                .replace("{x}", String.format(Locale.ROOT, "%.1f", pos.x))
                .replace("{y}", String.format(Locale.ROOT, "%.1f", pos.y))
                .replace("{z}", String.format(Locale.ROOT, "%.1f", pos.z));
    }

    private static String normalize(String weather) {
        return weather == null || weather.isBlank() ? "Clear" : weather.trim();
    }
}
