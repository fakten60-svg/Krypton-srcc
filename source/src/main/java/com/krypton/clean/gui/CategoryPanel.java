package com.krypton.clean.gui;

import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Category panel in the recovered Krypton ClickGUI.
 *
 * Confidence: inferred
 */
public final class CategoryPanel {
    private final Category category;
    private final List<ModuleButton> buttons = new ArrayList<>();
    private float x;
    private float y;
    private float width = 200.0f;
    private float headerHeight = 22.0f;
    private float scroll;
    private String search = "";

    public CategoryPanel(Category category, List<Module> modules) {
        this.category = category;
        for (Module module : modules) {
            if (module.category == category) {
                buttons.add(new ModuleButton(module));
            }
        }
    }

    public Category category() {
        return category;
    }

    public void setBounds(float x, float y, float width) {
        this.x = x;
        this.y = y;
        this.width = width;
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

    public float headerHeight() {
        return headerHeight;
    }

    public void setSearch(String search) {
        this.search = search == null ? "" : search;
        this.scroll = 0.0f;
    }

    public List<ModuleButton> visibleButtons() {
        List<ModuleButton> visible = new ArrayList<>();
        String query = search.toLowerCase(Locale.ROOT);
        for (ModuleButton button : buttons) {
            Module module = button.module();
            if (query.isEmpty()
                    || module.name.toLowerCase(Locale.ROOT).contains(query)
                    || module.description.toLowerCase(Locale.ROOT).contains(query)) {
                visible.add(button);
            }
        }
        return visible;
    }

    public float contentHeight() {
        float height = 0.0f;
        for (ModuleButton button : visibleButtons()) {
            height += button.height();
        }
        return height;
    }

    public float height() {
        return headerHeight + Math.max(40.0f, contentHeight() - scroll);
    }

    public void render(RenderContext context, Theme theme, double mouseX, double mouseY) {
        layoutButtons();
        GuiRenderer.panel(context, theme, x, y, width, height());
        GuiRenderer.header(context, theme, x, y, width, headerHeight);
        GuiRenderer.text(context, theme, category.getDisplayName().toUpperCase(Locale.ROOT),
                x + 7.0f, y + 7.0f, 0.85f, theme.text);
        if (contentHeight() > height() - headerHeight) {
            float progress = scroll / Math.max(1.0f, contentHeight() - (height() - headerHeight));
            GuiRenderer.scrollbar(context, theme, x + width - 3.0f, y + headerHeight, 2.0f,
                    height() - headerHeight, progress);
        }
        for (ModuleButton button : visibleButtons()) {
            button.render(context, theme, mouseX, mouseY);
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX < x || mouseX > x + width || mouseY < y || mouseY > y + height()) {
            return false;
        }
        if (mouseY <= y + headerHeight) {
            return true;
        }
        layoutButtons();
        for (ModuleButton moduleButton : visibleButtons()) {
            if (moduleButton.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return true;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        for (ModuleButton button : visibleButtons()) {
            button.mouseDragged(mouseX, mouseY);
        }
    }

    public void mouseReleased() {
        for (ModuleButton button : buttons) {
            button.mouseReleased();
        }
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (mouseX < x || mouseX > x + width || mouseY < y || mouseY > y + height()) {
            return false;
        }
        float max = Math.max(0.0f, contentHeight() - (height() - headerHeight));
        scroll = Math.max(0.0f, Math.min(max, scroll - (float) amount * 18.0f));
        return true;
    }

    public boolean keyPressed(int keyCode) {
        for (ModuleButton button : visibleButtons()) {
            if (button.keyPressed(keyCode)) {
                return true;
            }
        }
        return false;
    }

    public boolean charTyped(char character) {
        for (ModuleButton button : visibleButtons()) {
            if (button.charTyped(character)) {
                return true;
            }
        }
        return false;
    }

    public void setScroll(float scroll) {
        this.scroll = Math.max(0.0f, scroll);
    }

    private void layoutButtons() {
        float buttonY = y + headerHeight - scroll;
        for (ModuleButton button : visibleButtons()) {
            button.setBounds(x + 1.0f, buttonY, width - 2.0f);
            buttonY += button.height();
        }
    }
}
