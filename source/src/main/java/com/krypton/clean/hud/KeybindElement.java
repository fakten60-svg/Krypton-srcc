package com.krypton.clean.hud;

import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.KeybindSetting;
import com.krypton.clean.settings.Setting;
import com.krypton.clean.settings.TextSetting;

import java.util.ArrayList;
import java.util.List;

/**
 * Module keybind list element.
 *
 * Confidence: inferred
 */
public final class KeybindElement extends HudElement {
    public KeybindElement() {
        super(HudElementType.KEYBINDS, 150.0f, 20.0f);
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        List<String> lines = new ArrayList<>();
        for (Module module : data.modules()) {
            if (!module.isEnabled()) {
                continue;
            }
            String bind = firstBind(module);
            if (!bind.isEmpty() && !bind.equalsIgnoreCase("Unbound")) {
                lines.add(module.name + "  " + bind);
            }
            if (lines.size() >= 10) {
                break;
            }
        }
        if (lines.isEmpty()) {
            return;
        }
        setSize(150.0f, 4.0f + lines.size() * 10.0f);
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        float rowY = y() + 3.0f;
        for (String line : lines) {
            GuiRenderer.text(context, data.theme(), line, x() + 5.0f, rowY, 0.62f, data.theme().text);
            rowY += 10.0f;
        }
    }

    private String firstBind(Module module) {
        for (Setting setting : module.getSettings()) {
            if (!setting.label.equalsIgnoreCase("Keybind")) {
                continue;
            }
            if (setting instanceof KeybindSetting keybind) {
                return keybind.get();
            }
            if (setting instanceof TextSetting text) {
                return text.get();
            }
        }
        return "";
    }
}
