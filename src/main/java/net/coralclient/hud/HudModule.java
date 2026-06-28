package net.coralclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/**
 * A single rendered HUD overlay element.
 */
public interface HudModule {

    /** @return whether this module is currently enabled in config. */
    boolean isEnabled();

    /** Renders the module. Only called when {@link #isEnabled()} is true. */
    void render(DrawContext context, MinecraftClient client, float tickDelta);
}
