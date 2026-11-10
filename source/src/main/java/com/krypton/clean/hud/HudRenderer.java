package com.krypton.clean.hud;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;

import java.awt.Color;
import java.util.List;

/**
 * Clean HUD facade. Delegates to the recovered element manager so the old
 * single-renderer API stays available.
 *
 * Confidence: inferred
 */
public final class HudRenderer {
    private final HudManager manager = new HudManager();
    private boolean watermark = true;
    private Color color = new Color(151, 71, 255, 255);

    public void render(RenderContext context, List<Module> modules) {
        if (context == null) {
            return;
        }
        manager.theme().accent = color;
        manager.theme().enabled = color;
        HudElement watermarkElement = manager.element(HudElementType.WATERMARK);
        if (watermarkElement != null) {
            watermarkElement.setVisible(watermark);
        }
        manager.render(context, MinecraftClient.getInstance(), modules, 1.0f);
    }

    public HudManager manager() {
        return manager;
    }

    public boolean isEditing() {
        return manager.isEditing();
    }

    public void setEditing(boolean editing) {
        manager.setEditing(editing);
    }

    public boolean isWatermark() {
        return watermark;
    }

    public void setWatermark(boolean watermark) {
        this.watermark = watermark;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color == null ? new Color(151, 71, 255, 255) : color;
    }
}
