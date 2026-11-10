package com.krypton.clean.modules.donut;

import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Krypton module: Auto Spawner Sell
 * Original native class: dev.krypton.5l
 * Category: Donut
 * Confidence: inferred
 */
public final class AutoSpawnerSell extends Module {
    private final ItemSetting keybind = new ItemSetting("Keybind", "minecraft:air");
    // How often it should start dropping items in minutes
    private final SliderSetting dropDelay = new SliderSetting("Drop Delay", 30.0, 0.0, 100.0, 1.0);
    // How many pages should it drop before selling
    private final SliderSetting pageAmount = new SliderSetting("Page Amount", 2.0, 0.0, 100.0, 1.0);
    // How often it should switch pages in seconds
    private final SliderSetting pageSwitchDelay = new SliderSetting("Page Switch Delay", 4.0, 0.0, 100.0, 1.0);
    private final SliderSetting keybind2 = new SliderSetting("Keybind", 1.0, 0.0, 100.0, 1.0);
    private final TextSetting keybind3 = new TextSetting("Keybind", "");
    // Minimum remaining delivery amount to accept an order (supports K/M/B, 0 = no filter)
    private final TextSetting minDeliveryLeft = new TextSetting("Min Delivery Left", "");
    // Automatically clear spawner when it reaches threshold
    private final BoolSetting autoClear = new BoolSetting("Auto Clear", false);
    // Clear spawner when fill percentage exceeds this value
    private final SliderSetting clearThreshold = new SliderSetting("Clear Threshold", 80.0, 0.0, 100.0, 1.0);
    // Move all matching items at once using vanilla shift-double-click pattern
    private final BoolSetting quickDeliver = new BoolSetting("Quick Deliver", false);

    private final Timer dropTimer = new Timer();
    private final Timer pageTimer = new Timer();
    private final Timer scanTimer = new Timer();
    private static final Pattern AMOUNT_PATTERN = Pattern.compile("(\\d[\\d,]*(?:\\.\\d+)?)\\s*([kKmMbBtT])?");
    private BlockPos spawner;
    private int phase;
    private int page;
    private long minDelivery;
    private boolean skipOrder;
    private String deliveryConfig = "";
    private boolean manualTrigger;

    public AutoSpawnerSell() {
        super("Auto Spawner Sell", "Automatically drops chosen items from spawner and sells them", Category.DONUT);
        registerSettings(keybind, dropDelay, pageAmount, pageSwitchDelay, keybind2, keybind3, minDeliveryLeft, autoClear, clearThreshold, quickDeliver);
    }

    @Override
    public void onEnable() {
        dropTimer.reset();
        pageTimer.reset();
        scanTimer.reset();
        phase = 0;
        page = 0;
        skipOrder = false;
        manualTrigger = false;
        minDelivery = parseAmount(minDeliveryLeft.get());
        deliveryConfig = minDeliveryLeft.get();
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        if (world == null || client.getPlayer() == null) {
            return;
        }
        if (!minDeliveryLeft.get().equals(deliveryConfig)) {
            deliveryConfig = minDeliveryLeft.get();
            minDelivery = parseAmount(deliveryConfig);
        }
        if (heldTrigger(client)) {
            manualTrigger = true;
        }
        if (scanTimer.hasElapsed(1000L)) {
            scanTimer.reset();
            spawner = findSpawner(world, client);
        }
        switch (phase) {
            case 0 -> {
                if (manualTrigger) {
                    manualTrigger = false;
                    phase = 1;
                } else if (autoClear.get() && inventoryFill(client) >= clearThreshold.get()) {
                    phase = 1;
                } else if (dropTimer.hasElapsed(Math.max(0L, (long) dropDelay.getInt() * 60_000L))) {
                    phase = 1;
                }
            }
            case 1 -> {
                if (spawner == null) {
                    spawner = findSpawner(world, client);
                }
                if (spawner == null) {
                    phase = 0;
                    dropTimer.reset();
                    return;
                }
                interact(client, spawner);
                page = 0;
                pageTimer.reset();
                phase = 2;
            }
            case 2 -> {
                int pages = Math.max(1, pageAmount.getInt());
                if (quickDeliver.get()) {
                    for (int index = 0; index < pages; index++) {
                        dropPage(client, index);
                    }
                    phase = 3;
                } else if (pageTimer.hasElapsed(Math.max(0L, (long) pageSwitchDelay.getInt() * 1000L))) {
                    pageTimer.reset();
                    dropPage(client, page);
                    page++;
                    if (page >= pages) {
                        phase = 3;
                    }
                }
            }
            case 3 -> {
                if (skipOrder) {
                    client.sendChat("\u00a7c[Krypton] \u00a7fDelivery order below minimum, skipping sell.");
                    skipOrder = false;
                } else {
                    sell(client);
                }
                phase = 0;
                page = 0;
                dropTimer.reset();
            }
            default -> phase = 0;
        }
    }

