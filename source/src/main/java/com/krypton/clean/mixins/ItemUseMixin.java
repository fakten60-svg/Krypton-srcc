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
 * Clean reference for the recovered 0s mixin hook.
 *
 * Confidence: inferred
 */
public final class ItemUseMixin extends MixinHandler {
    public ItemUseMixin() {
        super("0s");
    }

    @Override
    public void handle(MixinContext context) {
        if ("use".equals(context.hook())) {
            MixinBridge.onUseItem((ItemStack) context.value());
        }
    }
}
