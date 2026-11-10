package com.krypton.clean.gui;

import com.krypton.clean.render.RenderContext;

import java.awt.Color;

/**
 * Small 2D drawing helper shared by the clean ClickGUI widgets.
 *
 * Confidence: inferred
 */
public final class GuiRenderer {
    private GuiRenderer() {
    }

    public static void panel(RenderContext context, Theme theme, float x, float y, float width, float height) {
        context.draw2DRect(x, y, width, height, theme.panel);
        context.draw2DOutline(x, y, width, height, theme.border, 1.0f);
    }

    public static void header(RenderContext context, Theme theme, float x, float y, float width, float height) {
        context.draw2DRect(x, y, width, height, theme.header);
        context.draw2DLine(x, y + height, x + width, y + height, theme.border, 1.0f);
    }

    public static void text(RenderContext context, Theme theme, String value, float x, float y, float scale, Color color) {
        context.draw2DText(value, x, y, color, scale, true);
    }

    public static void shadowText(RenderContext context, Theme theme, String value, float x, float y, float scale) {
        context.draw2DText(value, x, y, Color.BLACK, scale, false);
        context.draw2DText(value, x - 1.0f, y - 1.0f, theme.text, scale, false);
    }

    public static void centeredText(RenderContext context, Theme theme, String value, float x, float y, float width, float height, float scale, Color color) {
        float textWidth = context.textWidth(value, scale);
        context.draw2DText(value, x + (width - textWidth) / 2.0f, y + (height - 8.0f * scale) / 2.0f, color, scale, true);
    }

    public static void toggle(RenderContext context, Theme theme, float x, float y, float width, float height, boolean enabled) {
        context.draw2DRect(x, y, width, height, enabled ? theme.enabled : theme.disabled);
        float knob = height - 4.0f;
        float knobX = enabled ? x + width - knob - 2.0f : x + 2.0f;
        context.draw2DRect(knobX, y + 2.0f, knob, knob, theme.text);
    }

    public static void bar(RenderContext context, Theme theme, float x, float y, float width, float height, float progress, Color fill) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        context.draw2DRect(x, y, width, height, theme.panelAlt);
        context.draw2DRect(x, y, width * clamped, height, fill);
        context.draw2DOutline(x, y, width, height, theme.border, 1.0f);
    }

    public static void scrollbar(RenderContext context, Theme theme, float x, float y, float width, float height, float progress) {
        context.draw2DRect(x, y, width, height, theme.panelAlt);
        float thumb = Math.max(12.0f, height * 0.25f);
        float thumbY = y + (height - thumb) * Math.max(0.0f, Math.min(1.0f, progress));
        context.draw2DRect(x, thumbY, width, thumb, theme.accent);
    }

    public static boolean hovered(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}
