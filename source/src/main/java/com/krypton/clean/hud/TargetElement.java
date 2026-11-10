package com.krypton.clean.hud;

import com.krypton.clean.game.Entity;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TargetManager;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.util.ColorUtil;

import java.awt.Color;

/**
 * Target information element.
 *
 * Confidence: inferred
 */
public final class TargetElement extends HudElement {
    public TargetElement() {
        super(HudElementType.TARGET, 150.0f, 34.0f);
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        LivingEntity target = resolveTarget(data.client());
        if (target == null) {
            return;
        }
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        GuiRenderer.text(context, data.theme(), target.getName(), x() + 5.0f, y() + 4.0f, 0.8f, data.theme().text);
        double distance = data.client().getPlayer() == null ? 0.0 : target.distanceTo(data.client().getPlayer());
        String distanceText = String.format("%.1fm", distance);
        float distanceWidth = context.textWidth(distanceText, 0.7f);
        context.draw2DText(distanceText, x() + width() - distanceWidth - 5.0f, y() + 4.0f, data.theme().muted, 0.7f, true);
        float health = Math.max(0.0f, Math.min(1.0f, target.getHealthPercentage()));
        context.draw2DRect(x() + 5.0f, y() + 19.0f, width() - 10.0f, 5.0f, data.theme().panelAlt);
        context.draw2DRect(x() + 5.0f, y() + 19.0f, (width() - 10.0f) * health, 5.0f, ColorUtil.health(health));
        GuiRenderer.text(context, data.theme(), String.format("%.1f", target.getHealth()) + " HP",
                x() + 5.0f, y() + 26.0f, 0.65f, data.theme().muted);
    }

    private LivingEntity resolveTarget(MinecraftClient client) {
        Entity current = TargetManager.current();
        if (current instanceof LivingEntity living && living.isAlive()) {
            return living;
        }
        PlayerEntity player = client.getPlayer();
        if (player == null || client.getWorld() == null) {
            return null;
        }
        LivingEntity best = null;
        double bestDistance = 32.0 * 32.0;
        for (PlayerEntity candidate : client.getWorld().getPlayers()) {
            if (candidate == player || !candidate.isAlive()) {
                continue;
            }
            double distance = candidate.squaredDistanceTo(player);
            if (distance < bestDistance) {
                bestDistance = distance;
                best = candidate;
            }
        }
        return best;
    }
}
