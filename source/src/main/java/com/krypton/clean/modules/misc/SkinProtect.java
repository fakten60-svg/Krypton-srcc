package com.krypton.clean.modules.misc;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Krypton module: Skin Protect
 * Original native class: dev.krypton.68
 * Category: Misc
 * Confidence: inferred
 */
public final class SkinProtect extends Module {
    private static final int MAX_TRACKED_PLAYERS = 256;

    // Username of the player whose skin to use
    private final TextSetting skinOwner = new TextSetting("Skin Owner", "");
    // Changes your own skin
    private final BoolSetting changeOwnSkin = new BoolSetting("Change Own Skin", false);
    // Changes other players' skins
    private final BoolSetting changeOthersSkin = new BoolSetting("Change Others Skin", false);

    private final Set<UUID> trackedPlayers = new HashSet<>();
    private String activeOwner = "";
    private boolean active;

    public SkinProtect() {
        super("Skin Protect", "Changes player skins to a specified player's skin", Category.MISC);
        registerSettings(skinOwner, changeOwnSkin, changeOthersSkin);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            active = false;
            return;
        }
        String owner = configuredOwner();
        if (!owner.equals(activeOwner)) {
            activeOwner = owner;
            trackedPlayers.clear();
        }
        active = !owner.isEmpty() && (changeOwnSkin.get() || changeOthersSkin.get());
    }

    @Override
    public void onDisable() {
        active = false;
        trackedPlayers.clear();
    }

    @Override
    public void onWorldLeave() {
        activeOwner = "";
        active = false;
        trackedPlayers.clear();
    }

    @Override
    public void onPlayerJoin(PlayerEntity player) {
        if (!isEnabled() || !active || !changeOthersSkin.get() || player == null) {
            return;
        }
        if (player != MinecraftClient.getInstance().getPlayer()
                && trackedPlayers.size() < MAX_TRACKED_PLAYERS) {
            trackedPlayers.add(player.getUuid());
        }
    }

    @Override
    public void onPlayerLeave(PlayerEntity player) {
        if (player != null) {
            trackedPlayers.remove(player.getUuid());
        }
    }

    public String getSkinOwner() {
        return activeOwner;
    }

    public boolean isSkinOverrideActive() {
        return isEnabled() && active;
    }

    public boolean shouldChangeOwnSkin() {
        return isSkinOverrideActive() && changeOwnSkin.get();
    }

    public boolean shouldChangeOthersSkin(PlayerEntity player) {
        return isSkinOverrideActive() && changeOthersSkin.get() && player != null
                && player != MinecraftClient.getInstance().getPlayer();
    }

    public int getTrackedPlayerCount() {
        return trackedPlayers.size();
    }

    private String configuredOwner() {
        String value = skinOwner.get();
        return value == null ? "" : value.trim();
    }
}
