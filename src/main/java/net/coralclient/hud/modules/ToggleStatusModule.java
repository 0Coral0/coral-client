package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudLine;
import net.coralclient.hud.TextHudModule;
import net.coralclient.hud.ToggleManager;
import net.coralclient.util.CoralColors;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows toggle-sprint / toggle-sneak status indicators while they are active,
 * e.g. {@code [Sprinting - Toggled]}.
 */
public class ToggleStatusModule implements TextHudModule {

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().toggleSprint || ConfigManager.get().toggleSneak;
    }

    @Override
    public List<HudLine> getLines(MinecraftClient client) {
        List<HudLine> lines = new ArrayList<>(2);
        if (ToggleManager.isSprintActive()) {
            lines.add(new HudLine("[Sprinting - Toggled]", CoralColors.PRIMARY_CORAL));
        }
        if (ToggleManager.isSneakActive()) {
            lines.add(new HudLine("[Sneaking - Toggled]", CoralColors.PRIMARY_CORAL));
        }
        return lines;
    }
}
