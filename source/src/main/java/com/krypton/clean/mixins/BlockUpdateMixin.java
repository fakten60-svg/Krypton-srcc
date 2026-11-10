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
 * Clean reference for the recovered 07 mixin hook.
 *
 * Confidence: inferred
 */
public final class BlockUpdateMixin extends MixinHandler {
    public BlockUpdateMixin() {
        super("07");
    }

    @Override
    public void handle(MixinContext context) {
        if ("block".equals(context.hook())) {
            MixinBridge.onBlockUpdate((BlockUpdateEvent) context.value());
        }
    }
}
