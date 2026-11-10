package com.krypton.clean.util;

import com.krypton.clean.game.Entity;
import com.krypton.clean.game.FriendManager;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;

 
public final class VisualFilter {
    private VisualFilter() {
    }

    public static boolean test(Entity entity, boolean showForSelf, boolean onlyForTarget, boolean filterRange,
                               double range, boolean onlyForSelf) {
        if (entity == null || !entity.isAlive()) {
            return false;
        }
        PlayerEntity self = MinecraftClient.getInstance().getPlayer();
        if (entity == self) {
            return showForSelf && !onlyForSelf;
        }
        if (onlyForSelf) {
            return false;
        }
        if (onlyForTarget && self != null) {
            return false;
        }
        if (filterRange && self != null && entity.getPos().distanceTo(self.getPos()) > range) {
            return false;
        }
        if (entity instanceof PlayerEntity player && FriendManager.isFriend(player)) {
            return true;
        }
        return true;
    }
}

