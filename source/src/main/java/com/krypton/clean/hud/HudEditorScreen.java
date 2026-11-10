package com.krypton.clean.hud;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;

import java.util.List;

/**
 * Recovered HUD editor screen model.
 *
 * Confidence: inferred
 */
public final class HudEditorScreen {
    private final HudManager manager;

    public HudEditorScreen(HudManager manager) {
        this.manager = manager == null ? new HudManager() : manager;
    }

    public HudManager manager() {
        return manager;
    }

    public boolean isOpen() {
        return manager.isEditing();
    }

    public void open() {
        manager.setEditing(true);
    }

    public void close() {
        manager.setEditing(false);
    }

    public void toggle() {
        manager.toggleEditing();
    }

    public void render(RenderContext context, MinecraftClient client, List<Module> modules, float tickDelta) {
        manager.render(context, client, modules, tickDelta);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return manager.mouseClicked(mouseX, mouseY, button);
    }

    public void mouseDragged(double mouseX, double mouseY) {
        manager.mouseDragged(mouseX, mouseY);
    }

    public void mouseReleased() {
        manager.mouseReleased();
    }
}
