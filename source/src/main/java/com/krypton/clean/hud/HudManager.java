package com.krypton.clean.hud;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.gui.Theme;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * HUD element manager and editor state.
 *
 * Confidence: inferred
 */
public final class HudManager {
    private final List<HudElement> elements = new ArrayList<>();
    private final Theme theme;
    private boolean editing;
    private HudElement selected;

    public HudManager() {
        this(new Theme());
    }

    public HudManager(Theme theme) {
        this.theme = theme == null ? new Theme() : theme;
        elements.add(new WatermarkElement());
        elements.add(new ModuleListElement());
        elements.add(new TargetElement());
        elements.add(new InventoryElement());
        elements.add(new ArmorElement());
        elements.add(new PotionElement());
        elements.add(new CoordsElement());
        elements.add(new RadarElement());
        elements.add(new NotificationElement());
        elements.add(new KeybindElement());
    }

    public List<HudElement> elements() {
        return elements;
    }

    public Theme theme() {
        return theme;
    }

    public void add(HudElement element) {
        if (element != null) {
            elements.add(element);
        }
    }

    public HudElement element(HudElementType type) {
        for (HudElement element : elements) {
            if (element.type() == type) {
                return element;
            }
        }
        return null;
    }

    public boolean isEditing() {
        return editing;
    }

    public void setEditing(boolean editing) {
        this.editing = editing;
        if (!editing) {
            selected = null;
        }
    }

    public void toggleEditing() {
        setEditing(!editing);
    }

    public void render(RenderContext context, MinecraftClient client, List<Module> modules, float tickDelta) {
        HudContext data = new HudContext(client, modules, theme, tickDelta);
        if (editing) {
            context.draw2DRect(0.0f, 0.0f, context.screenWidth(), 16.0f, new Color(0, 0, 0, 160));
            GuiRenderer.text(context, theme, "HUD EDITOR - drag elements, right-click to close",
                    6.0f, 4.0f, 0.75f, theme.text);
        }
        for (HudElement element : elements) {
            if (!element.visible()) {
                continue;
            }
            element.render(context, data);
            if (editing) {
                context.draw2DOutline(element.x() - 1.0f, element.y() - 1.0f,
                        element.width() + 2.0f, element.height() + 2.0f,
                        element == selected ? theme.enabled : theme.border, 1.0f);
            }
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!editing) {
            return false;
        }
        if (mouseY <= 16.0f && button == 1) {
            setEditing(false);
            return true;
        }
        for (int i = elements.size() - 1; i >= 0; i--) {
            HudElement element = elements.get(i);
            if (element.visible() && element.mouseClicked(mouseX, mouseY, button)) {
                selected = element;
                return true;
            }
        }
        return false;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        if (editing) {
            for (HudElement element : elements) {
                element.mouseDragged(mouseX, mouseY);
            }
        }
    }

    public void mouseReleased() {
        for (HudElement element : elements) {
            element.mouseReleased();
        }
    }

    public void pushNotification(String text, int severity) {
        HudElement element = element(HudElementType.NOTIFICATIONS);
        if (element instanceof NotificationElement notifications) {
            notifications.push(text, severity);
        }
    }

    public void clearNotifications() {
        HudElement element = element(HudElementType.NOTIFICATIONS);
        if (element instanceof NotificationElement notifications) {
            notifications.clear();
        }
    }
}
