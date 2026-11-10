package com.krypton.clean.gui;

import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.ActionListSetting;
import com.krypton.clean.settings.ActionSetting;
import com.krypton.clean.settings.BoolSetting;
import com.krypton.clean.settings.ColorSetting;
import com.krypton.clean.settings.FilterGroupSetting;
import com.krypton.clean.settings.GroupSetting;
import com.krypton.clean.settings.ItemSetting;
import com.krypton.clean.settings.KeybindSetting;
import com.krypton.clean.settings.LabelSetting;
import com.krypton.clean.settings.ModeSetting;
import com.krypton.clean.settings.MultiKeybindSetting;
import com.krypton.clean.settings.MultiSelectIntSetting;
import com.krypton.clean.settings.MultiSelectSetting;
import com.krypton.clean.settings.RangeSetting;
import com.krypton.clean.settings.Setting;
import com.krypton.clean.settings.SliderSetting;
import com.krypton.clean.settings.TextSetting;

import java.awt.Color;
import java.util.List;

/**
 * One row in the recovered ClickGUI setting editor.
 *
 * Confidence: inferred
 */
public final class SettingWidget {
    private static final Color[] COLOR_CYCLE = {
            new Color(151, 71, 255, 255),
            new Color(86, 214, 132, 255),
            new Color(235, 78, 96, 255),
            new Color(86, 156, 235, 255),
            new Color(255, 213, 86, 255),
            new Color(236, 236, 245, 255)
    };

    private final Setting setting;
    private float x;
    private float y;
    private float width = 120.0f;
    private float height = 16.0f;
    private boolean dragging;
    private boolean draggingLow;
    private boolean editing;
    private boolean capturing;
    private String draft;

    public SettingWidget(Setting setting) {
        this.setting = setting;
        this.draft = currentText();
    }

    public Setting setting() {
        return setting;
    }

    public float height() {
        return height;
    }

    public void setBounds(float x, float y, float width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    public void render(RenderContext context, Theme theme, double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return;
        }
        boolean hovered = GuiRenderer.hovered(mouseX, mouseY, x, y, width, height);
        Color row = hovered ? theme.panelAlt : theme.panel;
        context.draw2DRect(x, y, width, height, row);
        float labelY = y + 4.0f;
        GuiRenderer.text(context, theme, setting.label.isEmpty() ? "Setting" : setting.label, x + 4.0f, labelY, 0.8f, theme.text);
        String value = valueText();
        float valueWidth = context.textWidth(value, 0.75f);
        Color valueColor = setting instanceof BoolSetting bool && bool.get() ? theme.enabled : theme.muted;
        context.draw2DText(value, x + width - valueWidth - 4.0f, labelY, valueColor, 0.75f, true);
        if (setting instanceof SliderSetting slider) {
            float progress = (float) ((slider.get() - slider.getMin()) / Math.max(0.0001, slider.getMax() - slider.getMin()));
            GuiRenderer.bar(context, theme, x + 4.0f, y + height - 4.0f, width - 8.0f, 2.0f, progress, theme.accent);
        } else if (setting instanceof RangeSetting range) {
            float low = (float) ((range.getLow() - range.getMin()) / Math.max(0.0001, range.getMax() - range.getMin()));
            float high = (float) ((range.getHigh() - range.getMin()) / Math.max(0.0001, range.getMax() - range.getMin()));
            GuiRenderer.bar(context, theme, x + 4.0f, y + height - 4.0f, width - 8.0f, 2.0f, high, theme.accentDark);
            context.draw2DRect(x + 4.0f + (width - 8.0f) * low, y + height - 5.0f, 1.0f, 4.0f, theme.text);
        } else if (setting instanceof BoolSetting bool) {
            GuiRenderer.toggle(context, theme, x + width - 26.0f, y + 4.0f, 18.0f, 8.0f, bool.get());
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!setting.isVisible() || !GuiRenderer.hovered(mouseX, mouseY, x, y, width, height)) {
            return false;
        }
        if (button != 0) {
            return true;
        }
        if (setting instanceof BoolSetting bool) {
            bool.set(!bool.get());
        } else if (setting instanceof SliderSetting slider) {
            dragging = true;
            applySlider(slider, mouseX);
        } else if (setting instanceof RangeSetting range) {
            dragging = true;
            draggingLow = Math.abs(mouseX - valueToX(range.getLow(), range.getMin(), range.getMax())) <=
                    Math.abs(mouseX - valueToX(range.getHigh(), range.getMin(), range.getMax()));
            applyRange(range, mouseX);
        } else if (setting instanceof ModeSetting mode) {
            cycleMode(mode);
        } else if (setting instanceof ColorSetting color) {
            cycleColor(color);
        } else if (setting instanceof KeybindSetting keybind) {
            capturing = true;
            editing = false;
            draft = keybind.get();
        } else if (setting instanceof TextSetting text) {
            editing = true;
            capturing = false;
            draft = text.get();
        } else if (setting instanceof ItemSetting item) {
            editing = true;
            capturing = false;
            draft = item.get();
        } else if (setting instanceof GroupSetting group) {
            group.setExpanded(!group.isExpanded());
        } else if (setting instanceof FilterGroupSetting group) {
            group.setExpanded(!group.isExpanded());
        } else if (setting instanceof MultiSelectSetting multi) {
            List<String> options = multi.getOptions();
            if (!options.isEmpty()) {
                multi.set(options.get(0), !multi.isEnabled(options.get(0)));
            }
        } else if (setting instanceof MultiKeybindSetting multi) {
            List<String> options = multi.getOptions();
            if (!options.isEmpty()) {
                multi.set(options.get(0), !multi.isEnabled(options.get(0)));
            }
        } else if (setting instanceof MultiSelectIntSetting multi) {
            java.util.Collection<Integer> selected = multi.getSelected();
            int first = selected.stream().findFirst().orElse(0);
            multi.set(first, !multi.isEnabled(first));
        }
        return true;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        if (!dragging) {
            return;
        }
        if (setting instanceof SliderSetting slider) {
            applySlider(slider, mouseX);
        } else if (setting instanceof RangeSetting range) {
            applyRange(range, mouseX);
        }
    }

