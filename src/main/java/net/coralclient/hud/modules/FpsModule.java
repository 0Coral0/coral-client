package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudLine;
import net.coralclient.hud.TextHudModule;
import net.coralclient.util.CoralColors;

import java.util.Collections;
import java.util.List;

/**
 * Renders the current frames-per-second, e.g. {@code FPS: 144}.
 */
public class FpsModule implements TextHudModule {

    private int cachedFps = -1;
    private String cachedText = "";

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().fpsCounter;
    }

    @Override
    public List<HudLine> getLines(MinecraftClient client) {
        int fps = client.getCurrentFps();
        if (fps != cachedFps) {
            cachedFps = fps;
            cachedText = "FPS: " + fps;
        }
        return Collections.singletonList(new HudLine(cachedText, CoralColors.PRIMARY_CORAL));
    }
}
