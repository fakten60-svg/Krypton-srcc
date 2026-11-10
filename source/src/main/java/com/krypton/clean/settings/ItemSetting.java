package com.krypton.clean.settings;

public class ItemSetting extends Setting {
    private final String defaultItem;
    private String item;

    public ItemSetting(String label, String item) {
        this(null, label, item);
    }

    public ItemSetting(Setting parent, String label, String item) {
        super(parent, label);
        this.defaultItem = item;
        this.item = item;
    }

    public String get() {
        return item;
    }

    public void set(String item) {
        this.item = item;
    }

    public String getDefault() {
        return defaultItem;
    }
}
