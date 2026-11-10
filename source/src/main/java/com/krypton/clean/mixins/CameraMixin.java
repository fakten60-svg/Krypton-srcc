package com.krypton.clean.mixins;

import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.event.PacketEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.render.RenderContext;

/**
 * Clean reference for the recovered 0R mixin hook.
 *
 * Confidence: inferred
 */
public final class CameraMixin extends MixinHandler {
    public CameraMixin() {
        super("0R");
    }

    @Override
    public void handle(MixinContext context) {
        if ("camera".equals(context.hook())) {
            MixinBridge.onCamera((Float) context.value(), (Float) context.secondary());
        }
    }
}
