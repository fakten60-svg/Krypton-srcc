package com.krypton.clean.modules.misc;

import com.krypton.clean.game.BlockHit;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.InteractionManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Vec3d;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.RotationUtil;
import com.krypton.clean.util.Timer;

/**
 * Krypton module: Auto Mine
 * Original native class: dev.krypton.67
 * Category: Misc
 *
 * <p>Confidence: inferred</p>
 */
public final class AutoMine extends Module {
    private final BoolSetting lockView = new BoolSetting("Lock View", false);
    private final SliderSetting keybind = new SliderSetting("Keybind", 0.0, 0.0, 100.0, 1.0);
    private final SliderSetting keybind2 = new SliderSetting("Keybind", 0.0, 0.0, 100.0, 1.0);

    private final Timer breakTimer = new Timer();

    private BlockPos current;
    private boolean hasSavedView;
    private float savedYaw;
    private float savedPitch;

    public AutoMine() {
        super("Auto Mine", "Module that allows players to automatically mine", Category.MISC);
        registerSettings(lockView, keybind, keybind2);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.getPlayer();
        World world = client.getWorld();
        if (player == null || world == null || !player.isAlive() || client.getCurrentScreen() != null) {
            stopBreaking();
            return;
        }

        // A non-zero first keybind overrides the default reach. The second keybind controls how
        // often the break packet is re-issued; zero keeps the vanilla per-tick cadence.
        double reach = keybind.get() > 0.0 ? Math.max(1.0, Math.min(6.0, keybind.get())) : 4.5;
        long reissueDelay = keybind2.get() > 0.0 ? Math.max(50L, (long) keybind2.get()) : 1L;

        Vec3d eye = player.getEyePos();
        Vec3d look = RotationUtil.lookVector(player.getYaw(), player.getPitch());
        BlockHit hit = world.raycast(eye, eye.add(look.multiply(reach)), 0.1);
        if (hit == null || hit.isEmpty() || !hit.state().isSolid()) {
            stopBreaking();
            return;
        }

        BlockPos target = hit.pos();
        if (!target.equals(current)) {
            stopBreaking();
            current = target;
        }

        if (lockView.get()) {
            if (!hasSavedView) {
                savedYaw = player.getYaw();
                savedPitch = player.getPitch();
                hasSavedView = true;
            }
            Vec3d center = target.center();
            client.setRotation(RotationUtil.yawTo(eye, center), RotationUtil.pitchTo(eye, center));
        }

        if (!breakTimer.hasElapsed(reissueDelay)) {
            return;
        }
        InteractionManager.getInstance().startBreaking(target);
        breakTimer.reset();
    }

    @Override
    public void onDisable() {
        stopBreaking();
        breakTimer.reset();
    }

    @Override
    public void onWorldLeave() {
        stopBreaking();
        breakTimer.reset();
    }

    private void stopBreaking() {
        if (current != null) {
            InteractionManager.getInstance().stopBreaking(current);
            current = null;
        }
        if (hasSavedView) {
            MinecraftClient.getInstance().setRotation(savedYaw, savedPitch);
            hasSavedView = false;
        }
    }
}
