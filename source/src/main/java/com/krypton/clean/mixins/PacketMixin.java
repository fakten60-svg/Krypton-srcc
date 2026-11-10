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
 * Clean reference for the recovered 2X mixin hook.
 *
 * Confidence: inferred
 */
public final class PacketMixin extends MixinHandler {
    public PacketMixin() {
        super("2X");
    }

    @Override
    public void handle(MixinContext context) {
        if ("packet".equals(context.hook())) {
            MixinBridge.onPacket((PacketEvent) context.value());
        }
    }
}
