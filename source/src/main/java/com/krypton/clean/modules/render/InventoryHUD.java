package com.krypton.clean.modules.render;

import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.PlayerInventory;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.Arrays;
import java.util.Locale;

/**
 * Krypton module: Inventory HUD
 * Original native class: dev.krypton.6m
 * Category: Render
 *
 * Confidence: inferred
 *
 * The clean API has no item icon renderer, so slots show a compact item tag,
 * stack count and durability bar. The snapshot is refreshed on a timer rather
 * than rebuilding it for every frame.
 */
public final class InventoryHUD extends Module {
    private static final int SLOT_COUNT = 36;
    private static final long REFRESH_INTERVAL_MS = 100L;

    // Accent color for this HUD only
    private final TextSetting accentColor = new TextSetting("Accent Color", "");
    // Size of the inventory slots
    private final SliderSetting scale = new SliderSetting("Scale", 1.25, 0.0, 100.0, 1.0);
    // Also show the hotbar as a fourth row
    private final BoolSetting hotbar = new BoolSetting("Hotbar", false);
    private final TextSetting inventoryPosition = new TextSetting("Inventory Position", "");

    private final ItemStack[] slots = new ItemStack[SLOT_COUNT];
    private final Timer refreshTimer = new Timer();
    private int selectedSlot;
    private float displayScale = 1.25f;

    public InventoryHUD() {
        super("Inventory HUD", "Shows inventory slots with stack counts and durability", Category.RENDER);
        registerSettings(accentColor, scale, hotbar, inventoryPosition);
        Arrays.fill(slots, ItemStack.EMPTY);
    }

    @Override
    public void onEnable() {
        Arrays.fill(slots, ItemStack.EMPTY);
        selectedSlot = 0;
        displayScale = MathUtil.clamp(scale.getFloat(), 0.5f, 3.0f);
        refreshTimer.reset();
        refresh();
    }

    @Override
    public void onDisable() {
        Arrays.fill(slots, ItemStack.EMPTY);
        selectedSlot = 0;
    }

    @Override
    public void onWorldLeave() {
        Arrays.fill(slots, ItemStack.EMPTY);
        selectedSlot = 0;
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        displayScale = MathUtil.clamp(scale.getFloat(), 0.5f, 3.0f);
        if (refreshTimer.hasElapsed(REFRESH_INTERVAL_MS)) {
            refreshTimer.reset();
            refresh();
        }
    }

