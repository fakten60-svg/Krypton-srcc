package com.krypton.clean.mixins;

import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.event.PacketEvent;
import com.krypton.clean.event.SoundEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.render.RenderContext;

/**
 * Clean event payload for a recovered mixin hook.
 *
 * Confidence: inferred
 */
public final class MixinContext {
    private final String hook;
    private final Object value;
    private final Object secondary;
    private final float tickDelta;
    private final int key;
    private final boolean pressed;

    private MixinContext(String hook, Object value, Object secondary, float tickDelta, int key, boolean pressed) {
        this.hook = hook;
        this.value = value;
        this.secondary = secondary;
        this.tickDelta = tickDelta;
        this.key = key;
        this.pressed = pressed;
    }

    public String hook() {
        return hook;
    }

    public Object value() {
        return value;
    }

    public Object secondary() {
        return secondary;
    }

    public float tickDelta() {
        return tickDelta;
    }

    public int key() {
        return key;
    }

    public boolean pressed() {
        return pressed;
    }

    public static MixinContext tick() {
        return new MixinContext("tick", null, null, 0.0f, 0, false);
    }

    public static MixinContext screen(Object screen, RenderContext context) {
        return new MixinContext("screen", screen, context, 0.0f, 0, false);
    }

    public static MixinContext key(int key, boolean pressed) {
        return new MixinContext("key", null, null, 0.0f, key, pressed);
    }

    public static MixinContext mouse(int button, boolean pressed) {
        return new MixinContext("mouse", null, null, 0.0f, button, pressed);
    }

    public static MixinContext render(RenderContext context, float tickDelta) {
        return new MixinContext("render", context, null, tickDelta, 0, false);
    }

    public static MixinContext render2D(RenderContext context) {
        return new MixinContext("render2d", context, null, 0.0f, 0, false);
    }

    public static MixinContext packet(PacketEvent event) {
        return new MixinContext("packet", event, null, 0.0f, 0, false);
    }

    public static MixinContext chat(ChatEvent event) {
        return new MixinContext("chat", event, null, 0.0f, 0, false);
    }

    public static MixinContext sound(SoundEvent event) {
        return new MixinContext("sound", event, null, 0.0f, 0, false);
    }

    public static MixinContext block(BlockUpdateEvent event) {
        return new MixinContext("block", event, null, 0.0f, 0, false);
    }

    public static MixinContext entity(Entity entity) {
        return new MixinContext("entity", entity, null, 0.0f, 0, false);
    }

    public static MixinContext death(LivingEntity entity) {
        return new MixinContext("death", entity, null, 0.0f, 0, false);
    }

    public static MixinContext attack(Entity entity) {
        return new MixinContext("attack", entity, null, 0.0f, 0, false);
    }

    public static MixinContext use(ItemStack stack) {
        return new MixinContext("use", stack, null, 0.0f, 0, false);
    }

    public static MixinContext playerJoin(PlayerEntity player) {
        return new MixinContext("playerjoin", player, null, 0.0f, 0, false);
    }

    public static MixinContext playerLeave(PlayerEntity player) {
        return new MixinContext("playerleave", player, null, 0.0f, 0, false);
    }

    public static MixinContext blockBreak(BlockPos pos) {
        return new MixinContext("blockbreak", pos, null, 0.0f, 0, false);
    }

    public static MixinContext blockPlace(BlockPos pos) {
        return new MixinContext("blockplace", pos, null, 0.0f, 0, false);
    }

    public static MixinContext camera(float yaw, float pitch) {
        return new MixinContext("camera", yaw, pitch, 0.0f, 0, false);
    }
}
