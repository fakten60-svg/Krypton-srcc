package com.krypton.clean.hud;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;

import java.awt.Color;

/**
 * Local radar element.
 *
 * Confidence: inferred
 */
public final class RadarElement extends HudElement {
    public RadarElement() {
        super(HudElementType.RADAR, 82.0f, 82.0f);
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        MinecraftClient client = data.client();
        PlayerEntity player = client.getPlayer();
        if (player == null || client.getWorld() == null) {
            return;
        }
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        float centerX = x() + width() / 2.0f;
        float centerY = y() + height() / 2.0f;
        float radius = Math.min(width(), height()) / 2.0f - 4.0f;
        context.draw2DOutline(centerX - radius, centerY - radius, radius * 2.0f, radius * 2.0f, data.theme().border, 1.0f);
        context.draw2DRect(centerX - 1.0f, centerY - 1.0f, 2.0f, 2.0f, data.theme().enabled);
        float yaw = (float) Math.toRadians(player.getYaw());
        for (PlayerEntity other : client.getWorld().getPlayers()) {
            if (other == player || !other.isAlive()) {
                continue;
            }
            double dx = other.getX() - player.getX();
            double dz = other.getZ() - player.getZ();
            if (dx * dx + dz * dz > 64.0 * 64.0) {
                continue;
            }
            float rotatedX = (float) (dx * Math.cos(-yaw) - dz * Math.sin(-yaw));
            float rotatedZ = (float) (dx * Math.sin(-yaw) + dz * Math.cos(-yaw));
            float dotX = centerX + rotatedX * (radius / 64.0f);
            float dotY = centerY + rotatedZ * (radius / 64.0f);
            Color dot = other.isFriend() ? data.theme().success : data.theme().danger;
            context.draw2DRect(dotX - 1.0f, dotY - 1.0f, 2.0f, 2.0f, dot);
        }
    }
}
