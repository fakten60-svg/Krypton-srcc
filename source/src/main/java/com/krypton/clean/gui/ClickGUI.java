package com.krypton.clean.gui;

import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ClickGUI {
    private final List<Module> modules;
    private Category category = Category.COMBAT;
    private String search = "";
    private boolean open;

    public ClickGUI(List<Module> modules) {
        this.modules = modules;
    }

    public List<Module> visibleModules() {
        List<Module> result = new ArrayList<>();
        String query = search.toLowerCase(Locale.ROOT);
        for (Module module : modules) {
            if (module.category != category) {
                continue;
            }
            if (!query.isEmpty()
                    && !module.name.toLowerCase(Locale.ROOT).contains(query)
                    && !module.description.toLowerCase(Locale.ROOT).contains(query)) {
                continue;
            }
            result.add(module);
        }
        return result;
    }

    public void toggle() {
        open = !open;
    }

    public boolean isOpen() {
        return open;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category == null ? Category.COMBAT : category;
    }

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search == null ? "" : search;
    }

    public List<Module> getModules() {
        return modules;
    }
}
