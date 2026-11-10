package com.krypton.clean.hud;

import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;

/**
 * Potion/status element.
 *
 * Confidence: inferred
 */
public final class PotionElement extends HudElement {
    public PotionElement() {
        super(HudElementType.POTIONS, 130.0f, 30.0f);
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
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        String status;
        if (player.isUsingItem()) {
            ItemStack active = player.getActiveItem();
            status = "Using " + (active == null || active.isEmpty() ? "item" : active.getItemName());
        } else if (player.getAbsorption() > 0.0f) {
            status = "Absorption " + String.format("%.1f", player.getAbsorption());
        } else {
            status = "No active effects";
        }
        GuiRenderer.text(context, data.theme(), status, x() + 5.0f, y() + 4.0f, 0.65f, data.theme().text);
        float health = Math.max(0.0f, Math.min(1.0f, player.getHealthPercentage()));
        context.draw2DRect(x() + 5.0f, y() + 18.0f, width() - 10.0f, 4.0f, data.theme().panelAlt);
        context.draw2DRect(x() + 5.0f, y() + 18.0f, (width() - 10.0f) * health, 4.0f, data.theme().enabled);
    }
}
