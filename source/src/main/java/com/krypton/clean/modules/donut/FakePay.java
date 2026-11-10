package com.krypton.clean.modules.donut;

import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/**
 * Krypton module: Fake Pay
 * Original native class: dev.krypton.5w
 * Category: Donut
 * Confidence: inferred
 */
public final class FakePay extends Module {
    // Command: typing /pay <player> <amount> in chat triggers the fake pay. Keybind: press the activate key
    private final ModeSetting trigger = new ModeSetting("Trigger", "Default", "Default");
    // The player name to fake pay
    private final TextSetting player = new TextSetting("Player", "");
    // The amount to fake pay
    private final TextSetting amount = new TextSetting("Amount", "");
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    // Deduct pay amount from FakeStats money
    private final BoolSetting fakestatsCompat = new BoolSetting("FakeStats Compat", false);
    // Also show the message above the hotbar, the way the server does
    private final BoolSetting actionBar = new BoolSetting("Action Bar", false);

    private final List<FakeMessage> messages = new ArrayList<>();
    private String actionMessage = "";
    private long actionUntil;

    public FakePay() {
        super("Fake Pay", "Sends a fake pay message in chat", Category.DONUT);
        registerSettings(trigger, player, amount, activateKey, fakestatsCompat, actionBar);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        long now = System.currentTimeMillis();
        Iterator<FakeMessage> iterator = messages.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().expiresAt <= now) {
                iterator.remove();
            }
        }
        if (now > actionUntil) {
            actionMessage = "";
        }
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || event == null || !event.isCommand()) {
            return;
        }
        String command = event.getCommand() == null ? "" : event.getCommand().trim();
        if (!command.equalsIgnoreCase("pay") && !command.toLowerCase(Locale.ROOT).startsWith("pay ")) {
            return;
        }
        event.setCancelled(true);
        String rest = command.length() <= 3 ? "" : command.substring(3).trim();
        String target = player.get() == null ? "" : player.get().trim();
        String value = amount.get() == null ? "" : amount.get().trim();
        if (!rest.isEmpty()) {
            String[] parts = rest.split("\\s+");
            if (parts.length >= 2) {
                target = parts[0];
                value = parts[1];
            } else if (parts.length == 1) {
                value = parts[0];
            }
        }
        showFakePay(target, value);
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (!matchesKey(activateKey.get(), key)) {
            return;
        }
        String target = player.get() == null ? "" : player.get().trim();
        String value = amount.get() == null ? "" : amount.get().trim();
        showFakePay(target, value);
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || context == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui()) {
            return;
        }
        float x = 6.0f;
        float y = context.screenHeight() - 74.0f;
        for (int i = messages.size() - 1; i >= 0; i--) {
            FakeMessage message = messages.get(i);
            float width = context.textWidth(message.text, 1.0f) + 8.0f;
            context.draw2DRect(x, y - 1.0f, width, 11.0f, new Color(0, 0, 0, 110));
            context.draw2DText(message.text, x + 4.0f, y, new Color(255, 235, 170), 1.0f, true);
            y -= 12.0f;
        }
        if (!actionMessage.isEmpty() && System.currentTimeMillis() <= actionUntil) {
            float width = context.textWidth(actionMessage, 1.0f);
            float centerX = (context.screenWidth() - width) / 2.0f;
            float actionY = context.screenHeight() - 58.0f;
            context.draw2DRect(centerX - 4.0f, actionY - 1.0f, width + 8.0f, 11.0f, new Color(0, 0, 0, 110));
            context.draw2DText(actionMessage, centerX, actionY, new Color(255, 235, 170), 1.0f, true);
        }
    }

    @Override
    public void onDisable() {
        messages.clear();
        actionMessage = "";
        actionUntil = 0L;
    }

    private void showFakePay(String target, String value) {
        String name = target == null || target.isBlank() ? "unknown" : target.trim();
        String paid = value == null || value.isBlank() ? "0" : value.trim();
        String text = "You paid " + name + " $" + paid;
        messages.add(new FakeMessage(text, System.currentTimeMillis() + 6000L));
        while (messages.size() > 8) {
            messages.remove(0);
        }
        if (actionBar.get()) {
            actionMessage = text;
            actionUntil = System.currentTimeMillis() + 3500L;
        }
        if (fakestatsCompat.get()) {
            FakeStats.deductMoney(parseAmount(paid));
        }
    }

    private static long parseAmount(String text) {
        if (text == null) {
            return 0L;
        }
        String value = text.trim().toLowerCase(Locale.ROOT).replace(",", "").replace("$", "").replace(" ", "");
        if (value.isEmpty()) {
            return 0L;
        }
        long multiplier = 1L;
        char suffix = value.charAt(value.length() - 1);
        if (suffix == 'k') {
            multiplier = 1_000L;
            value = value.substring(0, value.length() - 1);
        } else if (suffix == 'm') {
            multiplier = 1_000_000L;
            value = value.substring(0, value.length() - 1);
        } else if (suffix == 'b') {
            multiplier = 1_000_000_000L;
            value = value.substring(0, value.length() - 1);
        }
        try {
            return (long) (Double.parseDouble(value) * multiplier);
        } catch (NumberFormatException ignored) {
            return 0L;
        }
    }

    private static boolean matchesKey(String binding, int key) {
        if (binding == null) {
            return false;
        }
        String value = binding.trim();
        if (value.isEmpty() || value.equalsIgnoreCase("unbound")) {
            return false;
        }
        try {
            return Integer.parseInt(value) == key;
        } catch (NumberFormatException ignored) {
            return value.length() == 1 && key == Character.toUpperCase(value.charAt(0));
        }
    }

    private record FakeMessage(String text, long expiresAt) {
    }
}
