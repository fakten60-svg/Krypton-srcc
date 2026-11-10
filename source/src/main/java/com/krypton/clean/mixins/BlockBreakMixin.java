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
public final class BlockBreakMixin extends MixinHandler {
    public BlockBreakMixin() {
        super("07");
    }

    @Override
    public void handle(MixinContext context) {
        if ("blockbreak".equals(context.hook())) {
            MixinBridge.onBlockBreak((BlockPos) context.value());
        }
    }
}
