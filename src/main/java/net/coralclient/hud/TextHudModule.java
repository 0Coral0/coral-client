package net.coralclient.hud;

import net.minecraft.client.MinecraftClient;

import java.util.List;

/**
 * A HUD module rendered as one or more stacked lines of text in the top-left
 * readout column.
 */
public interface TextHudModule {

    boolean isEnabled();

    /** @return the text lines to render this frame (top to bottom). */
    List<HudLine> getLines(MinecraftClient client);
}
