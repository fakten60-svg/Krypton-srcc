package com.krypton.clean.mixins;

import com.krypton.clean.KryptonClean;
import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.event.PacketEvent;
import com.krypton.clean.event.SoundEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.Entity;
import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.LivingEntity;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.gui.ClickGUIScreen;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.RenderContext;

import java.util.List;

/**
 * Routes recovered mixin hooks into the clean module lifecycle.
 *
 * The original mixins injected into Minecraft internals. This bridge is the
 * clean equivalent: it receives the same events and dispatches them to every
 * registered Krypton module without requiring Fabric/Mixin at compile time.
 *
 * Confidence: inferred
 */
public final class MixinBridge {
    private static final List<Module> MODULES = KryptonClean.modules();

    private MixinBridge() {
    }

    public static List<Module> modules() {
        return MODULES;
    }

    public static boolean onScreenRender(Object screen, RenderContext context) {
        if (screen instanceof ClickGUIScreen clickGUI) {
            clickGUI.render(context);
            return true;
        }
        return false;
    }

    public static void onTick() {
        for (Module module : MODULES) {
            module.onTick();
        }
    }

    public static void onKey(int key, boolean pressed) {
        for (Module module : MODULES) {
            module.onKey(key, pressed);
        }
    }

    public static void onMouse(int button, boolean pressed) {
        for (Module module : MODULES) {
            module.onMouse(button, pressed);
        }
    }

    public static void onRender(RenderContext context, float tickDelta) {
        for (Module module : MODULES) {
            module.onRender(context, tickDelta);
        }
    }

    public static void onRender2D(RenderContext context) {
        for (Module module : MODULES) {
            module.onRender2D(context);
            module.onHudRender(context);
        }
    }

    public static void onPacket(PacketEvent event) {
        for (Module module : MODULES) {
            module.onPacket(event);
        }
    }

    public static void onChat(ChatEvent event) {
        for (Module module : MODULES) {
            module.onChat(event);
        }
    }

    public static void onSound(SoundEvent event) {
        for (Module module : MODULES) {
            module.onSound(event);
        }
    }

    public static void onBlockUpdate(BlockUpdateEvent event) {
        for (Module module : MODULES) {
            module.onBlockUpdate(event);
        }
    }

    public static void onEntitySpawn(Entity entity) {
        for (Module module : MODULES) {
            module.onEntitySpawn(entity);
        }
    }

    public static void onEntityRemove(Entity entity) {
        for (Module module : MODULES) {
            module.onEntityRemove(entity);
        }
    }

    public static void onEntityDeath(LivingEntity entity) {
        for (Module module : MODULES) {
            module.onEntityDeath(entity);
        }
    }

    public static void onPlayerJoin(PlayerEntity player) {
        for (Module module : MODULES) {
            module.onPlayerJoin(player);
        }
    }

    public static void onPlayerLeave(PlayerEntity player) {
        for (Module module : MODULES) {
            module.onPlayerLeave(player);
        }
    }

    public static void onAttack(Entity entity) {
        for (Module module : MODULES) {
            module.onAttack(entity);
        }
    }

    public static void onUseItem(ItemStack stack) {
        for (Module module : MODULES) {
            module.onUseItem(stack);
        }
    }

    public static void onBlockBreak(BlockPos pos) {
        for (Module module : MODULES) {
            module.onBlockBreak(pos);
        }
    }

    public static void onBlockPlace(BlockPos pos) {
        for (Module module : MODULES) {
            module.onBlockPlace(pos);
        }
    }

    public static void onCamera(float yaw, float pitch) {
        for (Module module : MODULES) {
            if (module.isEnabled() && module.name.equalsIgnoreCase("Free Look")) {
                module.onTick();
            }
        }
    }

    public static void dispatch(MixinContext context) {
        switch (context.hook()) {
            case "tick" -> onTick();
            case "screen" -> onScreenRender(context.value(), (RenderContext) context.secondary());
            case "key" -> onKey(context.key(), context.pressed());
            case "mouse" -> onMouse(context.key(), context.pressed());
            case "render" -> onRender((RenderContext) context.value(), context.tickDelta());
            case "render2d" -> onRender2D((RenderContext) context.value());
            case "packet" -> onPacket((PacketEvent) context.value());
            case "chat" -> onChat((ChatEvent) context.value());
            case "sound" -> onSound((SoundEvent) context.value());
            case "block" -> onBlockUpdate((BlockUpdateEvent) context.value());
            case "entity" -> onEntitySpawn((Entity) context.value());
            case "death" -> onEntityDeath((LivingEntity) context.value());
            case "playerjoin" -> onPlayerJoin((PlayerEntity) context.value());
            case "playerleave" -> onPlayerLeave((PlayerEntity) context.value());
            case "attack" -> onAttack((Entity) context.value());
            case "use" -> onUseItem((ItemStack) context.value());
            case "blockbreak" -> onBlockBreak((BlockPos) context.value());
            case "blockplace" -> onBlockPlace((BlockPos) context.value());
            case "camera" -> onCamera((Float) context.value(), (Float) context.secondary());
            default -> {
            }
        }
    }
}
