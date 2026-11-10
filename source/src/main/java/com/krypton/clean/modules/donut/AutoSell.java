package com.krypton.clean.modules.donut;

import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Krypton module: Auto Sell
 * Original native class: dev.krypton.5I
 * Category: Donut
 * Confidence: inferred
 */
public final class AutoSell extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Default", "Default");
    private final ItemSetting item = new ItemSetting("Item", "minecraft:air");
    // Item types to sell — each tick delivers one type, cycling through all selected
    private final TextSetting items = new TextSetting("Items", "");
    // Move all matching items at once using vanilla shift-double-click pattern
    private final BoolSetting quickDeliver = new BoolSetting("Quick Deliver", false);
    // What should be delay in ticks
    private final SliderSetting delay = new SliderSetting("Delay", 2.0, 0.0, 100.0, 1.0);
    private final TextSetting whoToSell = new TextSetting("Who To Sell", "");

    private final List<String> itemQueue = new ArrayList<>();
    private final Timer menuTimer = new Timer();
    private String cachedItems = "";
    private String cachedItem = "";
    private int tickCounter;
    private int cycle;
    private boolean menuRequested;

    public AutoSell() {
        super("Auto Sell", "Automatically Sells Chosen Item", Category.DONUT);
        registerSettings(mode, item, items, quickDeliver, delay, whoToSell);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getWorld() == null || client.getPlayer() == null) {
            return;
        }
        refreshQueue();
        int interval = Math.max(1, delay.getInt());
        tickCounter++;
        if (tickCounter < interval) {
            return;
        }
        tickCounter = 0;
        deliver(client);
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || event == null) {
            return;
        }
        String message = event.getMessage() == null ? "" : event.getMessage().toLowerCase(Locale.ROOT);
        if (message.contains("sold") || message.contains("sell") || message.contains("delivered")) {
            menuRequested = false;
        }
    }

    @Override
    public void onDisable() {
        tickCounter = 0;
        cycle = 0;
        menuRequested = false;
        itemQueue.clear();
    }

    private void refreshQueue() {
        String config = items.get() + "|" + item.get();
        if (config.equals(cachedItems + "|" + cachedItem)) {
            return;
        }
        cachedItems = items.get();
        cachedItem = item.get();
        itemQueue.clear();
        String raw = items.get();
        if (raw != null) {
            for (String part : raw.split("[,;\\s]+")) {
                String path = normalize(part);
                if (!path.isEmpty() && !path.equals("air") && !itemQueue.contains(path)) {
                    itemQueue.add(path);
                }
            }
        }
        if (itemQueue.isEmpty()) {
            String path = normalize(item.get());
            if (!path.isEmpty() && !path.equals("air")) {
                itemQueue.add(path);
            }
        }
    }

    private void deliver(MinecraftClient client) {
        if (itemQueue.isEmpty()) {
            return;
        }
        if (!menuRequested && menuTimer.hasElapsed(1500L)) {
            String command = "sell";
            String target = whoToSell.get() == null ? "" : whoToSell.get().trim();
            if (!target.isEmpty()) {
                command += " " + target;
            }
            client.sendCommand(command);
            menuRequested = true;
            menuTimer.reset();
        }

        List<String> targets;
        if (quickDeliver.get()) {
            targets = new ArrayList<>(itemQueue);
        } else {
            targets = List.of(itemQueue.get(Math.floorMod(cycle++, itemQueue.size())));
        }

        PlayerInventory inventory = client.getPlayer().getInventory();
        InteractionManager interaction = InteractionManager.getInstance();
        for (String path : targets) {
            List<Integer> slots = matchingSlots(inventory, path);
            for (int slot : slots) {
                interaction.clickSlot(slot, 0, quickDeliver.get());
            }
        }
    }

    private static List<Integer> matchingSlots(PlayerInventory inventory, String path) {
        List<Integer> slots = new ArrayList<>();
        List<ItemStack> main = inventory.getMain();
        for (int slot = 0; slot < main.size(); slot++) {
            ItemStack stack = main.get(slot);
            if (!stack.isEmpty() && stack.is(path)) {
                slots.add(slot);
            }
        }
        return slots;
    }

    private static String normalize(String input) {
        if (input == null) {
            return "";
        }
        String value = input.trim().toLowerCase(Locale.ROOT);
        int colon = value.indexOf(':');
        if (colon >= 0) {
            value = value.substring(colon + 1);
        }
        return value;
    }
}
