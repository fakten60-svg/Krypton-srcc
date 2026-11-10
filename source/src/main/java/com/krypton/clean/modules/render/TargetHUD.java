package com.krypton.clean.modules.render;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.TargetManager;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.Locale;

/**
 * Krypton module: Target HUD
 * Original native class: dev.krypton.6h
 * Category: Render
 *
 * Confidence: inferred
 */
public final class TargetHUD extends Module {
    private final TextSetting healthColor = new TextSetting("Health Color", "");
    private final TextSetting nameColor = new TextSetting("Name Color", "");
    // Show target distance and ping
    private final BoolSetting details = new BoolSetting("Details", false);
    // Show armor and held items
    private final BoolSetting armor = new BoolSetting("Armor", false);
    // Show active potion effects
    private final BoolSetting effects = new BoolSetting("Effects", false);
    private final TextSetting position = new TextSetting("Position", "");
    private final TextSetting setting6 = new TextSetting("", "");
    private final TextSetting setting7 = new TextSetting("", "");
    private final TextSetting setting8 = new TextSetting("", "");

    private final Timer targetTimer = new Timer();
    private LivingEntity target;
    private LivingEntity lastExternalTarget;

    public TargetHUD() {
        super("Target HUD", "Target health and equipment. Hides automatically 10 seconds after the last attack.", Category.RENDER);
        registerSettings(healthColor, nameColor, details, armor, effects, position, setting6, setting7, setting8);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            target = null;
            lastExternalTarget = null;
            return;
        }
        if (target == null) {
            Entity current = TargetManager.current();
            if (current instanceof LivingEntity living && living.isAlive() && living != lastExternalTarget) {
                target = living;
                lastExternalTarget = living;
                targetTimer.reset();
            }
        }
        if (target != null && (!target.isAlive() || targetTimer.hasElapsed(10000L))) {
            lastExternalTarget = target;
            target = null;
        }
    }

    @Override
    public void onAttack(Entity entity) {
        if (!isEnabled() || !(entity instanceof LivingEntity living) || !living.isAlive()) {
            return;
        }
        target = living;
        targetTimer.reset();
    }

    @Override
    public void onEntityDeath(LivingEntity entity) {
        if (entity == target) {
            target = null;
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || target == null || targetTimer.hasElapsed(10000L)) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity self = client.getPlayer();
        if (self == null) {
            return;
        }

        float width = 206.0f;
        float height = 54.0f;
        if (details.get()) {
            height += 13.0f;
        }
        if (armor.get()) {
            height += 13.0f;
        }
        if (effects.get()) {
            height += 13.0f;
        }
        float[] origin = anchor(context, width, height);
        float x = origin[0];
        float y = origin[1];

        float healthPercent = MathUtil.clamp(target.getMaxHealth() <= 0.0f ? 0.0f
                : target.getHealth() / target.getMaxHealth(), 0.0f, 1.0f);
        Color health = parseColor(healthColor.get(), null);
        if (health == null) {
            health = ColorUtil.health(healthPercent);
        }
        Color name = parseColor(nameColor.get(), new Color(240, 240, 248));
        Color background = new Color(10, 11, 16, 205);

        context.draw2DRect(x, y, width, height, background);
        context.draw2DOutline(x, y, width, height, ColorUtil.withAlpha(health, 175), 1.4f);
        context.draw2DRect(x, y, 3.0f, height, ColorUtil.withAlpha(health, 220));

        context.draw2DText(target.getDisplayName(), x + 10.0f, y + 8.0f, name, 0.95f, true);
        String healthText = String.format(Locale.ROOT, "%.1f / %.1f", target.getHealth(), target.getMaxHealth());
        context.draw2DText(healthText, x + width - 10.0f - context.textWidth(healthText, 0.72f),
                y + 9.0f, ColorUtil.withAlpha(health, 240), 0.72f, true);

        float barX = x + 10.0f;
        float barY = y + 27.0f;
        float barWidth = width - 20.0f;
        context.draw2DRect(barX, barY, barWidth, 6.0f, new Color(255, 255, 255, 30));
        context.draw2DRect(barX, barY, barWidth * healthPercent, 6.0f, ColorUtil.withAlpha(health, 235));

        float lineY = y + 39.0f;
        if (details.get()) {
            String detail = String.format(Locale.ROOT, "%.1fm", target.getPos().distanceTo(self.getPos()));
            if (target instanceof PlayerEntity player) {
                detail += "   " + player.getPing() + "ms";
            }
            context.draw2DText(detail, x + 10.0f, lineY, new Color(200, 205, 220, 220), 0.68f, false);
            lineY += 13.0f;
        }
        if (armor.get()) {
            String gear = gearSummary(target);
            context.draw2DText(gear.isEmpty() ? "No gear" : gear, x + 10.0f, lineY,
                    new Color(190, 195, 215, 215), 0.62f, false);
            lineY += 13.0f;
        }
        if (effects.get()) {
            context.draw2DText(effectSummary(target), x + 10.0f, lineY,
                    new Color(190, 195, 215, 215), 0.62f, false);
        }
    }

    @Override
    public void onDisable() {
        target = null;
        lastExternalTarget = null;
    }

    @Override
    public void onWorldLeave() {
        target = null;
        lastExternalTarget = null;
    }

    private static String gearSummary(LivingEntity target) {
        if (!(target instanceof PlayerEntity player)) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (ItemStack stack : player.getArmorItems()) {
            appendItem(builder, stack);
        }
        appendItem(builder, player.getMainHandStack());
        appendItem(builder, player.getOffHandStack());
        return builder.toString();
    }

    private static void appendItem(StringBuilder builder, ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        if (builder.length() > 0) {
            builder.append(", ");
        }
        builder.append(stack.getItemName().replace("minecraft:", "").replace('_', ' '));
    }

    private static String effectSummary(LivingEntity target) {
        if (target.getAbsorption() > 0.0f) {
            return String.format(Locale.ROOT, "Absorption %.1f", target.getAbsorption());
        }
        if (target.isUsingItem()) {
            if (target instanceof PlayerEntity player) {
                ItemStack using = player.getActiveItem();
                if (!using.isEmpty()) {
                    return "Using " + using.getItemName().replace('_', ' ');
                }
            }
            return "Using item";
        }
        return "No active effects";
    }

    private float[] anchor(RenderContext context, float width, float height) {
        float margin = 10.0f;
        String raw = position.get();
        String value = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) {
            return new float[]{(context.screenWidth() - width) * 0.5f,
                    context.screenHeight() - height - 78.0f};
        }
        if (value.contains(",")) {
            String[] parts = value.split(",");
            if (parts.length >= 2) {
                float x = parseCoordinate(parts[0].trim(), context.screenWidth(), margin);
                float y = parseCoordinate(parts[1].trim(), context.screenHeight(), margin);
                return new float[]{
                        MathUtil.clamp(x, margin, Math.max(margin, context.screenWidth() - width - margin)),
                        MathUtil.clamp(y, margin, Math.max(margin, context.screenHeight() - height - margin))
                };
            }
        }
        float x = context.screenWidth() - width - margin;
        float y = context.screenHeight() - height - margin;
        if (value.contains("left")) {
            x = margin;
        } else if (value.contains("center") || value.contains("middle")) {
            x = (context.screenWidth() - width) * 0.5f;
        }
        if (value.contains("top")) {
            y = margin;
        } else if (value.contains("center") || value.contains("middle")) {
            y = (context.screenHeight() - height) * 0.5f;
        }
        return new float[]{x, y};
    }

    private static float parseCoordinate(String raw, int length, float margin) {
        try {
            if (raw.endsWith("%")) {
                return Float.parseFloat(raw.substring(0, raw.length() - 1)) / 100.0f * length;
            }
            return Float.parseFloat(raw);
        } catch (NumberFormatException ignored) {
            return margin;
        }
    }

    private static Color parseColor(String raw, Color fallback) {
        if (raw == null || raw.isBlank()) {
            return fallback;
        }
        String value = raw.trim();
        try {
            if (value.startsWith("#")) {
                value = value.substring(1);
            }
            if (value.startsWith("0x") || value.startsWith("0X")) {
                value = value.substring(2);
            }
            if (value.matches("[0-9a-fA-F]{8}")) {
                return new Color((int) Long.parseLong(value, 16), true);
            }
            if (value.matches("[0-9a-fA-F]{6}")) {
                return new Color(Integer.parseInt(value, 16));
            }
            return switch (value.toLowerCase(Locale.ROOT)) {
                case "red" -> Color.RED;
                case "green" -> Color.GREEN;
                case "blue" -> Color.BLUE;
                case "yellow" -> Color.YELLOW;
                case "orange" -> Color.ORANGE;
                case "cyan", "aqua" -> Color.CYAN;
                case "purple" -> new Color(190, 110, 255);
                case "white" -> Color.WHITE;
                default -> fallback;
            };
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
