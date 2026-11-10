package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Auto Firework
 * Original native class: dev.krypton.6M
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoFirework extends Module {
    private final KeybindSetting keybind = new KeybindSetting("Keybind", "Unbound");
    private final SliderSetting delay = new SliderSetting("Delay", 0.0, 0.0, 100.0, 1.0);
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    // Delay after using firework before switching back.
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);

    private final Timer useTimer = new Timer();
    private final Timer switchTimer = new Timer();

    private boolean keyHeld;
    private int previousSlot = -1;

    public AutoFirework() {
        super("Auto Firework", "Switches to a firework and uses it when you press a bind.", Category.MISC);
        registerSettings(keybind, delay, switchBack, switchDelay);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null) {
            keyHeld = false;
            previousSlot = -1;
            return;
        }
        if (client.getCurrentScreen() != null) {
            keyHeld = false;
            return;
        }

        boolean down = isKeyDown(keybind.get());
        boolean pressed = down && !keyHeld;
        keyHeld = down;

        if (previousSlot >= 0 && switchTimer.hasElapsed(Math.max(0L, (long) switchDelay.get()))) {
            if (switchBack.get()) {
                player.setSelectedSlot(previousSlot);
            }
            previousSlot = -1;
        }

        if (!pressed) {
            return;
        }
        if (!useTimer.hasElapsed(Math.max(0L, (long) delay.get()))) {
            return;
        }
        if (!player.isFallFlying() && !hasElytraEquipped(player)) {
            return;
        }

        int slot = player.getInventory().findHotbarSlot("firework_rocket");
        if (slot < 0) {
            return;
        }
        ItemStack firework = player.getInventory().getStack(slot);
        if (firework.isEmpty()) {
            return;
        }

        int currentSlot = player.getSelectedSlot();
        if (currentSlot != slot) {
            player.setSelectedSlot(slot);
        }
        InteractionManager.getInstance().useItem(firework, slot);
        useTimer.reset();

        if (switchBack.get()) {
            previousSlot = currentSlot;
            switchTimer.reset();
        }
    }

    @Override
    public void onDisable() {
        swapBackImmediately();
        keyHeld = false;
        useTimer.reset();
        switchTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        previousSlot = -1;
        keyHeld = false;
        useTimer.reset();
        switchTimer.reset();
    }

    private void swapBackImmediately() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (switchBack.get() && previousSlot >= 0 && client.getPlayer() != null) {
            client.getPlayer().setSelectedSlot(previousSlot);
        }
        previousSlot = -1;
    }

    private boolean hasElytraEquipped(ClientPlayerEntity player) {
        ItemStack chest = player.getArmorItems()[2];
        return chest != null && chest.isElytra();
    }

    /**
     * Keybind settings are stored as display names (for example "R", "Space" or
     * "key.keyboard.r"), so they are translated to GLFW key codes before polling the client.
     */
    private boolean isKeyDown(String binding) {
        int code = keyCode(binding);
        return code >= 0 && MinecraftClient.getInstance().isKeyDown(code);
    }

    private static int keyCode(String binding) {
        if (binding == null) {
            return -1;
        }
        String key = binding.trim().toLowerCase(Locale.ROOT);
        if (key.isEmpty() || key.equals("unbound") || key.equals("none")) {
            return -1;
        }
        if (key.startsWith("key.keyboard.")) {
            key = key.substring("key.keyboard.".length());
        }

        if (key.length() == 1) {
            char character = key.charAt(0);
            if (character >= 'a' && character <= 'z') {
                return 65 + (character - 'a');
            }
            if (character >= '0' && character <= '9') {
                return 48 + (character - '0');
            }
        }
        if (key.length() <= 3 && key.startsWith("f")) {
            try {
                int number = Integer.parseInt(key.substring(1));
                if (number >= 1 && number <= 12) {
                    return 289 + number;
                }
            } catch (NumberFormatException ignored) {
                return -1;
            }
        }

        switch (key) {
            case "space":
                return 32;
            case "tab":
                return 258;
            case "enter":
                return 257;
            case "escape":
                return 256;
            case "left shift":
                return 340;
            case "left control":
                return 341;
            case "left alt":
                return 342;
            default:
                return -1;
        }
    }
}
