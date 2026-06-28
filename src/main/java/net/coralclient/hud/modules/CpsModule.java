package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.ClickManager;
import net.coralclient.hud.HudLine;
import net.coralclient.hud.TextHudModule;
import net.coralclient.util.CoralColors;

import java.util.Collections;
import java.util.List;

/**
 * Renders left/right clicks-per-second, e.g. {@code CPS: 8 | 3}.
 */
public class CpsModule implements TextHudModule {

    private int lastLeft = -1;
    private int lastRight = -1;
    private String cachedText = "";

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().cpsTracker;
    }

    @Override
    public List<HudLine> getLines(MinecraftClient client) {
        int left = ClickManager.getLeftCps();
        int right = ClickManager.getRightCps();
        if (left != lastLeft || right != lastRight) {
            lastLeft = left;
            lastRight = right;
            cachedText = "CPS: " + left + " | " + right;
        }
        return Collections.singletonList(new HudLine(cachedText, CoralColors.TEXT_WHITE));
    }
}
