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
 * Clean reference for the recovered 9B mixin hook.
 *
 * Confidence: inferred
 */
public final class EntityDeathMixin extends MixinHandler {
    public EntityDeathMixin() {
        super("9B");
    }

    @Override
    public void handle(MixinContext context) {
        if ("death".equals(context.hook())) {
            MixinBridge.onEntityDeath((LivingEntity) context.value());
        }
    }
}
