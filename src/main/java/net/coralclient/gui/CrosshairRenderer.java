package net.coralclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.coralclient.config.CoralConfig;
import net.coralclient.config.ConfigManager;
import net.coralclient.util.CoralColors;

/**
 * Renders the custom coral crosshair (static dot or a precise ring) in place of
 * the vanilla crosshair. Driven from {@code InGameHudMixin}.
 */
public final class CrosshairRenderer {

    private CrosshairRenderer() {
    }

    public static void render(DrawContext context) {
        CoralConfig config = ConfigManager.get();
        int cx = context.getScaledWindowWidth() / 2;
        int cy = context.getScaledWindowHeight() / 2;
        float scale = Math.max(0.5f, config.crosshairScale);
        int color = CoralColors.PRIMARY_CORAL;

        if (config.crosshairStyle == CoralConfig.CrosshairStyle.DOT) {
            int half = Math.max(1, Math.round(1.5f * scale));
            context.fill(cx - half, cy - half, cx + half, cy + half, color);
        } else {
            int radius = Math.max(2, Math.round(4 * scale));
            int thickness = Math.max(1, Math.round(scale));
            // Top / bottom / left / right ring segments (square ring outline).
            context.fill(cx - radius, cy - radius, cx + radius, cy - radius + thickness, color);
            context.fill(cx - radius, cy + radius - thickness, cx + radius, cy + radius, color);
            context.fill(cx - radius, cy - radius, cx - radius + thickness, cy + radius, color);
            context.fill(cx + radius - thickness, cy - radius, cx + radius, cy + radius, color);
        }
    }
}
