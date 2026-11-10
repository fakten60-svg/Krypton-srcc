package com.krypton.clean.gui;

import com.krypton.clean.util.ColorUtil;

import java.awt.Color;

/**
 * Clean visual theme for the recovered Krypton ClickGUI.
 *
 * Confidence: inferred
 */
public final class Theme {
    public Color accent = new Color(151, 71, 255, 255);
    public Color accentDark = new Color(103, 45, 186, 255);
    public Color background = new Color(14, 14, 18, 235);
    public Color panel = new Color(24, 24, 30, 245);
    public Color panelAlt = new Color(31, 31, 39, 245);
    public Color header = new Color(38, 38, 48, 255);
    public Color text = new Color(236, 236, 245, 255);
    public Color muted = new Color(148, 148, 164, 255);
    public Color enabled = new Color(151, 71, 255, 255);
    public Color disabled = new Color(82, 82, 94, 255);
    public Color danger = new Color(235, 78, 96, 255);
    public Color success = new Color(86, 214, 132, 255);
    public Color border = new Color(58, 58, 72, 255);
    public float scale = 1.0f;
    public float corner = 4.0f;
    public float rowHeight = 18.0f;

    public Color alpha(Color color, float factor) {
        return ColorUtil.multiplyAlpha(color, factor);
    }

    public Color blend(Color from, Color to, float delta) {
        return ColorUtil.lerp(from, to, delta);
    }

    public Color state(boolean active) {
        return active ? enabled : disabled;
    }
}
