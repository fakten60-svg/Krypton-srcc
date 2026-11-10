package com.krypton.clean.modules.render;

import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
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

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Krypton module: Pearl Trajectory
 * Original native class: dev.krypton.6q
 * Category: Render
 *
 * Confidence: inferred
 */
public final class PearlTrajectory extends Module {
    private final TextSetting lineColor = new TextSetting("Line Color", "");
    private final TextSetting landingColor = new TextSetting("Landing Color", "");
    // Use the client accent color instead
    private final BoolSetting accentColor = new BoolSetting("Accent Color", false);
    // Highlight the block where the projectile lands
    private final BoolSetting landingBox = new BoolSetting("Landing Box", false);
    // 3D crosshair at the exact impact point
    private final BoolSetting crosshair = new BoolSetting("Crosshair", false);
    // Vertical beam at the landing position
    private final BoolSetting beam = new BoolSetting("Beam", false);
    private final SliderSetting beamHeight = new SliderSetting("Beam Height", 6.0, 0.0, 100.0, 1.0);
    // Fade the trajectory opacity along the path
    private final BoolSetting gradient = new BoolSetting("Gradient", false);
    // Detect and highlight entity hits
    private final BoolSetting entityDetection = new BoolSetting("Entity Detection", false);
    // Show trajectories for other players holding throwables
    private final BoolSetting otherPlayers = new BoolSetting("Other Players", false);

    private final List<Path> paths = new ArrayList<>();

    public PearlTrajectory() {
        super("Pearl Trajectory", "Predicts projectile trajectory with landing indicator", Category.RENDER);
        registerSettings(lineColor, landingColor, accentColor, landingBox, crosshair, beam, beamHeight, gradient, entityDetection, otherPlayers);
    }

