package com.krypton.clean.modules.basefinding;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Krypton module: Tunnel Base Finder
 * Original native class: dev.krypton.5_
 * Category: BaseFinding
 * Confidence: inferred
 */
public final class TunnelBaseFinder extends Module {
    private final TextSetting storageBlocks = new TextSetting("Storage Blocks", "");
    private final SliderSetting minimumStorage = new SliderSetting("Minimum Storage", 100.0, 0.0, 100.0, 1.0);
    private final BoolSetting spawners = new BoolSetting("Spawners", false);
    private final BoolSetting autoTotemBuy = new BoolSetting("Auto Totem Buy", false);
    private final SliderSetting totemSlot = new SliderSetting("Totem Slot", 8.0, 0.0, 100.0, 1.0);
    // Automatically repairs pickaxe.
    private final BoolSetting autoMend = new BoolSetting("Auto Mend", false);
    private final SliderSetting xpBottleSlot = new SliderSetting("XP Bottle Slot", 9.0, 0.0, 100.0, 1.0);
    private final BoolSetting discordNotification = new BoolSetting("Discord Notification", false);
    private final TextSetting webhook = new TextSetting("Webhook", "");
    private final BoolSetting totemCheck = new BoolSetting("Totem Check", false);
    // Automatically sells everything except hotbar.
    private final BoolSetting autoSell = new BoolSetting("Auto Sell", false);
    private final SliderSetting totemCheckTime = new SliderSetting("Totem Check Time", 20.0, 0.0, 100.0, 1.0);
    private final TextSetting setting12 = new TextSetting("", "");

    private static final Set<String> DEFAULT_STORAGE = Set.of(
            "chest", "trapped_chest", "barrel", "shulker_box", "hopper", "dispenser", "dropper",
            "furnace", "blast_furnace", "smoker", "ender_chest");

    private final Map<BlockPos, String> containers = new LinkedHashMap<>();
    private final List<BlockPos> spawnerPositions = new ArrayList<>();
    private final Map<String, Long> announced = new HashMap<>();
    private final Timer scanTimer = new Timer();
    private final Timer totemTimer = new Timer();
    private final Timer buyTimer = new Timer();
    private final Timer sellTimer = new Timer();
    private final Timer mendTimer = new Timer();
    private int storedCapacity;
    private int previousSlot = -1;
    private boolean mendPending;

    public TunnelBaseFinder() {
        super("Tunnel Base Finder", "Finds bases digging tunnel", Category.BASE_FINDING);
        registerSettings(storageBlocks, minimumStorage, spawners, autoTotemBuy, totemSlot, autoMend, xpBottleSlot, discordNotification, webhook, totemCheck, autoSell, totemCheckTime, setting12);
    }

