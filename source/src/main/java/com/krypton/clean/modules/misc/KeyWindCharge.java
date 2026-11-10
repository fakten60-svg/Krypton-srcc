package com.krypton.clean.modules.misc;

import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Key Wind Charge
 * Original native class: dev.krypton.6N
 * Category: Misc
 * Confidence: inferred
 */
public final class KeyWindCharge extends Module {
    private final KeybindSetting activateKey = new KeybindSetting("Activate Key", "Unbound");
    private final SliderSetting useDelay = new SliderSetting("Use Delay", 0.0, 0.0, 100.0, 1.0);
    private final BoolSetting switchBack = new BoolSetting("Switch Back", false);
    // Delay after using Wind Charge before switching back.
    private final SliderSetting switchDelay = new SliderSetting("Switch Delay", 0.0, 0.0, 100.0, 1.0);
    // Prevents Switching to another slot when Using Wind Charges.
    private final BoolSetting silentSwitch = new BoolSetting("Silent Switch", false);

    private final Timer useTimer = new Timer();
    private final Timer restoreTimer = new Timer();
    private boolean wasDown;
    private boolean pendingUse;
    private boolean pendingRestore;
    private int previousSlot = -1;
    private int chargeSlot = -1;
    private int lastChargeSlot = -1;

    public KeyWindCharge() {
        super("Key Wind Charge", "Uses Wind Charge when you press the assigned key.", Category.MISC);
        registerSettings(activateKey, useDelay, switchBack, switchDelay, silentSwitch);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.getPlayer();
        if (player == null) {
            wasDown = false;
            return;
        }

        boolean down = isActivationDown(client, activateKey.get());
        if (down && !wasDown && !pendingUse && !pendingRestore) {
            arm(player);
        }
        wasDown = down;

        if (pendingUse && useTimer.hasElapsed(useDelayMilliseconds())) {
            useCharge(player);
        }
        if (pendingRestore && restoreTimer.hasElapsed(switchMilliseconds())) {
            restoreSlot(player);
        }
    }

    @Override
    public void onDisable() {
        resetState(true);
    }

    @Override
    public void onWorldLeave() {
        resetState(true);
    }

    public int getLastChargeSlot() {
        return lastChargeSlot;
    }

    public boolean isUsePending() {
        return pendingUse || pendingRestore;
    }

    private void arm(PlayerEntity player) {
        int slot = findWindCharge(player);
        if (slot < 0) {
            return;
        }
        chargeSlot = slot;
        lastChargeSlot = slot;
        previousSlot = player.getSelectedSlot();
        if (!silentSwitch.get() && slot < 9) {
            player.setSelectedSlot(slot);
        }
        pendingUse = true;
        useTimer.reset();
    }

    private void useCharge(PlayerEntity player) {
        pendingUse = false;
        ItemStack stack = player.getInventory().getStack(chargeSlot);
        if (stack == null || !stack.is("wind_charge")) {
            previousSlot = -1;
            chargeSlot = -1;
            return;
        }
        InteractionManager.getInstance().useItem(stack, chargeSlot);
        if (switchBack.get()) {
            pendingRestore = true;
            restoreTimer.reset();
        } else {
            previousSlot = -1;
        }
    }

    private void restoreSlot(PlayerEntity player) {
        pendingRestore = false;
        if (previousSlot >= 0 && previousSlot < 9) {
            player.setSelectedSlot(previousSlot);
        }
        previousSlot = -1;
        chargeSlot = -1;
    }

    private void resetState(boolean restoreSelection) {
        if (restoreSelection && pendingRestore && previousSlot >= 0) {
            PlayerEntity player = MinecraftClient.getInstance().getPlayer();
            if (player != null && previousSlot < 9) {
                player.setSelectedSlot(previousSlot);
            }
        }
        wasDown = false;
        pendingUse = false;
        pendingRestore = false;
        previousSlot = -1;
        chargeSlot = -1;
    }

    private int findWindCharge(PlayerEntity player) {
        int hotbar = player.getInventory().findHotbarSlot("wind_charge");
        if (hotbar >= 0) {
            return hotbar;
        }
        return player.getInventory().findSlot("wind_charge");
    }

    private long useDelayMilliseconds() {
        return Math.max(0L, (long) useDelay.get());
    }

    private long switchMilliseconds() {
        return Math.max(0L, (long) switchDelay.get());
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