    @Override
    public void onTick() {
        paths.clear();
        if (!isEnabled()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity self = client.getPlayer();
        if (world == null || self == null) {
            return;
        }

        ItemStack held = heldThrowable(self);
        if (!held.isEmpty()) {
            Path path = simulate(world, self, held, true);
            if (path != null) {
                paths.add(path);
            }
        }

        if (otherPlayers.get()) {
            int count = 0;
            for (PlayerEntity player : world.getPlayers()) {
                if (player == self || !player.isAlive() || count >= 3) {
                    continue;
                }
                if (player.getPos().distanceTo(self.getPos()) > 64.0) {
                    continue;
                }
                ItemStack stack = heldThrowable(player);
                if (stack.isEmpty()) {
                    continue;
                }
                Path path = simulate(world, player, stack, false);
                if (path != null) {
                    paths.add(path);
                    count++;
                }
            }
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || paths.isEmpty()) {
            return;
        }
        Color line = accentColor.get() ? new Color(56, 189, 248) : parseColor(lineColor.get(), new Color(70, 220, 255));
        Color landing = parseColor(landingColor.get(), new Color(255, 185, 60));

        for (Path path : paths) {
            if (path.points.size() > 1) {
                for (int i = 1; i < path.points.size(); i++) {
                    float fade = gradient.get()
                            ? 0.25f + 0.75f * (1.0f - (float) i / path.points.size())
                            : 1.0f;
                    context.drawLine(path.points.get(i - 1), path.points.get(i),
                            ColorUtil.multiplyAlpha(line, fade), 1.7f);
                }
            }
            if (path.hit != null) {
                context.drawBox(path.hit.getBox(tickDelta).expand(0.08),
                        new Color(255, 75, 75), new Color(255, 40, 40, 45), true, true, 2.0f);
            }
            if (path.landing == null) {
                continue;
            }
            if (landingBox.get() && path.landingBlock != null) {
                BlockPos pos = path.landingBlock;
                Box box = new Box(pos.x(), pos.y(), pos.z(), pos.x() + 1.0, pos.y() + 1.0, pos.z() + 1.0);
                context.drawBox(box, landing, ColorUtil.withAlpha(landing, 55), true, true, 1.6f);
            }
            if (crosshair.get()) {
                Vec3d point = path.landing;
                context.drawLine(point.add(-0.3, 0.0, 0.0), point.add(0.3, 0.0, 0.0), landing, 2.0f);
                context.drawLine(point.add(0.0, -0.3, 0.0), point.add(0.0, 0.3, 0.0), landing, 2.0f);
                context.drawLine(point.add(0.0, 0.0, -0.3), point.add(0.0, 0.0, 0.3), landing, 2.0f);
            }
            if (beam.get() && beamHeight.get() > 0.0) {
                context.drawCylinder(path.landing, 0.07f, beamHeight.getFloat(),
                        ColorUtil.withAlpha(landing, 85));
            }
        }
    }

    @Override
    public void onDisable() {
        paths.clear();
    }

    @Override
    public void onWorldLeave() {
        paths.clear();
    }

    private Path simulate(World world, PlayerEntity shooter, ItemStack stack, boolean self) {
        String item = stack.getItemName();
        double speed = switch (item) {
            case "potion", "splash_potion", "lingering_potion" -> 0.55;
            case "firework_rocket" -> 0.65;
            case "wind_charge" -> 1.45;
            default -> 1.5;
        };
        double yaw = Math.toRadians(shooter.getYaw());
        double pitch = Math.toRadians(shooter.getPitch());
        double horizontal = Math.cos(pitch);
        Vec3d direction = new Vec3d(-Math.sin(yaw) * horizontal, -Math.sin(pitch), Math.cos(yaw) * horizontal);
        Vec3d position = shooter.getEyePos().add(direction.multiply(0.3));
        Vec3d velocity = direction.multiply(speed);

        Path path = new Path(self);
        path.points.add(position);
        for (int tick = 0; tick < 200; tick++) {
            velocity = new Vec3d(velocity.x * 0.99, (velocity.y - 0.03) * 0.99, velocity.z * 0.99);
            Vec3d previous = position;
            position = position.add(velocity);
            path.points.add(position);
            if (position.y < -128.0) {
                path.landing = position;
                break;
            }
            BlockPos blockPos = new BlockPos((int) Math.floor(position.x), (int) Math.floor(position.y),
                    (int) Math.floor(position.z));
            if (world.getBlockState(blockPos).isSolid()) {
                path.landing = previous;
                path.landingBlock = blockPos;
                break;
            }
            if (entityDetection.get()) {
                for (Entity entity : world.getEntitiesInRange(position, 0.75)) {
                    if (entity == shooter || !entity.isAlive() || !entity.isLiving()) {
                        continue;
                    }
                    path.hit = entity;
                    path.landing = position;
                    break;
                }
                if (path.hit != null) {
                    break;
                }
            }
            path.landing = position;
            path.landingBlock = blockPos;
        }
        return path;
    }

    private static ItemStack heldThrowable(PlayerEntity player) {
        ItemStack main = player.getMainHandStack();
        if (main != null && !main.isEmpty() && main.isThrowable()) {
            return main;
        }
        ItemStack off = player.getOffHandStack();
        if (off != null && !off.isEmpty() && off.isThrowable()) {
            return off;
        }
        return ItemStack.EMPTY;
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
                case "orange" -> Color.ORANGE;
                case "yellow" -> Color.YELLOW;
                case "green" -> Color.GREEN;
                case "cyan", "aqua" -> Color.CYAN;
                case "blue" -> Color.BLUE;
                case "purple" -> new Color(180, 100, 255);
                case "white" -> Color.WHITE;
                default -> fallback;
            };
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }

    private static final class Path {
        private final List<Vec3d> points = new ArrayList<>();
        private final boolean self;
        private Vec3d landing;
        private BlockPos landingBlock;
        private Entity hit;

        private Path(boolean self) {
            this.self = self;
        }
    }
}
