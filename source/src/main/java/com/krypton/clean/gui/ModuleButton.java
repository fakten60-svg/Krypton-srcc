package com.krypton.clean.gui;

import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.Setting;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * ClickGUI row for one recovered Krypton module.
 *
 * Confidence: inferred
 */
public final class ModuleButton {
    private final Module module;
    private final List<SettingWidget> widgets = new ArrayList<>();
    private float x;
    private float y;
    private float width = 180.0f;
    private float rowHeight = 18.0f;
    private boolean expanded;

    public ModuleButton(Module module) {
        this.module = module;
        for (Setting setting : module.getSettings()) {
            widgets.add(new SettingWidget(setting));
        }
    }

    public Module module() {
        return module;
    }

    public boolean expanded() {
        return expanded;
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }

    public void setBounds(float x, float y, float width) {
        this.x = x;
        this.y = y;
        this.width = width;
        layoutWidgets();
    }

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float width() {
        return width;
    }

    public float height() {
        return rowHeight + (expanded ? visibleWidgets().size() * 16.0f : 0.0f);
    }

    public void render(RenderContext context, Theme theme, double mouseX, double mouseY) {
        layoutWidgets();
        boolean hovered = GuiRenderer.hovered(mouseX, mouseY, x, y, width, rowHeight);
        Color background = module.isEnabled()
                ? (hovered ? theme.accentDark : theme.panelAlt)
                : (hovered ? theme.panelAlt : theme.panel);
        context.draw2DRect(x, y, width, rowHeight, background);
        if (module.isEnabled()) {
            context.draw2DRect(x, y, 2.0f, rowHeight, theme.enabled);
        }
        GuiRenderer.text(context, theme, module.name, x + 6.0f, y + 4.5f, 0.8f,
                module.isEnabled() ? theme.text : theme.muted);
        if (!module.getSettings().isEmpty()) {
            GuiRenderer.text(context, theme, expanded ? "-" : "+", x + width - 12.0f, y + 4.5f, 0.8f, theme.muted);
        }
        if (expanded) {
            float widgetY = y + rowHeight;
            for (SettingWidget widget : visibleWidgets()) {
                widget.setBounds(x + 2.0f, widgetY, width - 4.0f);
                widget.render(context, theme, mouseX, mouseY);
                widgetY += 16.0f;
            }
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!GuiRenderer.hovered(mouseX, mouseY, x, y, width, rowHeight)) {
            if (expanded) {
                for (SettingWidget widget : visibleWidgets()) {
                    if (widget.mouseClicked(mouseX, mouseY, button)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (button == 1) {
            expanded = !expanded;
        } else if (button == 0) {
            module.setEnabled(!module.isEnabled());
        }
        return true;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        if (expanded) {
            for (SettingWidget widget : visibleWidgets()) {
                widget.mouseDragged(mouseX, mouseY);
            }
        }
    }

    public void mouseReleased() {
        for (SettingWidget widget : widgets) {
            widget.mouseReleased();
        }
    }

    public boolean mouseScrolled(double amount) {
        if (!expanded) {
            return false;
        }
        for (SettingWidget widget : visibleWidgets()) {
            if (widget.mouseScrolled(amount)) {
                return true;
            }
        }
        return false;
    }

    public boolean keyPressed(int keyCode) {
        for (SettingWidget widget : visibleWidgets()) {
            if (widget.keyPressed(keyCode)) {
                return true;
            }
        }
        return false;
    }

    public boolean charTyped(char character) {
        for (SettingWidget widget : visibleWidgets()) {
            if (widget.charTyped(character)) {
                return true;
            }
        }
        return false;
    }

    private List<SettingWidget> visibleWidgets() {
        List<SettingWidget> visible = new ArrayList<>();
        for (SettingWidget widget : widgets) {
            if (widget.setting().isVisible()) {
                visible.add(widget);
            }
        }
        return visible;
    }

    private void layoutWidgets() {
        float widgetY = y + rowHeight;
        for (SettingWidget widget : visibleWidgets()) {
            widget.setBounds(x + 2.0f, widgetY, width - 4.0f);
            widgetY += 16.0f;
        }
    }
}
