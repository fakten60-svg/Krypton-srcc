package com.krypton.clean.modules.combat;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Inv Totem
 * Original native class: dev.krypton.5q
 * Category: Combat
 * Confidence: inferred
 *
 * Moves a totem from the inventory to the offhand, optionally keeps a totem in
 * a preferred hotbar slot and can briefly open a marker inventory screen while
 * doing the swap.
 */
public final class AutoInvTotem extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    private final SliderSetting keybind = new SliderSetting("Keybind", 0.0, 0.0, 100.0, 1.0);
    // Puts a totem in your hotbar as well, if enabled (Setting below will work if this is enabled)
    private final BoolSetting hotbar = new BoolSetting("Hotbar", false);
    // Your preferred totem slot
    private final SliderSetting totemSlot = new SliderSetting("Totem Slot", 1.0, 0.0, 100.0, 1.0);
    // Switches to totem slot when going inside the inventory
    private final BoolSetting autoSwitch = new BoolSetting("Auto Switch", false);
    // Puts the totem in the slot, regardless if its space is taken up by something else
    private final BoolSetting forceTotem = new BoolSetting("Force Totem", false);
    // Automatically opens and closes the inventory for you
    private final BoolSetting autoOpen = new BoolSetting("Auto Open", false);
    private final SliderSetting stayOpenFor = new SliderSetting("Stay Open For", 0.0, 0.0, 100.0, 1.0);

    private static final Object INVENTORY_SCREEN = new Object();

    private final Timer actionTimer = new Timer();
    private final Timer openTimer = new Timer();
    private boolean opened;

    public AutoInvTotem() {
        super("Auto Inv Totem", "Automatically equips a totem in your offhand and main hand if empty", Category.COMBAT);
        registerSettings(mode, keybind, hotbar, totemSlot, autoSwitch, forceTotem, autoOpen, stayOpenFor);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null || !activationAllowed(client)) {
            return;
        }

        if (autoSwitch.get() && client.getCurrentScreen() != null) {
            selectTotemSlot(player);
        }

        if (!actionTimer.hasElapsed(250L)) {
            return;
        }

        boolean changed = false;
        if (modeAllowsOffhand()) {
            changed |= equipOffhand(player);
        }
        if (modeAllowsMainhand() && player.getMainHandStack().isEmpty()) {
            changed |= equipMainhand(player);
        }
        if (hotbar.get()) {
            changed |= equipHotbar(player);
        }

        if (autoOpen.get() && changed && !opened) {
            client.setCurrentScreen(INVENTORY_SCREEN);
            openTimer.reset();
            opened = true;
        }
        if (opened && openTimer.hasElapsed(stayOpenMillis())) {
            client.closeScreen();
            opened = false;
        }
        actionTimer.reset();
    }

    @Override
    public void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (opened && client.getCurrentScreen() == INVENTORY_SCREEN) {
            client.closeScreen();
        }
        opened = false;
        actionTimer.reset();
        openTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        onDisable();
    }

    private boolean equipOffhand(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        if (player.getOffHandStack().isTotem()) {
            return false;
        }
        int source = inventory.findSlot("totem_of_undying");
        if (source < 0) {
            return false;
        }
        ItemStack totem = inventory.getStack(source);
        ItemStack previous = player.getOffHandStack();
        inventory.setStack(source, previous == null ? ItemStack.EMPTY : previous);
        player.setOffHandStack(totem);
        return true;
    }

    private boolean equipMainhand(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int source = inventory.findSlot("totem_of_undying");
        if (source < 0) {
            return false;
        }
        ItemStack totem = inventory.getStack(source);
        inventory.setStack(source, ItemStack.EMPTY);
        player.setMainHandStack(totem);
        return true;
    }

    private boolean equipHotbar(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int slot = preferredSlot();
        ItemStack current = inventory.getStack(slot);
        if (current.isTotem()) {
            return false;
        }
        if (!forceTotem.get() && !current.isEmpty()) {
            return false;
        }
        int source = inventory.findSlot("totem_of_undying");
        if (source < 0 || source == slot) {
            return false;
        }
        ItemStack totem = inventory.getStack(source);
        inventory.setStack(slot, totem);
        inventory.setStack(source, current);
        return true;
    }

    private void selectTotemSlot(PlayerEntity player) {
        PlayerInventory inventory = player.getInventory();
        int slot = preferredSlot();
        if (inventory.getStack(slot).isTotem()) {
            player.setSelectedSlot(slot);
            return;
        }
        int found = inventory.findHotbarSlot("totem_of_undying");
        if (found >= 0) {
            player.setSelectedSlot(found);
        }
    }

    private boolean modeAllowsOffhand() {
        String value = mode.get().toLowerCase();
        return !value.contains("hotbar") || value.contains("both");
    }

    private boolean modeAllowsMainhand() {
        String value = mode.get().toLowerCase();
        return !value.contains("offhand") && !value.contains("hotbar");
    }

    private int preferredSlot() {
        return MathUtil.clamp((int) Math.round(totemSlot.get()) - 1, 0, 8);
    }

    private boolean activationAllowed(MinecraftClient client) {
        int code = keybind.getInt();
        return code <= 0 || client.isKeyDown(code);
    }

    private long stayOpenMillis() {
        return Math.max(50L, (long) (stayOpenFor.get() * 50.0));
    }
}
