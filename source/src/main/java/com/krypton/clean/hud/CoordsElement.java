package com.krypton.clean.hud;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;

/**
 * Coordinate and dimension element.
 *
 * Confidence: inferred
 */
public final class CoordsElement extends HudElement {
    public CoordsElement() {
        super(HudElementType.COORDS, 160.0f, 30.0f);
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
        String coords = String.format("XYZ %.1f %.1f %.1f", player.getX(), player.getY(), player.getZ());
        GuiRenderer.text(context, data.theme(), coords, x() + 5.0f, y() + 4.0f, 0.7f, data.theme().text);
        String nether = String.format("Nether %.1f %.1f", player.getX() / 8.0, player.getZ() / 8.0);
        GuiRenderer.text(context, data.theme(), nether, x() + 5.0f, y() + 17.0f, 0.62f, data.theme().muted);
    }
}
