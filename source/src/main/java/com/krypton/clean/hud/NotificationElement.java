package com.krypton.clean.hud;

import com.krypton.clean.gui.GuiRenderer;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.util.ColorUtil;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/**
 * Toggle/notification feed element.
 *
 * Confidence: inferred
 */
public final class NotificationElement extends HudElement {
    private static final int MAX_NOTICES = 6;
    private final Deque<Notice> notices = new ArrayDeque<>();

    public NotificationElement() {
        super(HudElementType.NOTIFICATIONS, 170.0f, 20.0f);
    }

    public void push(String text, int severity) {
        notices.addLast(new Notice(text, System.currentTimeMillis(), severity));
        while (notices.size() > MAX_NOTICES) {
            notices.removeFirst();
        }
    }

    public void clear() {
        notices.clear();
    }

    @Override
    public void render(RenderContext context, HudContext data) {
        if (!visible()) {
            return;
        }
        long now = System.currentTimeMillis();
        Iterator<Notice> iterator = notices.iterator();
        while (iterator.hasNext()) {
            if (now - iterator.next().createdAt > 4000L) {
                iterator.remove();
            }
        }
        if (notices.isEmpty()) {
            return;
        }
        setSize(170.0f, 4.0f + notices.size() * 11.0f);
        GuiRenderer.panel(context, data.theme(), x(), y(), width(), height());
        float rowY = y() + 3.0f;
        for (Notice notice : notices) {
            float alpha = Math.max(0.0f, 1.0f - (now - notice.createdAt) / 4000.0f);
            Color textColor = ColorUtil.multiplyAlpha(data.theme().text, alpha);
            context.draw2DRect(x() + 3.0f, rowY + 3.0f, 2.0f, 4.0f,
                    notice.severity > 1 ? data.theme().danger : data.theme().accent);
            GuiRenderer.text(context, data.theme(), notice.text, x() + 8.0f, rowY, 0.65f, textColor);
            rowY += 11.0f;
        }
    }

    private record Notice(String text, long createdAt, int severity) {
    }
}
