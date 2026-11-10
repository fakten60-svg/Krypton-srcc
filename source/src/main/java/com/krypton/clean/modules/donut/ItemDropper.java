package com.krypton.clean.modules.donut;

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

/**
 * Krypton module: Item Dropper
 * Original native class: dev.krypton.5O
 * Category: Donut
 * Confidence: inferred
 */
public final class ItemDropper extends Module {
    private final ModeSetting from = new ModeSetting("From", "Default", "Default");
    private final ModeSetting dropMode = new ModeSetting("Drop Mode", "Default", "Default");
    private final ItemSetting keybind = new ItemSetting("Keybind", "minecraft:air");
    // How long to wait after a batch is dropped, in minutes
    private final SliderSetting batchDelay = new SliderSetting("Batch Delay", 30.0, 0.0, 100.0, 1.0);
    // How many pages should it drop before waiting
    private final SliderSetting pageAmount = new SliderSetting("Page Amount", 2.0, 0.0, 100.0, 1.0);
    // How often it should switch pages in ticks
    private final SliderSetting pageSwitchDelay = new SliderSetting("Page Switch Delay", 40.0, 0.0, 100.0, 1.0);

    private final Timer batchTimer = new Timer();
    private final Timer manualTimer = new Timer();
    private boolean dropping;
    private int page;
    private int pageTicks;

    public ItemDropper() {
        super("Item Dropper", "Automatically drops chosen items from spawner", Category.DONUT);
        registerSettings(from, dropMode, keybind, batchDelay, pageAmount, pageSwitchDelay);
    }

    @Override
    public void onEnable() {
        batchTimer.reset();
        manualTimer.reset();
        dropping = false;
        page = 0;
        pageTicks = 0;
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
        if (!dropping) {
            boolean manual = heldTrigger(client) && manualTimer.hasElapsed(1500L);
            boolean timed = batchTimer.hasElapsed(Math.max(0L, (long) batchDelay.getInt() * 60_000L));
            if (!manual && !timed) {
                return;
            }
            if (manual) {
                manualTimer.reset();
            }
            BlockPos spawner = findSpawner(world, client);
            if (spawner == null) {
                batchTimer.reset();
                return;
            }
            interact(client, spawner);
            dropping = true;
            page = 0;
            pageTicks = 0;
            return;
        }

        pageTicks++;
        if (pageTicks < Math.max(1, pageSwitchDelay.getInt())) {
            return;
        }
        pageTicks = 0;
        dropPage(client, page);
        page++;
        if (page >= Math.max(1, pageAmount.getInt())) {
            dropping = false;
            page = 0;
            batchTimer.reset();
        }
    }

    @Override
    public void onWorldLeave() {
        dropping = false;
        page = 0;
        pageTicks = 0;
        batchTimer.reset();
    }

    @Override
    public void onDisable() {
        dropping = false;
        page = 0;
        pageTicks = 0;
    }

    private boolean heldTrigger(MinecraftClient client) {
        String trigger = normalize(keybind.get());
        return !trigger.isEmpty() && !trigger.equals("air") && client.getPlayer().getMainHandStack().is(trigger);
    }

    private void dropPage(MinecraftClient client, int pageIndex) {
        PlayerInventory inventory = client.getPlayer().getInventory();
        InteractionManager interaction = InteractionManager.getInstance();
        boolean shift = !dropMode.get().equalsIgnoreCase("single");
        boolean inventorySource = from.get().toLowerCase(Locale.ROOT).contains("inventory");
        int start = inventorySource ? 0 : pageIndex * 9;
        int end = inventorySource ? Math.min(36, inventory.getMain().size()) : Math.min(start + 9, inventory.getMain().size());
        for (int slot = start; slot < end; slot++) {
            ItemStack stack = inventory.getStack(slot);
            if (!stack.isEmpty()) {
                interaction.clickSlot(slot, 0, shift);
            }
        }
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

    private static String normalize(String input) {
        if (input == null) {
            return "";
        }
        String value = input.trim().toLowerCase(Locale.ROOT);
        int colon = value.indexOf(':');
        return colon >= 0 ? value.substring(colon + 1) : value;
    }
}
