package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Direction;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudLine;
import net.coralclient.hud.TextHudModule;
import net.coralclient.util.CoralColors;

import java.util.Collections;
import java.util.List;

/**
 * Renders the player's block position and facing direction, e.g.
 * {@code XYZ: 240, 64, -1120 (North)}.
 */
public class CoordinatesModule implements TextHudModule {

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().coordinatesHud;
    }

    @Override
    public List<HudLine> getLines(MinecraftClient client) {
        if (client.player == null) {
            return Collections.emptyList();
        }
        int x = client.player.getBlockX();
        int y = client.player.getBlockY();
        int z = client.player.getBlockZ();
        String text = "XYZ: " + x + ", " + y + ", " + z + " (" + cardinal(client) + ")";
        return Collections.singletonList(new HudLine(text, CoralColors.TEXT_WHITE));
    }

    private String cardinal(MinecraftClient client) {
        Direction facing = client.player.getHorizontalFacing();
        return switch (facing) {
            case NORTH -> "North";
            case SOUTH -> "South";
            case EAST -> "East";
            case WEST -> "West";
            default -> facing.asString();
        };
    }
}
