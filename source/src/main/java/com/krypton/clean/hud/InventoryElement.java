package com.krypton.clean.hud;

import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;

import java.util.List;

/**
 * Hotbar inventory element.
 *
 * Confidence: inferred
 */
public final class InventoryElement extends HudElement {
    public InventoryElement() {
        super(HudElementType.INVENTORY, 190.0f, 26.0f);
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        MinecraftClient client = data.client();
        PlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        List<ItemStack> hotbar = player.getInventory().getHotbar();
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        float slotWidth = (width() - 6.0f) / 9.0f;
        for (int i = 0; i < Math.min(9, hotbar.size()); i++) {
            ItemStack stack = hotbar.get(i);
            float slotX = x() + 3.0f + i * slotWidth;
            boolean selected = i == player.getSelectedSlot();
            context.draw2DRect(slotX, y() + 3.0f, slotWidth - 1.0f, height() - 6.0f,
                    selected ? data.theme().accentDark : data.theme().panelAlt);
            String label = stack.isEmpty() ? "" : compact(stack.getItemName());
            GuiRenderer.centeredText(context, data.theme(), label, slotX, y() + 5.0f,
                    slotWidth - 1.0f, 8.0f, 0.55f, data.theme().text);
            if (!stack.isEmpty() && stack.getCount() > 1) {
                String count = String.valueOf(stack.getCount());
                float countWidth = context.textWidth(count, 0.55f);
                context.draw2DText(count, slotX + slotWidth - countWidth - 3.0f, y() + height() - 10.0f,
                        data.theme().muted, 0.55f, true);
            }
            if (stack.isDamaged() && stack.getMaxDamage() > 0) {
                float progress = 1.0f - (float) stack.getDamage() / stack.getMaxDamage();
                context.draw2DRect(slotX + 1.0f, y() + height() - 3.0f, (slotWidth - 3.0f) * progress, 1.0f,
                        data.theme().success);
            }
        }
    }

    private String compact(String name) {
        if (name == null || name.isEmpty()) {
            return "";
        }
        String cleaned = name.replace("minecraft:", "");
        return cleaned.length() > 4 ? cleaned.substring(0, 3) : cleaned;
    }
}
