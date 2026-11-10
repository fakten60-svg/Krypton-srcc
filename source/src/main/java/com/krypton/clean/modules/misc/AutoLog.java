package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Locale;

/**
 * Krypton module: Auto Log
 * Original native class: dev.krypton.6s
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoLog extends Module {
    private final SliderSetting keybind = new SliderSetting("Keybind", 50.0, 0.0, 100.0, 1.0);
    private final TextSetting webhook = new TextSetting("Webhook", "");
    private final BoolSetting ignoreFriends = new BoolSetting("Ignore Friends", false);

    private final Timer scanTimer = new Timer();

    private HttpClient webhookClient;
    private String pendingWebhookPayload = "";
    private String lastAlert = "";
    private boolean disconnected;

    public AutoLog() {
        super("Auto Log", "Automatically logs off when someone is near you", Category.MISC);
        registerSettings(keybind, webhook, ignoreFriends);
    }

    @Override
    public void onTick() {
        if (!isEnabled() || disconnected) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !player.isAlive()) {
            return;
        }
        if (!scanTimer.hasElapsed(250L)) {
            return;
        }
        scanTimer.reset();

        double range = Math.max(4.0, Math.min(128.0, keybind.get()));
        PlayerEntity nearest = null;
        double nearestDistance = range * range;

        for (PlayerEntity other : world.getPlayers()) {
            if (other == null || other == player || other.getId() == player.getId()) {
                continue;
            }
            if (!other.isAlive() || other.isBot()) {
                continue;
            }
            if (ignoreFriends.get() && FriendManager.isFriend(other)) {
                continue;
            }
            double distance = other.getPos().squaredDistanceTo(player.getPos());
            if (distance <= nearestDistance) {
                nearestDistance = distance;
                nearest = other;
            }
        }

        if (nearest == null) {
            return;
        }

        lastAlert = buildAlert(player, nearest, Math.sqrt(nearestDistance));
        postWebhook(webhook.get(), lastAlert);
        detachClient(client);
    }

    @Override
    public void onEnable() {
        disconnected = false;
        lastAlert = "";
        pendingWebhookPayload = "";
        scanTimer.reset();
    }

    @Override
    public void onDisable() {
        disconnected = false;
        scanTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        scanTimer.reset();
        disconnected = false;
    }

    public String getLastAlert() {
        return lastAlert;
    }

    private String buildAlert(ClientPlayerEntity player, PlayerEntity nearest, double distance) {
        String dimension = MinecraftClient.getInstance().getWorld() == null
                ? "unknown"
                : MinecraftClient.getInstance().getWorld().getDimension();
        return String.format(Locale.ROOT,
                "**%s** is near you (%.1f blocks)\nYour position: %.1f, %.1f, %.1f (%s)\nAttacker: %s",
                nearest.getName(), distance,
                player.getX(), player.getY(), player.getZ(), dimension,
                nearest.getName());
    }

    /**
     * The clean API has no disconnect call, so a logoff is represented by detaching the local
     * world and player references. An external transport can pick up the pending payload.
     */
    private void detachClient(MinecraftClient client) {
        disconnected = true;
        client.closeScreen();
        client.setPlayer(null);
        client.setWorld(null);
    }

    /**
     * Sends the alert to the configured Discord webhook without blocking the game thread. A blank
     * or malformed URL is ignored so configuration mistakes never interrupt play.
     */
    private void postWebhook(String url, String content) {
        pendingWebhookPayload = content;
        if (url == null || url.isBlank()) {
            return;
        }
        try {
            if (webhookClient == null) {
                webhookClient = HttpClient.newBuilder()
                        .connectTimeout(Duration.ofSeconds(5))
                        .build();
            }
            String body = "{\"content\":\"" + escapeJson(content) + "\"}";
            HttpRequest request = HttpRequest.newBuilder(URI.create(url.trim()))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();
            webhookClient.sendAsync(request, HttpResponse.BodyHandlers.discarding());
        } catch (RuntimeException ignored) {
            // A bad URL or unavailable HTTP stack should not break the tick loop.
        }
    }

    public String getPendingWebhookPayload() {
        return pendingWebhookPayload;
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
    }
}
