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
 * Clean reference for the recovered 51 mixin hook.
 *
 * Confidence: inferred
 */
public final class WorldRenderMixin extends MixinHandler {
    public WorldRenderMixin() {
        super("51");
    }

    @Override
    public void handle(MixinContext context) {
        if ("render".equals(context.hook())) {
            MixinBridge.onRender((RenderContext) context.value(), context.tickDelta());
        }
    }
}