    public void mouseReleased() {
        dragging = false;
    }

    public boolean mouseScrolled(double amount) {
        if (setting instanceof SliderSetting slider) {
            slider.set(slider.get() + amount * Math.max(0.01, slider.getStep()));
            return true;
        }
        if (setting instanceof RangeSetting range) {
            double delta = amount * 0.1;
            if (draggingLow) {
                range.setLow(range.getLow() + delta);
            } else {
                range.setHigh(range.getHigh() + delta);
            }
            return true;
        }
        return false;
    }

    public boolean keyPressed(int keyCode) {
        if (capturing && setting instanceof KeybindSetting keybind) {
            if (keyCode == 256) {
                keybind.set("Unbound");
            } else {
                keybind.set(keyName(keyCode));
            }
            capturing = false;
            return true;
        }
        if (!editing) {
            return false;
        }
        if (keyCode == 256) {
            editing = false;
            draft = currentText();
            return true;
        }
        if (keyCode == 257) {
            commit();
            return true;
        }
        if (keyCode == 259 && !draft.isEmpty()) {
            draft = draft.substring(0, draft.length() - 1);
            return true;
        }
        return false;
    }

    public boolean charTyped(char character) {
        if (!editing || character < 32 || character == 127) {
            return false;
        }
        draft += character;
        return true;
    }