    @Override
    public void onEnable() {
        scanTimer.reset();
        totemTimer.reset();
        buyTimer.reset();
        sellTimer.reset();
        mendTimer.reset();
        containers.clear();
        spawnerPositions.clear();
        announced.clear();
        storedCapacity = 0;
        previousSlot = -1;
        mendPending = false;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        PlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            return;
        }
        if (scanTimer.hasElapsed(2000L)) {
            scanTimer.reset();
            scanArea(world, player);
            reportFind(client, player);
        }
        handleMend(client, player);
        handleTotem(client, player);
        handleSell(client);
    }

    @Override
    public void onBlockBreak(BlockPos pos) {
        if (!isEnabled() || pos == null) {
            return;
        }
        String kind = containers.remove(pos);
        if (kind != null) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.getPlayer() != null) {
                client.sendChat("\u00a7e[Krypton] \u00a77Tunnel find: " + kind + " at "
                        + pos.x() + ", " + pos.y() + ", " + pos.z());
            }
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || context == null) {
            return;
        }
        for (Map.Entry<BlockPos, String> entry : containers.entrySet()) {
            BlockPos pos = entry.getKey();
            Color color = storageColor(entry.getValue());
            Box box = new Box(pos.x(), pos.y(), pos.z(), pos.x() + 1.0, pos.y() + 1.0, pos.z() + 1.0);
            context.drawBox(box, color, new Color(color.getRed(), color.getGreen(), color.getBlue(), 55), true, true);
        }
        for (BlockPos pos : spawnerPositions) {
            Box box = new Box(pos.x(), pos.y(), pos.z(), pos.x() + 1.0, pos.y() + 1.0, pos.z() + 1.0);
            context.drawBox(box, new Color(255, 90, 90), new Color(255, 90, 90, 55), true, true);
        }
    }

    @Override
    public void onWorldLeave() {
        containers.clear();
        spawnerPositions.clear();
        announced.clear();
        storedCapacity = 0;
    }

    @Override
    public void onDisable() {
        containers.clear();
        spawnerPositions.clear();
        announced.clear();
        storedCapacity = 0;
        mendPending = false;
    }

    private void scanArea(World world, PlayerEntity player) {
        containers.clear();
        spawnerPositions.clear();
        storedCapacity = 0;
        Set<String> storage = storagePaths();
        BlockPos origin = player.getBlockPos();
        int radius = 12;
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -10; dy <= 10; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos pos = origin.add(dx, dy, dz);
                    String path = world.getBlockState(pos).getBlock().getPath();
                    if (storage.contains(path)) {
                        containers.put(pos, path);
                        storedCapacity += capacity(path);
                    } else if (spawners.get() && path.equals("spawner")) {
                        spawnerPositions.add(pos);
                    }
                }
            }
        }
    }

    private void reportFind(MinecraftClient client, PlayerEntity player) {
        int threshold = Math.max(0, minimumStorage.getInt());
        if (storedCapacity >= threshold && storedCapacity > 0) {
            String key = "storage:" + Math.floorDiv(player.getBlockPos().x(), 16) + ":" + Math.floorDiv(player.getBlockPos().z(), 16);
            if (canAnnounce(key, 60_000L)) {
                client.sendChat("\u00a7e[Krypton] \u00a77Tunnel base find: " + containers.size()
                        + " containers (" + storedCapacity + " slots) near "
                        + player.getBlockPos().x() + ", " + player.getBlockPos().y() + ", " + player.getBlockPos().z());
            }
        }
        for (BlockPos pos : spawnerPositions) {
            String key = "spawner:" + pos.x() + ":" + pos.y() + ":" + pos.z();
            if (canAnnounce(key, 60_000L)) {
                client.sendChat("\u00a7c[Krypton] \u00a7fSpawner found at " + pos.x() + ", " + pos.y() + ", " + pos.z());
            }
        }
    }

    private boolean canAnnounce(String key, long cooldown) {
        long now = System.currentTimeMillis();
        Long last = announced.get(key);
        if (last != null && now - last < cooldown) {
            return false;
        }
        announced.put(key, now);
        return true;
    }

    private void handleMend(MinecraftClient client, PlayerEntity player) {
        if (!autoMend.get()) {
            return;
        }
        if (mendPending) {
            if (previousSlot >= 0) {
                player.setSelectedSlot(previousSlot);
                previousSlot = -1;
            }
            mendPending = false;
            return;
        }
        ItemStack held = player.getMainHandStack();
        if (held.isEmpty() || !held.isPickaxe() || !held.isDamageable()) {
            return;
        }
        if (held.getDamage() < held.getMaxDamage() * 0.8) {
            return;
        }
        if (!mendTimer.hasElapsed(2500L)) {
            return;
        }
        mendTimer.reset();
        PlayerInventory inventory = player.getInventory();
        int slot = MathUtil.clamp(xpBottleSlot.getInt() - 1, 0, 8);
        if (!inventory.getStack(slot).is("experience_bottle")) {
            slot = inventory.findHotbarSlot("experience_bottle");
        }
        if (slot < 0) {
            return;
        }
        previousSlot = player.getSelectedSlot();
        player.setSelectedSlot(slot);
        InteractionManager.getInstance().useItem(inventory.getStack(slot), slot);
        mendPending = true;
    }

    private void handleTotem(MinecraftClient client, PlayerEntity player) {
        if (totemCheck.get() && totemTimer.hasElapsed(Math.max(1L, (long) totemCheckTime.getInt() * 1000L))) {
            totemTimer.reset();
            if (!player.getOffHandStack().isTotem()) {
                int slot = MathUtil.clamp(totemSlot.getInt() - 1, 0, 8);
                if (player.getInventory().getStack(slot).isTotem()) {
                    player.setSelectedSlot(slot);
                } else {
                    client.sendChat("\u00a7e[Krypton] \u00a77Totem check: no totem in slot " + (slot + 1));
                }
            }
        }
        if (autoTotemBuy.get() && buyTimer.hasElapsed(60_000L)) {
            if (!player.getInventory().hasItem("totem_of_undying") && !player.getOffHandStack().isTotem()) {
                buyTimer.reset();
                client.sendCommand("ah buy totem");
            }
        }
    }

    private void handleSell(MinecraftClient client) {
        if (!autoSell.get() || !sellTimer.hasElapsed(200L)) {
            return;
        }
        sellTimer.reset();
        PlayerInventory inventory = client.getPlayer().getInventory();
        int free = 0;
        for (int slot = 9; slot < inventory.getMain().size(); slot++) {
            if (inventory.getStack(slot).isEmpty()) {
                free++;
            }
        }
        if (free <= 2) {
            client.sendCommand("sell");
        }
    }

    private Set<String> storagePaths() {
        Set<String> result = new HashSet<>(DEFAULT_STORAGE);
        String raw = storageBlocks.get();
        if (raw != null) {
            for (String part : raw.split("[,;\\s]+")) {
                String path = normalize(part);
                if (!path.isEmpty()) {
                    result.add(path);
                }
            }
        }
        return result;
    }

    private static int capacity(String path) {
        return switch (path) {
            case "hopper" -> 5;
            case "dispenser", "dropper" -> 9;
            case "furnace", "blast_furnace", "smoker" -> 3;
            default -> 27;
        };
    }

    private static Color storageColor(String path) {
        return switch (path) {
            case "ender_chest" -> new Color(120, 80, 210);
            case "shulker_box" -> new Color(190, 110, 210);
            case "barrel" -> new Color(190, 150, 90);
            case "hopper" -> new Color(90, 90, 100);
            case "furnace", "blast_furnace", "smoker" -> new Color(150, 150, 150);
            default -> new Color(220, 185, 110);
        };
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
