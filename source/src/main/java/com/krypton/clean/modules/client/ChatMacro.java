package com.krypton.clean.modules.client;

import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Chat Macro
 * Original class: dev.krypton.52
 * Category: Client
 *
 * Macro text format, one entry per line:
 *   G=gg
 *   R=/spawn
 *   F6=team join blue
 * The left side accepts a GLFW key code or a key name (A-Z, 0-9, F1-F12,
 * SPACE, ENTER, TAB, ESCAPE, arrow keys, SHIFT, CTRL, ALT).
 * Confidence: inferred
 */
public final class ChatMacro extends Module {
    // Click to manage chat macros
    private final TextSetting macros = new TextSetting("Macros", "");
    // Allow macros to trigger while a GUI screen is open
    private final BoolSetting workInGUIs = new BoolSetting("Work in GUIs", false);

    private final Map<Integer, String> bindings = new LinkedHashMap<>();
    private final Set<Integer> heldKeys = new LinkedHashSet<>();
    private final Timer dispatchTimer = new Timer();
    private String lastDefinition;
    private String pendingMessage;

    public ChatMacro() {
        super("Chat Macro", "Bind chat messages and commands to keys", Category.CLIENT);
        registerSettings(macros, workInGUIs);
    }

    @Override
    public void onEnable() {
        refreshBindings();
        dispatchTimer.reset();
    }

    @Override
    public void onDisable() {
        heldKeys.clear();
        pendingMessage = null;
    }

    @Override
    public void onWorldLeave() {
        // Key state is not guaranteed to be released when the world unloads.
        heldKeys.clear();
        pendingMessage = null;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        refreshBindings();
        if (pendingMessage != null && dispatchTimer.hasElapsed(50L)) {
            dispatch(pendingMessage);
            pendingMessage = null;
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!pressed) {
            heldKeys.remove(key);
            return;
        }
        if (!isEnabled()) {
            return;
        }
        if (!workInGUIs.get() && MinecraftClient.getInstance().getCurrentScreen() != null) {
            return;
        }
        if (!heldKeys.add(key)) {
            return;
        }

        refreshBindings();
        String message = bindings.get(key);
        if (message == null || message.trim().isEmpty()) {
            return;
        }

        pendingMessage = message;
        dispatchTimer.reset();
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || event == null || !event.isCommand()) {
            return;
        }

        String command = event.getCommand().trim();
        if (!command.equals("macro") && !command.startsWith("macro ")) {
            return;
        }
        event.setCancelled(true);

        String[] parts = command.split("\\s+", 4);
        if (parts.length < 2) {
            sendHelp();
            return;
        }

