package com.krypton.clean.hud;

import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Enabled-module array list.
 *
 * Confidence: inferred
 */
public final class ModuleListElement extends HudElement {
    public ModuleListElement() {
        super(HudElementType.MODULE_LIST, 120.0f, 20.0f);
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        List<Module> enabled = new ArrayList<>();
        for (Module module : data.modules()) {
            if (module.isEnabled()) {
                enabled.add(module);
            }
        }
        enabled.sort(Comparator.comparing(module -> module.name));
        setSize(120.0f, 6.0f + enabled.size() * 10.0f);
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        float rowY = y() + 3.0f;
        for (Module module : enabled) {
            context.draw2DRect(x() + 3.0f, rowY + 3.0f, 2.0f, 4.0f, data.theme().accent);
            GuiRenderer.text(context, data.theme(), module.name, x() + 8.0f, rowY, 0.7f, data.theme().text);
            rowY += 10.0f;
        }
    }
}
