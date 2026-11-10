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
 * Clean reference for the recovered 1o mixin hook.
 *
 * Confidence: inferred
 */
public final class ScreenMixin extends MixinHandler {
    public ScreenMixin() {
        super("1o");
    }

    @Override
    public void handle(MixinContext context) {
        if ("screen".equals(context.hook())) {
            MixinBridge.onScreenRender(context.value(), (RenderContext) context.secondary());
        }
    }
}