        String action = parts[1].toLowerCase(Locale.ROOT);
        if (action.equals("add")) {
            addMacro(parts);
        } else if (action.equals("remove") || action.equals("delete")) {
            removeMacro(parts);
        } else if (action.equals("list")) {
            listMacros();
        } else if (action.equals("clear")) {
            bindings.clear();
            macros.set("");
            lastDefinition = "";
            sendLocal("All macros cleared.");
        } else {
            sendHelp();
        }
    }

    public Map<Integer, String> getBindings() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(bindings));
    }

    public String getMacroText() {
        return macros.get();
    }

    public boolean isBound(int key) {
        return bindings.containsKey(key);
    }

    public String describeKey(int key) {
        if ((key >= 65 && key <= 90) || (key >= 48 && key <= 57) || (key >= 97 && key <= 122)) {
            return String.valueOf((char) key).toUpperCase(Locale.ROOT);
        }
        if (key >= 290 && key <= 301) {
            return "F" + (key - 289);
        }
        switch (key) {
            case 32:
                return "SPACE";
            case 256:
                return "ESCAPE";
            case 257:
                return "ENTER";
            case 258:
                return "TAB";
            case 259:
                return "BACKSPACE";
            case 262:
                return "RIGHT";
            case 263:
                return "LEFT";
            case 264:
                return "DOWN";
            case 265:
                return "UP";
            case 340:
                return "SHIFT";
            case 341:
                return "CTRL";
            case 342:
                return "ALT";
            default:
                return String.valueOf(key);
        }
    }

    private void refreshBindings() {
        String definition = macros.get();
        if (definition == null) {
            definition = "";
        }
        if (definition.equals(lastDefinition)) {
            return;
        }

        bindings.clear();
        String[] lines = definition.split("\\R|;");
        for (String line : lines) {
            String entry = line.trim();
            if (entry.isEmpty() || entry.startsWith("#") || entry.startsWith("//")) {
                continue;
            }

            int separator = entry.indexOf('=');
            if (separator < 0) {
                separator = entry.indexOf(':');
            }
            if (separator <= 0 || separator >= entry.length() - 1) {
                continue;
            }

            String keyToken = entry.substring(0, separator).trim();
            String message = entry.substring(separator + 1).trim();
            int key = parseKeyCode(keyToken);
            if (key >= 0 && !message.isEmpty()) {
                bindings.put(key, message);
            }
        }
        lastDefinition = definition;
    }

    private void addMacro(String[] parts) {
        if (parts.length < 4) {
            sendLocal("Usage: /macro add <key> <message>");
            return;
        }
        int key = parseKeyCode(parts[2]);
        String message = parts[3].trim();
        if (key < 0) {
            sendLocal("Unknown key: " + parts[2]);
            return;
        }
        if (message.isEmpty()) {
            sendLocal("Macro message cannot be empty.");
            return;
        }

        bindings.put(key, message);
        persistBindings();
        sendLocal(describeKey(key) + " -> " + message);
    }

    private void removeMacro(String[] parts) {
        if (parts.length < 3) {
            sendLocal("Usage: /macro remove <key>");
            return;
        }
        int key = parseKeyCode(parts[2]);
        if (key < 0) {
            sendLocal("Unknown key: " + parts[2]);
            return;
        }
        if (bindings.remove(key) == null) {
            sendLocal("No macro bound to " + describeKey(key) + ".");
            return;
        }

        persistBindings();
        sendLocal("Removed macro from " + describeKey(key) + ".");
    }

    private void listMacros() {
        if (bindings.isEmpty()) {
            sendLocal("No macros configured.");
            return;
        }
        for (Map.Entry<Integer, String> entry : bindings.entrySet()) {
            sendLocal(describeKey(entry.getKey()) + " -> " + entry.getValue());
        }
    }

    private void persistBindings() {
        StringBuilder text = new StringBuilder();
        for (Map.Entry<Integer, String> entry : bindings.entrySet()) {
            if (text.length() > 0) {
                text.append('\n');
            }
            text.append(entry.getKey()).append('=').append(entry.getValue());
        }
        macros.set(text.toString());
        lastDefinition = text.toString();
    }

    private void dispatch(String message) {
        String text = message.trim();
        if (text.isEmpty()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (text.startsWith("/")) {
            client.sendCommand(text.substring(1));
        } else {
            client.sendChat(text);
        }
    }

    private void sendHelp() {
        sendLocal("Usage: /macro add <key> <message> | remove <key> | list | clear");
    }

    private void sendLocal(String message) {
        MinecraftClient.getInstance().sendChat("[Chat Macro] " + message);
    }

    private static int parseKeyCode(String token) {
        String value = token == null ? "" : token.trim().toUpperCase(Locale.ROOT);
        if (value.startsWith("KEY_")) {
            value = value.substring(4);
        }
        if (value.isEmpty()) {
            return -1;
        }

        int parsed = -1;
        try {
            parsed = Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            parsed = -1;
        }
        if (parsed >= 0) {
            return parsed;
        }

        if (value.length() == 1) {
            char character = value.charAt(0);
            if ((character >= 'A' && character <= 'Z') || (character >= '0' && character <= '9')) {
                return character;
            }
        }
        if (value.matches("F\\d{1,2}")) {
            int number = Integer.parseInt(value.substring(1));
            if (number >= 1 && number <= 12) {
                return 289 + number;
            }
        }

        switch (value) {
            case "SPACE":
                return 32;
            case "ESCAPE":
            case "ESC":
                return 256;
            case "ENTER":
            case "RETURN":
                return 257;
            case "TAB":
                return 258;
            case "BACKSPACE":
                return 259;
            case "INSERT":
                return 260;
            case "DELETE":
                return 261;
            case "RIGHT":
                return 262;
            case "LEFT":
                return 263;
            case "DOWN":
                return 264;
            case "UP":
                return 265;
            case "PAGE_UP":
                return 266;
            case "PAGE_DOWN":
                return 267;
            case "HOME":
                return 268;
            case "END":
                return 269;
            case "CAPS_LOCK":
                return 280;
            case "SHIFT":
            case "LEFT_SHIFT":
                return 340;
            case "CTRL":
            case "CONTROL":
            case "LEFT_CONTROL":
                return 341;
            case "ALT":
            case "LEFT_ALT":
                return 342;
            case "SUPER":
                return 343;
            case "RIGHT_SHIFT":
                return 344;
            case "RIGHT_CONTROL":
                return 345;
            case "RIGHT_ALT":
                return 346;
            case "RIGHT_SUPER":
                return 347;
            default:
                return -1;
        }
    }
}
