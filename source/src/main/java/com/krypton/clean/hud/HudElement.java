package com.krypton.clean.hud;

import com.krypton.clean.render.RenderContext;

/**
 * Base class for a draggable HUD element.
 *
 * Confidence: inferred
 */
public abstract class HudElement {
    private final HudElementType type;
    private float x;
    private float y;
    private float width;
    private float height;
    private boolean visible = true;
    private boolean dragging;
    private float dragOffsetX;
    private float dragOffsetY;

    protected HudElement(HudElementType type, float width, float height) {
        this.type = type;
        this.width = width;
        this.height = height;
        this.x = type.getDefaultX();
        this.y = type.getDefaultY();
    }

    public HudElementType type() {
        return type;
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
        return height;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void setSize(float width, float height) {
        this.width = Math.max(16.0f, width);
        this.height = Math.max(10.0f, height);
    }

    public boolean visible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean dragging() {
        return dragging;
    }

    public boolean hovered(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0 || !hovered(mouseX, mouseY)) {
            return false;
        }
        dragging = true;
        dragOffsetX = (float) mouseX - x;
        dragOffsetY = (float) mouseY - y;
        return true;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        if (dragging) {
            x = (float) mouseX - dragOffsetX;
            y = (float) mouseY - dragOffsetY;
        }
    }

    public void mouseReleased() {
        dragging = false;
    }

    public abstract void render(RenderContext context, HudContext data);
}
