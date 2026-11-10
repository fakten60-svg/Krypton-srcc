package com.krypton.clean.hud;

import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;

/**
 * Armor and durability element.
 *
 * Confidence: inferred
 */
public final class ArmorElement extends HudElement {
    public ArmorElement() {
        super(HudElementType.ARMOR, 140.0f, 44.0f);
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
        ItemStack[] armor = player.getArmorItems();
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        float rowY = y() + 4.0f;
        for (int i = 0; i < Math.min(4, armor.length); i++) {
            ItemStack stack = armor[i];
            String label = stack.isEmpty() ? "-" : compact(stack.getItemName());
            GuiRenderer.text(context, data.theme(), label, x() + 5.0f, rowY, 0.65f, data.theme().text);
            if (!stack.isEmpty() && stack.isDamaged() && stack.getMaxDamage() > 0) {
                float progress = 1.0f - (float) stack.getDamage() / stack.getMaxDamage();
                context.draw2DRect(x() + width() - 46.0f, rowY + 3.0f, 40.0f, 2.0f, data.theme().panelAlt);
                context.draw2DRect(x() + width() - 46.0f, rowY + 3.0f, 40.0f * progress, 2.0f, data.theme().success);
            }
            rowY += 9.0f;
        }
    }

    private String compact(String name) {
        return name == null ? "-" : name.replace("minecraft:", "");
    }
}
