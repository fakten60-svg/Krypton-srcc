package com.krypton.clean.hud;

import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.gui.Theme;
import com.krypton.clean.modules.Module;

import java.util.List;

/**
 * Per-frame HUD data bundle.
 *
 * Confidence: inferred
 */
public record HudContext(MinecraftClient client, List<Module> modules, Theme theme, float tickDelta) {
}
