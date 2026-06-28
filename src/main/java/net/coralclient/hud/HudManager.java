package net.coralclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.modules.ArmorStatusModule;
import net.coralclient.hud.modules.CoordinatesModule;
import net.coralclient.hud.modules.CpsModule;
import net.coralclient.hud.modules.FpsModule;
import net.coralclient.hud.modules.KeystrokesModule;
import net.coralclient.hud.modules.PotionStatusModule;
import net.coralclient.hud.modules.ToggleStatusModule;
import net.coralclient.util.CoralColors;

import java.util.ArrayList;
import java.util.List;

/**
 * Owns and renders every HUD module. Text readouts anchored to the top-left are
 * laid out automatically so they stack without overlapping; richer overlays
 * position themselves.
 */
public final class HudManager {

    private static final List<TextHudModule> TOP_LEFT_STACK = new ArrayList<>();
    private static final List<HudModule> FREE_MODULES = new ArrayList<>();

    private HudManager() {
    }

    public static void init() {
        // Stacked, top-left text readouts.
        TOP_LEFT_STACK.add(new FpsModule());
        TOP_LEFT_STACK.add(new CpsModule());
        TOP_LEFT_STACK.add(new CoordinatesModule());
        TOP_LEFT_STACK.add(new ToggleStatusModule());

        // Self-positioned overlays.
        FREE_MODULES.add(new KeystrokesModule());
        FREE_MODULES.add(new ArmorStatusModule());
        FREE_MODULES.add(new PotionStatusModule());
    }

    public static void render(DrawContext context, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();

        // Per-frame zoom interpolation.
        ZoomManager.update();

        if (client.options.hudHidden || client.player == null) {
            return;
        }

        renderTopLeftStack(context, client);

        for (HudModule module : FREE_MODULES) {
            if (module.isEnabled()) {
                module.render(context, client, tickDelta);
            }
        }
    }

    private static void renderTopLeftStack(DrawContext context, MinecraftClient client) {
        int padX = ConfigManager.get().hudPaddingX;
        int y = ConfigManager.get().hudPaddingY;
        int lineHeight = client.textRenderer.fontHeight + 4;

        for (TextHudModule module : TOP_LEFT_STACK) {
            if (!module.isEnabled()) {
                continue;
            }
            List<HudLine> lines = module.getLines(client);
            for (HudLine line : lines) {
                int textWidth = client.textRenderer.getWidth(line.text());
                // Subtle background plate behind each line.
                context.fill(padX - 2, y - 2, padX + textWidth + 2, y + client.textRenderer.fontHeight + 1,
                        CoralColors.HUD_BACKGROUND);
                context.drawTextWithShadow(client.textRenderer, line.text(), padX, y, line.color());
                y += lineHeight;
            }
        }
    }
}
