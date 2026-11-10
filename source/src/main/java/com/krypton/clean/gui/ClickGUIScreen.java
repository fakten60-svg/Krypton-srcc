package com.krypton.clean.gui;

import com.krypton.clean.modules.Category;
import com.krypton.clean.render.RenderContext;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Recovered Krypton ClickGUI screen model.
 *
 * The original screen was a Fabric Screen with native-backed widgets. This is a
 * clean, compileable reproduction of its layout and interaction surface.
 *
 * Confidence: inferred
 */
public final class ClickGUIScreen {
    private final ClickGUI gui;
    private final Theme theme;
    private final Map<Category, CategoryPanel> panels = new EnumMap<>(Category.class);
    private float windowX;
    private float windowY;
    private float windowWidth;
    private float windowHeight;
    private boolean searchFocused;
    private String search = "";
    private int selectedTab;

    public ClickGUIScreen(ClickGUI gui, Theme theme) {
        this.gui = gui;
        this.theme = theme == null ? new Theme() : theme;
        for (Category category : Category.values()) {
            panels.put(category, new CategoryPanel(category, gui.getModules()));
        }
    }

    public ClickGUI gui() {
        return gui;
    }

    public Theme theme() {
        return theme;
    }

    public boolean isOpen() {
        return gui.isOpen();
    }

    public void open() {
        if (!gui.isOpen()) {
            gui.toggle();
        }
    }

    public void close() {
        if (gui.isOpen()) {
            gui.toggle();
        }
    }

    public void toggle() {
        gui.toggle();
        searchFocused = false;
    }

    public void render(RenderContext context) {
        if (!gui.isOpen()) {
            return;
        }
        int screenWidth = context.screenWidth();
        int screenHeight = context.screenHeight();
        context.draw2DRect(0.0f, 0.0f, screenWidth, screenHeight, new Color(0, 0, 0, 120));

        windowWidth = Math.min(600.0f, screenWidth - 60.0f);
        windowHeight = Math.min(420.0f, screenHeight - 60.0f);
        windowX = (screenWidth - windowWidth) / 2.0f;
        windowY = (screenHeight - windowHeight) / 2.0f;

        GuiRenderer.panel(context, theme, windowX, windowY, windowWidth, windowHeight);
        GuiRenderer.header(context, theme, windowX, windowY, windowWidth, 26.0f);
        GuiRenderer.text(context, theme, "KRYPTON", windowX + 9.0f, windowY + 8.0f, 1.0f, theme.accent);
        GuiRenderer.text(context, theme, "1.0.0", windowX + 62.0f, windowY + 10.0f, 0.7f, theme.muted);
        GuiRenderer.text(context, theme, "right-click module = settings", windowX + windowWidth - 170.0f,
                windowY + 10.0f, 0.65f, theme.muted);

        float searchX = windowX + 8.0f;
        float searchY = windowY + 32.0f;
        float searchWidth = windowWidth - 16.0f;
        context.draw2DRect(searchX, searchY, searchWidth, 18.0f, theme.panelAlt);
        context.draw2DOutline(searchX, searchY, searchWidth, 18.0f,
                searchFocused ? theme.accent : theme.border, 1.0f);
        GuiRenderer.text(context, theme, search.isEmpty() && !searchFocused ? "Search modules..." : search,
                searchX + 5.0f, searchY + 5.0f, 0.75f, search.isEmpty() ? theme.muted : theme.text);
        if (searchFocused && (System.currentTimeMillis() / 500L) % 2L == 0L) {
            float cursorX = searchX + 5.0f + context.textWidth(search, 0.75f);
            context.draw2DRect(cursorX, searchY + 3.0f, 1.0f, 12.0f, theme.text);
        }

        float tabX = windowX + 8.0f;
        float tabY = windowY + 56.0f;
        float tabWidth = Math.max(58.0f, (windowWidth - 16.0f) / Category.values().length);
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            Category category = categories[i];
            boolean active = category == gui.getCategory();
            Color background = active ? theme.accent : (i == selectedTab ? theme.panelAlt : theme.panel);
            context.draw2DRect(tabX, tabY, tabWidth - 2.0f, 16.0f, background);
            GuiRenderer.centeredText(context, theme, category.getDisplayName(), tabX, tabY,
                    tabWidth - 2.0f, 16.0f, 0.68f, active ? theme.text : theme.muted);
            tabX += tabWidth;
        }

        CategoryPanel panel = panels.get(gui.getCategory());
        if (panel != null) {
            panel.setBounds(windowX + 8.0f, windowY + 78.0f, windowWidth - 16.0f);
            panel.setSearch(search);
            panel.render(context, theme, mouseX, mouseY);
        }
    }

    private double mouseX;
    private double mouseY;

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!gui.isOpen()) {
            return false;
        }
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        if (mouseX < windowX || mouseX > windowX + windowWidth || mouseY < windowY || mouseY > windowY + windowHeight) {
            if (button == 0) {
                close();
                return true;
            }
            return false;
        }
        if (GuiRenderer.hovered(mouseX, mouseY, windowX + 8.0f, windowY + 32.0f, windowWidth - 16.0f, 18.0f)) {
            searchFocused = true;
            return true;
        }
        searchFocused = false;
        float tabX = windowX + 8.0f;
        float tabY = windowY + 56.0f;
        float tabWidth = Math.max(58.0f, (windowWidth - 16.0f) / Category.values().length);
        for (Category category : Category.values()) {
            if (GuiRenderer.hovered(mouseX, mouseY, tabX, tabY, tabWidth - 2.0f, 16.0f)) {
                gui.setCategory(category);
                selectedTab = category.ordinal();
                return true;
            }
            tabX += tabWidth;
        }
        CategoryPanel panel = panels.get(gui.getCategory());
        if (panel != null) {
            panel.setBounds(windowX + 8.0f, windowY + 78.0f, windowWidth - 16.0f);
            panel.setSearch(search);
            return panel.mouseClicked(mouseX, mouseY, button);
        }
        return true;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        CategoryPanel panel = panels.get(gui.getCategory());
        if (panel != null) {
            panel.mouseDragged(mouseX, mouseY);
        }
    }

    public void mouseReleased() {
        for (CategoryPanel panel : panels.values()) {
            panel.mouseReleased();
        }
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (!gui.isOpen()) {
            return false;
        }
        CategoryPanel panel = panels.get(gui.getCategory());
        if (panel != null) {
            panel.setBounds(windowX + 8.0f, windowY + 78.0f, windowWidth - 16.0f);
            panel.setSearch(search);
            return panel.mouseScrolled(mouseX, mouseY, amount);
        }
        return false;
    }

    public boolean keyPressed(int keyCode) {
        if (!gui.isOpen()) {
            return false;
        }
        if (keyCode == 256) {
            close();
            return true;
        }
        if (searchFocused) {
            if (keyCode == 259 && !search.isEmpty()) {
                search = search.substring(0, search.length() - 1);
                gui.setSearch(search);
                return true;
            }
            if (keyCode == 257) {
                searchFocused = false;
                return true;
            }
        }
        CategoryPanel panel = panels.get(gui.getCategory());
        if (panel != null) {
            return panel.keyPressed(keyCode);
        }
        return false;
    }

    public boolean charTyped(char character) {
        if (!gui.isOpen() || !searchFocused) {
            return false;
        }
        if (character >= 32 && character != 127) {
            search += character;
            gui.setSearch(search);
            return true;
        }
        return false;
    }

    public String search() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search == null ? "" : search;
        gui.setSearch(this.search);
    }

    public List<CategoryPanel> panels() {
        return new ArrayList<>(panels.values());
    }
}
