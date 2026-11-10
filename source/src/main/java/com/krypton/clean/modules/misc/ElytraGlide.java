package com.krypton.clean.modules.misc;

import com.krypton.clean.game.ItemStack;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;

/**
 * Krypton module: Elytra Glide
 * Original native class: dev.krypton.66
 * Category: Misc
 * Confidence: inferred
 */
public final class ElytraGlide extends Module {

    public ElytraGlide() {
        super("Elytra Glide", "Starts flying when attempting to use a firework", Category.MISC);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null || player.isFallFlying() || player.isOnGround()
                || player.isInWater() || player.isInLava()) {
            return;
        }
        if (!hasElytraEquipped(player)) {
            return;
        }
        ItemStack held = player.getMainHandStack();
        if (held != null && held.isFirework() && (player.isUsingItem() || player.isSwinging())) {
            player.setFallFlying(true);
        }
    }

    @Override
    public void onUseItem(ItemStack stack) {
        if (!isEnabled() || stack == null || !stack.isFirework()) {
            return;
        }
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null || player.isFallFlying() || player.isOnGround()
                || player.isInWater() || player.isInLava()) {
            return;
        }
        if (hasElytraEquipped(player)) {
            player.setFallFlying(true);
        }
    }

    public boolean isGliding() {
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        return player != null && player.isFallFlying();
    }

    public boolean hasElytraEquipped() {
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        return player != null && hasElytraEquipped(player);
    }

    public static boolean hasElytraEquipped(PlayerEntity player) {
        if (player == null) {
            return false;
        }
        for (ItemStack stack : player.getArmorItems()) {
            if (stack != null && stack.isElytra()) {
                return true;
            }
        }
        return false;
    }
}