    public String valueText() {
        if (setting instanceof BoolSetting bool) {
            return bool.get() ? "ON" : "OFF";
        }
        if (setting instanceof SliderSetting slider) {
            return format(slider.get());
        }
        if (setting instanceof RangeSetting range) {
            return format(range.getLow()) + " - " + format(range.getHigh());
        }
        if (setting instanceof ModeSetting mode) {
            return mode.get();
        }
        if (setting instanceof KeybindSetting keybind) {
            return keybind.get().isEmpty() ? "Unbound" : keybind.get();
        }
        if (setting instanceof TextSetting text) {
            return truncate(text.get());
        }
        if (setting instanceof ItemSetting item) {
            return truncate(item.get());
        }
        if (setting instanceof ColorSetting color) {
            return String.format("#%02X%02X%02X", color.get().getRed(), color.get().getGreen(), color.get().getBlue());
        }
        if (setting instanceof MultiSelectSetting multi) {
            return multi.getSelected().size() + "/" + multi.getOptions().size();
        }
        if (setting instanceof MultiKeybindSetting multi) {
            return multi.getSelected().size() + "/" + multi.getOptions().size();
        }
        if (setting instanceof MultiSelectIntSetting multi) {
            return String.valueOf(multi.getSelected().size());
        }
        if (setting instanceof GroupSetting group) {
            return group.isExpanded() ? "v" : ">";
        }
        if (setting instanceof FilterGroupSetting group) {
            return group.isExpanded() ? "v" : ">";
        }
        if (setting instanceof ActionSetting || setting instanceof ActionListSetting || setting instanceof LabelSetting) {
            return "";
        }
        return "";
    }

    private String currentText() {
        if (setting instanceof TextSetting text) {
            return text.get();
        }
        if (setting instanceof ItemSetting item) {
            return item.get();
        }
        if (setting instanceof KeybindSetting keybind) {
            return keybind.get();
        }
        return "";
    }

    private void commit() {
        if (setting instanceof TextSetting text) {
            text.set(draft);
        } else if (setting instanceof ItemSetting item) {
            item.set(draft);
        } else if (setting instanceof KeybindSetting keybind) {
            keybind.set(draft);
        }
        editing = false;
    }

    private void applySlider(SliderSetting slider, double mouseX) {
        double ratio = Math.max(0.0, Math.min(1.0, (mouseX - x - 4.0) / Math.max(1.0, width - 8.0)));
        double raw = slider.getMin() + ratio * (slider.getMax() - slider.getMin());
        double step = slider.getStep();
        if (step > 0.0) {
            raw = Math.round(raw / step) * step;
        }
        slider.set(raw);
    }

    private void applyRange(RangeSetting range, double mouseX) {
        double ratio = Math.max(0.0, Math.min(1.0, (mouseX - x - 4.0) / Math.max(1.0, width - 8.0)));
        double value = range.getMin() + ratio * (range.getMax() - range.getMin());
        if (draggingLow) {
            range.setLow(value);
        } else {
            range.setHigh(value);
        }
    }

    private double valueToX(double value, double min, double max) {
        double ratio = (value - min) / Math.max(0.0001, max - min);
        return x + 4.0 + ratio * (width - 8.0);
    }

    private void cycleMode(ModeSetting mode) {
        List<String> options = mode.getOptions();
        if (options.isEmpty()) {
            return;
        }
        int index = options.indexOf(mode.get());
        mode.set(options.get((index + 1) % options.size()));
    }

    private void cycleColor(ColorSetting color) {
        int index = 0;
        for (int i = 0; i < COLOR_CYCLE.length; i++) {
            if (COLOR_CYCLE[i].getRGB() == color.get().getRGB()) {
                index = i;
                break;
            }
        }
        color.set(COLOR_CYCLE[(index + 1) % COLOR_CYCLE.length]);
    }

    private static String format(double value) {
        return String.format("%.2f", value);
    }

    private static String truncate(String value) {
        if (value == null) {
            return "";
        }
        return value.length() > 18 ? value.substring(0, 17) + "." : value;
    }

    private static String keyName(int keyCode) {
        return switch (keyCode) {
            case 32 -> "Space";
            case 257 -> "Enter";
            case 258 -> "Tab";
            case 259 -> "Backspace";
            case 261 -> "Delete";
            case 262 -> "Right";
            case 263 -> "Left";
            case 264 -> "Down";
            case 265 -> "Up";
            case 340 -> "Left Shift";
            case 341 -> "Left Control";
            case 342 -> "Left Alt";
            case 344 -> "Right Shift";
            case 345 -> "Right Control";
            case 346 -> "Right Alt";
            default -> keyCode >= 65 && keyCode <= 90 ? String.valueOf((char) keyCode) : "Key " + keyCode;
        };
    }
}