    private void refresh() {
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null) {
            selectedSlot = 0;
            return;
        }
        PlayerInventory inventory = player.getInventory();
        for (int i = 0; i < SLOT_COUNT; i++) {
            slots[i] = inventory.getStack(i);
        }
        selectedSlot = MathUtil.clamp(inventory.getSelectedSlot(), 0, 8);
    }

    @Override
    public void onRender2D(RenderContext context) {
        if (!isEnabled() || context == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getOptions().isHideGui() || client.getPlayer() == null) {
            return;
        }
        float slotSize = MathUtil.clamp(16.0f * displayScale, 12.0f, 40.0f);
        float gap = 1.0f;
        float padding = 5.0f;
        float titleHeight = 15.0f;
        int rows = hotbar.get() ? 4 : 3;
        float gridWidth = 9.0f * slotSize + 8.0f * gap;
        float width = gridWidth + padding * 2.0f;
        float height = titleHeight + rows * slotSize + (rows - 1) * gap + padding * 2.0f;
        float[] pos = position(context, width, height);
        float x = pos[0];
        float y = pos[1];
        Color accent = parseColor(accentColor.get(), new Color(0, 205, 255));
        context.draw2DRect(x, y, width, height, new Color(8, 10, 15, 190));
        context.draw2DRect(x, y, 2.5f, height, accent);
        context.draw2DOutline(x, y, width, height, new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 80), 1.0f);
        context.draw2DText("Inventory", x + padding + 2.0f, y + 4.0f, accent, 0.9f, true);

        for (int row = 0; row < rows; row++) {
            boolean hotbarRow = row == 3;
            for (int column = 0; column < 9; column++) {
                int index = hotbarRow ? column : 9 + row * 9 + column;
                float slotX = x + padding + column * (slotSize + gap);
                float slotY = y + titleHeight + padding + row * (slotSize + gap);
                boolean selected = hotbarRow && column == selectedSlot;
                drawSlot(context, slots[index], slotX, slotY, slotSize, accent, selected);
            }
        }
    }

    private void drawSlot(RenderContext context, ItemStack stack, float x, float y, float size,
                          Color accent, boolean selected) {
        Color background = selected ? new Color(28, 38, 48, 220) : new Color(18, 20, 26, 185);
        context.draw2DRect(x, y, size, size, background);
        context.draw2DOutline(x, y, size, size,
                new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), selected ? 220 : 55), 1.0f);
        if (stack == null || stack.isEmpty()) {
            return;
        }
        String label = itemLabel(stack);
        float labelScale = size >= 22.0f ? 0.85f : 0.70f;
        float labelWidth = context.textWidth(label, labelScale);
        context.draw2DText(label, x + (size - labelWidth) * 0.5f, y + size * 0.5f - 4.0f,
                new Color(235, 238, 245), labelScale, true);
        if (stack.getCount() > 1) {
            String count = Integer.toString(stack.getCount());
            float countWidth = context.textWidth(count, 0.7f);
            context.draw2DText(count, x + size - countWidth - 2.0f, y + size - 9.0f,
                    new Color(255, 255, 255), 0.7f, true);
        }
        if (stack.isDamageable() && stack.getDamage() > 0) {
            float fraction = 1.0f - stack.getDamage() / (float) Math.max(1, stack.getMaxDamage());
            fraction = MathUtil.clamp(fraction, 0.0f, 1.0f);
            float barWidth = size - 4.0f;
            context.draw2DRect(x + 2.0f, y + size - 3.0f, barWidth, 2.0f, new Color(0, 0, 0, 170));
            context.draw2DRect(x + 2.0f, y + size - 3.0f, barWidth * fraction, 2.0f,
                    ColorUtil.health(fraction));
        }
    }

    private String itemLabel(ItemStack stack) {
        String path = stack.getItemName();
        String[] parts = path.split("_");
        StringBuilder result = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty() || result.length() >= 3) {
                continue;
            }
            result.append(Character.toUpperCase(part.charAt(0)));
        }
        if (result.length() == 0) {
            result.append("?");
        }
        return result.toString();
    }

    private float[] position(RenderContext context, float width, float height) {
        float x = context.screenWidth() - width - 10.0f;
        float y = context.screenHeight() - height - 10.0f;
        String value = inventoryPosition.get();
        if (value != null && !value.isBlank()) {
            String text = value.trim();
            if (text.contains(",") || text.matches("[-+]?\\d+(\\.\\d+)?\\s+[-+]?\\d+(\\.\\d+)?")) {
                String[] parts = text.split("[,;\\s]+");
                if (parts.length >= 2) {
                    try {
                        x = Float.parseFloat(parts[0]);
                        y = Float.parseFloat(parts[1]);
                        if (x < 0.0f) {
                            x = context.screenWidth() + x - width;
                        }
                        if (y < 0.0f) {
                            y = context.screenHeight() + y - height;
                        }
                    } catch (NumberFormatException ignored) {
                        // Keep the default bottom-right anchor.
                    }
                }
            } else {
                String anchor = text.toLowerCase(Locale.ROOT);
                boolean right = anchor.contains("right");
                boolean bottom = anchor.contains("bottom");
                boolean centerX = !right && !anchor.contains("left");
                boolean centerY = !bottom && !anchor.contains("top");
                x = right ? context.screenWidth() - width - 10.0f
                        : centerX ? (context.screenWidth() - width) * 0.5f : 10.0f;
                y = bottom ? context.screenHeight() - height - 10.0f
                        : centerY ? (context.screenHeight() - height) * 0.5f : 10.0f;
            }
        }
        x = MathUtil.clamp(x, 2.0f, Math.max(2.0f, context.screenWidth() - width - 2.0f));
        y = MathUtil.clamp(y, 2.0f, Math.max(2.0f, context.screenHeight() - height - 2.0f));
        return new float[]{x, y};
    }

    private Color parseColor(String value, Color fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        String text = value.trim();
        String lower = text.toLowerCase(Locale.ROOT);
        if (lower.equals("red")) {
            return new Color(255, 75, 75);
        }
        if (lower.equals("green")) {
            return new Color(75, 255, 120);
        }
        if (lower.equals("blue")) {
            return new Color(85, 140, 255);
        }
        if (lower.equals("yellow")) {
            return new Color(255, 220, 70);
        }
        if (lower.equals("aqua") || lower.equals("cyan")) {
            return new Color(0, 205, 255);
        }
        if (lower.equals("white")) {
            return Color.WHITE;
        }
        if (text.startsWith("#")) {
            text = text.substring(1);
        } else if (lower.startsWith("0x")) {
            text = text.substring(2);
        }
        try {
            if (text.contains(",")) {
                String[] parts = text.split("[,;\\s]+");
                if (parts.length >= 3) {
                    int r = Integer.parseInt(parts[0].trim());
                    int g = Integer.parseInt(parts[1].trim());
                    int b = Integer.parseInt(parts[2].trim());
                    int a = parts.length >= 4 ? Integer.parseInt(parts[3].trim()) : 255;
                    return new Color(MathUtil.clamp(r, 0, 255), MathUtil.clamp(g, 0, 255),
                            MathUtil.clamp(b, 0, 255), MathUtil.clamp(a, 0, 255));
                }
            }
            return Color.decode("#" + text);
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
