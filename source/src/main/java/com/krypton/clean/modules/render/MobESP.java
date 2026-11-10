package com.krypton.clean.modules.render;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.ColorUtil;
import com.krypton.clean.util.MathUtil;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Krypton module: Mob ESP
 * Original native class: dev.krypton.60
 * Category: Render
 *
 * Confidence: inferred
 */
public final class MobESP extends Module {
    private final SliderSetting alpha = new SliderSetting("Alpha", 100.0, 0.0, 100.0, 1.0);
    // Draws a line from your crosshair to the mob
    private final BoolSetting tracers = new BoolSetting("Tracers", false);
    private final TextSetting mobs = new TextSetting("Mobs", "");

    private final Timer scanTimer = new Timer();
    private final List<LivingEntity> mobCache = new ArrayList<>();

    public MobESP() {
        super("Mob ESP", "Highlights mobs through walls", Category.RENDER);
        registerSettings(alpha, tracers, mobs);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            mobCache.clear();
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity player = client.getPlayer();
        if (world == null || player == null) {
            mobCache.clear();
            return;
        }
        if (!scanTimer.hasElapsed(250L)) {
            return;
        }
        scanTimer.reset();

        Set<String> filter = splitFilter(mobs.get());
        List<LivingEntity> found = new ArrayList<>();
        for (Entity entity : world.getEntities()) {
            if (!(entity instanceof LivingEntity living) || entity instanceof PlayerEntity) {
                continue;
            }
            if (!living.isAlive() || living.isInvisible()) {
                continue;
            }
            if (living.getPos().distanceTo(player.getPos()) > 128.0) {
                continue;
            }
            if (!filter.isEmpty() && !matches(filter, living.getName())) {
                continue;
            }
            found.add(living);
        }
        found.sort(Comparator.comparingDouble(mob -> mob.getPos().squaredDistanceTo(player.getPos())));
        mobCache.clear();
        mobCache.addAll(found.subList(0, Math.min(64, found.size())));
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || mobCache.isEmpty()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        int opacity = (int) Math.round(MathUtil.clamp(alpha.get(), 0.0, 100.0) * 2.55);
        if (opacity <= 2) {
            return;
        }

        for (LivingEntity mob : mobCache) {
            Box box = mob.getBox(tickDelta);
            if (box.sizeX() <= 0.0 || box.sizeY() <= 0.0 || box.sizeZ() <= 0.0) {
                box = new Box(mob.getX() - 0.35, mob.getY(), mob.getZ() - 0.35,
                        mob.getX() + 0.35, mob.getY() + 1.8, mob.getZ() + 0.35);
            }
            Color base = colorFor(mob.getName());
            Color outline = withAlpha(base, opacity);
            Color fill = withAlpha(base, Math.max(12, opacity / 5));
            context.drawBox(box.expand(0.03), outline, fill, true, true, 1.6f);
            context.drawText(mob.getDisplayName(), new Vec3d(box.center().x, box.maxY + 0.28, box.center().z),
                    outline, 0.9f, true, true);
            if (tracers.get()) {
                context.drawTracer(player.getEyePos(), box.center(), outline, 1.2f);
            }
        }
    }

    @Override
    public void onDisable() {
        mobCache.clear();
    }

    @Override
    public void onWorldLeave() {
        mobCache.clear();
    }

    private static Set<String> splitFilter(String raw) {
        Set<String> result = new HashSet<>();
        if (raw == null || raw.isBlank()) {
            return result;
        }
        for (String part : raw.split(",")) {
            String value = part.trim().toLowerCase(Locale.ROOT);
            if (!value.isEmpty()) {
                result.add(value);
            }
        }
        return result;
    }

    private static boolean matches(Set<String> filter, String name) {
        String lower = name == null ? "" : name.toLowerCase(Locale.ROOT);
        for (String value : filter) {
            if (lower.contains(value)) {
                return true;
            }
        }
        return false;
    }

    private static Color colorFor(String name) {
        int hash = name == null ? 0 : name.hashCode();
        float hue = Math.floorMod(hash, 360) / 360.0f;
        return Color.getHSBColor(hue, 0.55f, 1.0f);
    }

    private static Color withAlpha(Color color, int alpha) {
        return ColorUtil.withAlpha(color, MathUtil.clamp(alpha, 0, 255));
    }
}
