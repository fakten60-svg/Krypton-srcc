package com.krypton.clean.modules.render;

import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.util.Timer;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Krypton module: RealHitBox
 * Original native class: dev.krypton.6A
 * Category: Render
 *
 * Confidence: inferred
 */
public final class RealHitBox extends Module {
    private final Timer scanTimer = new Timer();
    private final List<PlayerEntity> playerCache = new ArrayList<>();

    public RealHitBox() {
        super("RealHitBox", "Shows Players Actual HitBox", Category.RENDER);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            playerCache.clear();
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.getWorld();
        ClientPlayerEntity self = client.getPlayer();
        if (world == null || self == null) {
            playerCache.clear();
            return;
        }
        if (!scanTimer.hasElapsed(250L)) {
            return;
        }
        scanTimer.reset();
        playerCache.clear();
        for (PlayerEntity player : world.getPlayers()) {
            if (!player.isAlive() || player == self) {
                continue;
            }
            if (player.getPos().distanceTo(self.getPos()) > 128.0) {
                continue;
            }
            playerCache.add(player);
        }
    }

    @Override
    public void onRender(RenderContext context, float tickDelta) {
        if (!isEnabled() || playerCache.isEmpty()) {
            return;
        }
        Color outline = new Color(255, 75, 75, 220);
        Color fill = new Color(255, 35, 35, 30);
        Color lookColor = new Color(255, 190, 80, 190);
        for (PlayerEntity player : playerCache) {
            Box box = player.getBox(tickDelta);
            if (box.sizeX() <= 0.0 || box.sizeY() <= 0.0 || box.sizeZ() <= 0.0) {
                box = new Box(player.getX() - 0.3, player.getY(), player.getZ() - 0.3,
                        player.getX() + 0.3, player.getY() + 1.8, player.getZ() + 0.3);
            }
            context.drawBox(box, outline, fill, true, true, 2.0f);

            double yaw = Math.toRadians(player.getYaw());
            double pitch = Math.toRadians(player.getPitch());
            double horizontal = Math.cos(pitch);
            Vec3d direction = new Vec3d(-Math.sin(yaw) * horizontal, -Math.sin(pitch), Math.cos(yaw) * horizontal);
            context.drawLine(player.getEyePos(), player.getEyePos().add(direction.multiply(0.65)), lookColor, 1.2f);
        }
    }

    @Override
    public void onDisable() {
        playerCache.clear();
    }

    @Override
    public void onWorldLeave() {
        playerCache.clear();
    }
}
