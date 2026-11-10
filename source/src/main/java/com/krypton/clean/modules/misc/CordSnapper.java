package com.krypton.clean.modules.misc;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;

/**
 * Krypton module: Cord Snapper
 * Original native class: dev.krypton.6b
 * Category: Misc
 * Confidence: inferred
 */
public final class CordSnapper extends Module {
    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    private final TextSetting webhook = new TextSetting("Webhook", "");

    private final Timer cooldown = new Timer();
    private boolean wasDown;
    private boolean firstActivation = true;
    private String lastSnapshot = "";

    public CordSnapper() {
        super("Cord Snapper", "Sends base coordinates to a Discord webhook", Category.MISC);
        registerSettings(activateKey, webhook);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null) {
            wasDown = false;
            return;
        }

        boolean down = isActivationDown(client, activateKey.get());
        if (down && !wasDown && (firstActivation || cooldown.hasElapsed(1000L))) {
            firstActivation = false;
            cooldown.reset();
            lastSnapshot = snapshot(client, world, player);
            deliver(client, lastSnapshot);
        }
        wasDown = down;
    }

    @Override
    public void onDisable() {
        wasDown = false;
        firstActivation = true;
    }

    public String getLastSnapshot() {
        return lastSnapshot;
    }

    public boolean isWebhookConfigured() {
        String url = webhook.get();
        return url != null && (url.startsWith("http://") || url.startsWith("https://"));
    }

    private String snapshot(MinecraftClient client, World world, PlayerEntity player) {
        Vec3d pos = player.getPos();
        return String.format(Locale.ROOT, "%s | %.1f, %.1f, %.1f | %s | %s",
                player.getName(), pos.x, pos.y, pos.z, world.getDimension(), client.getServerAddress());
    }

    private void deliver(MinecraftClient client, String snapshot) {
        String url = webhook.get();
        if (url == null || url.isBlank() || !isWebhookConfigured()) {
            client.sendChat("[Cord Snapper] " + snapshot);
            return;
        }
        String payload = "{\"content\":\"" + escapeJson("Cord Snapper: " + snapshot) + "\"}";
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload, StandardCharsets.UTF_8))
                    .build();
            HTTP_CLIENT.sendAsync(request, HttpResponse.BodyHandlers.discarding())
                    .exceptionally(error -> null);
        } catch (RuntimeException exception) {
            client.sendChat("[Cord Snapper] " + snapshot);
        }
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
    }

    private static boolean isActivationDown(MinecraftClient client, String binding) {
        int mouse = mouseButton(binding);
        if (mouse >= 0) {
            return client.isMouseDown(mouse);
        }
        int key = keyCode(binding);
        return key >= 0 && client.isKeyDown(key);
    }

    private static int mouseButton(String binding) {
        if (binding == null) {
            return -1;
        }
        String value = binding.trim().toLowerCase(Locale.ROOT);
        if (!value.startsWith("key.mouse.")) {
            return -1;
        }
        return switch (value.substring("key.mouse.".length())) {
            case "left", "1" -> 0;
            case "right", "2" -> 1;
            case "middle", "3" -> 2;
            default -> -1;
        };
    }

    private static int keyCode(String binding) {
        if (binding == null) {
            return -1;
        }
        String value = binding.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty() || value.equals("unbound") || value.equals("none")) {
            return -1;
        }
        if (value.startsWith("key.keyboard.")) {
            value = value.substring("key.keyboard.".length());
        }
        if (value.length() == 1) {
            char key = Character.toUpperCase(value.charAt(0));
            if ((key >= 'A' && key <= 'Z') || (key >= '0' && key <= '9')) {
                return key;
            }
        }
        return switch (value) {
            case "space" -> 32;
            case "apostrophe" -> 39;
            case "comma" -> 44;
            case "minus" -> 45;
            case "period" -> 46;
            case "slash" -> 47;
            case "semicolon" -> 59;
            case "equal" -> 61;
            case "left.bracket" -> 91;
            case "backslash" -> 92;
            case "right.bracket" -> 93;
            case "grave" -> 96;
            case "enter" -> 257;
            case "tab" -> 258;
            case "backspace" -> 259;
            case "escape" -> 256;
            case "right" -> 262;
            case "left" -> 263;
            case "down" -> 264;
            case "up" -> 265;
            case "left.shift" -> 340;
            case "left.control" -> 341;
            case "left.alt" -> 342;
            case "right.shift" -> 344;
            case "right.control" -> 345;
            case "right.alt" -> 346;
            default -> functionKey(value);
        };
    }

    private static int functionKey(String value) {
        if (!value.startsWith("f") || value.length() > 3) {
            return -1;
        }
        try {
            int number = Integer.parseInt(value.substring(1));
            return number >= 1 && number <= 25 ? 289 + number : -1;
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }
}
