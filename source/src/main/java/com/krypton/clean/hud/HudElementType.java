package com.krypton.clean.hud;

/**
 * Recovered HUD element categories. The original HUD was a 35-setting module
 * with a draggable element editor; this enum names the clean element types.
 *
 * Confidence: inferred
 */
public enum HudElementType {
    WATERMARK("Watermark", 6.0f, 6.0f),
    MODULE_LIST("Module List", 6.0f, 28.0f),
    TARGET("Target", 6.0f, 120.0f),
    INVENTORY("Inventory", 6.0f, 200.0f),
    ARMOR("Armor", 120.0f, 200.0f),
    POTIONS("Potions", 240.0f, 200.0f),
    COORDS("Coordinates", 6.0f, 260.0f),
    RADAR("Radar", 120.0f, 260.0f),
    NOTIFICATIONS("Notifications", 240.0f, 260.0f),
    KEYBINDS("Keybinds", 360.0f, 120.0f);

    private final String displayName;
    private final float defaultX;
    private final float defaultY;

    HudElementType(String displayName, float defaultX, float defaultY) {
        this.displayName = displayName;
        this.defaultX = defaultX;
        this.defaultY = defaultY;
    }

    public String getDisplayName() {
        return displayName;
    }

    public float getDefaultX() {
        return defaultX;
    }

    public float getDefaultY() {
        return defaultY;
    }
}