    @Override
    public void onKey(int key, boolean pressed) {
        if (!isEnabled() || !pressed) {
            return;
        }
        if (key == keybind2.getInt() || matchesKey(keybind3.get(), key)) {
            manualTrigger = true;
        }
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || event == null || event.getMessage() == null) {
            return;
        }
        String message = event.getMessage();
        String lower = message.toLowerCase(Locale.ROOT);
        if (lower.contains("deliver")) {
            long amount = lastAmount(message);
            if (amount >= 0L) {
                skipOrder = minDelivery > 0L && amount < minDelivery;
                if (skipOrder) {
                    MinecraftClient.getInstance().sendChat("\u00a7e[Krypton] \u00a77Delivery only " + amount + ", required " + minDelivery);
                }
            }
        }
        if (lower.contains("order complete") || lower.contains("delivery complete")) {
            skipOrder = false;
        }
    }

    @Override
    public void onDisable() {
        phase = 0;
        page = 0;
        spawner = null;
        skipOrder = false;
        manualTrigger = false;
    }

    private boolean heldTrigger(MinecraftClient client) {
        String trigger = normalize(keybind.get());
        return !trigger.isEmpty() && !trigger.equals("air") && client.getPlayer().getMainHandStack().is(trigger);
    }

    private static void interact(MinecraftClient client, BlockPos pos) {
        if (client.getPlayer() == null) {
            return;
        }
        client.setRotation(
                (float) Math.toDegrees(Math.atan2(pos.z() + 0.5 - client.getPlayer().getZ(), pos.x() + 0.5 - client.getPlayer().getX())) - 90.0f,
                (float) -Math.toDegrees(Math.atan2(pos.y() + 0.5 - (client.getPlayer().getY() + 1.62),
                        Math.hypot(pos.x() + 0.5 - client.getPlayer().getX(), pos.z() + 0.5 - client.getPlayer().getZ()))));
        InteractionManager.getInstance().useItemOnBlock(pos, client.getPlayer().getMainHandStack(), client.getPlayer().getSelectedSlot());
    }

    private static void dropPage(MinecraftClient client, int page) {
        PlayerInventory inventory = client.getPlayer().getInventory();
        InteractionManager interaction = InteractionManager.getInstance();
        int start = page * 9;
        for (int slot = start; slot < start + 9 && slot < inventory.getMain().size(); slot++) {
            ItemStack stack = inventory.getStack(slot);
            if (!stack.isEmpty()) {
                interaction.clickSlot(slot, 0, true);
            }
        }
    }

    private static void sell(MinecraftClient client) {
        client.sendCommand("sell");
        PlayerInventory inventory = client.getPlayer().getInventory();
        InteractionManager interaction = InteractionManager.getInstance();
        for (int slot = 0; slot < inventory.getMain().size() && slot < 36; slot++) {
            if (!inventory.getStack(slot).isEmpty()) {
                interaction.clickSlot(slot, 0, true);
            }
        }
    }

    private static double inventoryFill(MinecraftClient client) {
        PlayerInventory inventory = client.getPlayer().getInventory();
        if (inventory.getMain().isEmpty()) {
            return 0.0;
        }
        int used = 0;
        for (ItemStack stack : inventory.getMain()) {
            if (!stack.isEmpty()) {
                used++;
            }
        }
        return used * 100.0 / inventory.getMain().size();
    }

    private static BlockPos findSpawner(World world, MinecraftClient client) {
        BlockPos origin = client.getPlayer().getBlockPos();
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;
        for (int dx = -6; dx <= 6; dx++) {
            for (int dy = -5; dy <= 5; dy++) {
                for (int dz = -6; dz <= 6; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    if (!world.getBlockState(pos).getBlock().getPath().equals("spawner")) {
                        continue;
                    }
                    double distance = pos.squaredDistanceTo(origin);
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        best = pos;
                    }
                }
            }
        }
        return best;
    }

    private static long lastAmount(String message) {
        Matcher matcher = AMOUNT_PATTERN.matcher(message);
        long result = -1L;
        while (matcher.find()) {
            String suffix = matcher.group(2) == null ? "" : matcher.group(2);
            result = parseAmount(matcher.group(1) + suffix);
        }
        return result;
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
        } else if (suffix == 't') {
            multiplier = 1_000_000_000_000L;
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

    private static String normalize(String input) {
        if (input == null) {
            return "";
        }
        String value = input.trim().toLowerCase(Locale.ROOT);
        int colon = value.indexOf(':');
        return colon >= 0 ? value.substring(colon + 1) : value;
    }
}
