package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudModule;
import net.coralclient.util.CoralColors;

/**
 * Renders a W/A/S/D + SPACE + LMB/RMB keystroke grid. Keys fade to a coral
 * highlight while held and fade back to semi-transparent black when released.
 */
public class KeystrokesModule implements HudModule {

    private static final int BOX = 20;
    private static final int GAP = 2;
    private static final float FADE_SPEED = 0.18f;

    // Animation progress (0 released -> 1 held) for each key.
    private float wAnim, aAnim, sAnim, dAnim, spaceAnim, lmbAnim, rmbAnim;

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().keystrokesHud;
    }

    @Override
    public void render(DrawContext context, MinecraftClient client, float tickDelta) {
        int gridWidth = 3 * BOX + 2 * GAP;
        int baseX = 12;
        int baseY = context.getScaledWindowHeight() - (4 * BOX + 3 * GAP) - 40;

        wAnim = approach(wAnim, client.options.forwardKey.isPressed());
        aAnim = approach(aAnim, client.options.leftKey.isPressed());
        sAnim = approach(sAnim, client.options.backKey.isPressed());
        dAnim = approach(dAnim, client.options.rightKey.isPressed());
        spaceAnim = approach(spaceAnim, client.options.jumpKey.isPressed());
        lmbAnim = approach(lmbAnim, client.options.attackKey.isPressed());
        rmbAnim = approach(rmbAnim, client.options.useKey.isPressed());

        int col0 = baseX;
        int col1 = baseX + BOX + GAP;
        int col2 = baseX + 2 * (BOX + GAP);
        int row0 = baseY;
        int row1 = baseY + BOX + GAP;
        int row2 = baseY + 2 * (BOX + GAP);
        int row3 = baseY + 3 * (BOX + GAP);

        drawKey(context, client, col1, row0, BOX, BOX, "W", wAnim);
        drawKey(context, client, col0, row1, BOX, BOX, "A", aAnim);
        drawKey(context, client, col1, row1, BOX, BOX, "S", sAnim);
        drawKey(context, client, col2, row1, BOX, BOX, "D", dAnim);
        drawKey(context, client, col0, row2, gridWidth, BOX, "SPACE", spaceAnim);

        int halfWidth = (gridWidth - GAP) / 2;
        drawKey(context, client, col0, row3, halfWidth, BOX, "LMB", lmbAnim);
        drawKey(context, client, col0 + halfWidth + GAP, row3, halfWidth, BOX, "RMB", rmbAnim);
    }

    private float approach(float current, boolean held) {
        float target = held ? 1.0f : 0.0f;
        if (current < target) {
            return Math.min(target, current + FADE_SPEED);
        } else if (current > target) {
            return Math.max(target, current - FADE_SPEED);
        }
        return current;
    }

    private void drawKey(DrawContext context, MinecraftClient client, int x, int y, int w, int h,
                         String label, float anim) {
        int fill = CoralColors.lerp(CoralColors.HUD_BACKGROUND, CoralColors.HUD_CORAL_HIGHLIGHT, anim);
        int textColor = CoralColors.lerp(CoralColors.TEXT_WHITE, CoralColors.BACKGROUND_BLACK, anim);

        context.fill(x, y, x + w, y + h, fill);
        // Thin coral border.
        int border = CoralColors.withAlpha(CoralColors.PRIMARY_CORAL, 160);
        context.fill(x, y, x + w, y + 1, border);
        context.fill(x, y + h - 1, x + w, y + h, border);
        context.fill(x, y, x + 1, y + h, border);
        context.fill(x + w - 1, y, x + w, y + h, border);

        int textWidth = client.textRenderer.getWidth(label);
        int textX = x + (w - textWidth) / 2;
        int textY = y + (h - client.textRenderer.fontHeight) / 2 + 1;
        context.drawTextWithShadow(client.textRenderer, label, textX, textY, textColor);
    }
}
