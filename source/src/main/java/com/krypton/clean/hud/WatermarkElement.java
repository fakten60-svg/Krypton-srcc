package com.krypton.clean.hud;

import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;

/**
 * Krypton watermark element.
 *
 * Confidence: inferred
 */
public final class WatermarkElement extends HudElement {
    public WatermarkElement() {
        super(HudElementType.WATERMARK, 92.0f, 18.0f);
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        context.draw2DRect(x(), y(), 2.0f, height(), data.theme().accent);
        GuiRenderer.text(context, data.theme(), "KRYPTON", x() + 7.0f, y() + 5.0f, 0.9f, data.theme().text);
        GuiRenderer.text(context, data.theme(), "1.0.0", x() + 58.0f, y() + 6.0f, 0.65f, data.theme().muted);
    }
}
