package com.krypton.clean.modules.misc;

import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.PlayerEntity;
import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;

/**
 * Krypton module: Name Protect
 * Original native class: dev.krypton.6y
 * Category: Misc
 * Confidence: inferred
 */
public final class NameProtect extends Module {
    private final TextSetting keybind = new TextSetting("Keybind", "");
    // Hides other players' nametags
    private final BoolSetting hideOthersNames = new BoolSetting("Hide Others Names", false);

    private String protectedName = "";
    private String replacementName = "";
    private boolean rewriting;

    public NameProtect() {
        super("Name Protect", "Replaces your name with given one.", Category.MISC);
        registerSettings(keybind, hideOthersNames);
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            protectedName = "";
            replacementName = "";
            return;
        }
        PlayerEntity player = MinecraftClient.getInstance().getPlayer();
        if (player == null) {
            return;
        }
        protectedName = player.getName() == null ? "" : player.getName();
        String alias = configuredName();
        replacementName = alias.isEmpty() ? protectedName : alias;
    }

    @Override
    public void onChat(ChatEvent event) {
        if (!isEnabled() || rewriting || event == null || event.isCommand()) {
            return;
        }
        String alias = configuredName();
        if (alias.isEmpty()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.getPlayer();
        if (player == null) {
            return;
        }
        String ownName = player.getName();
        String message = event.getMessage();
        if (ownName == null || ownName.isEmpty() || ownName.equalsIgnoreCase(alias) || message == null) {
            return;
        }
        if (!message.contains(ownName)) {
            return;
        }
        String replaced = message.replace(ownName, alias);
        if (replaced.equals(message)) {
            return;
        }
        event.setCancelled(true);
        rewriting = true;
        try {
            client.sendChat(replaced);
        } finally {
            rewriting = false;
        }
    }

    public String getProtectedName() {
        return protectedName;
    }

    public String getReplacementName() {
        return replacementName;
    }

    public boolean shouldHideName(PlayerEntity player) {
        if (!isEnabled() || !hideOthersNames.get() || player == null) {
            return false;
        }
        return player != MinecraftClient.getInstance().getPlayer();
    }

    private String configuredName() {
        String value = keybind.get();
        return value == null ? "" : value.trim();
    }
}
