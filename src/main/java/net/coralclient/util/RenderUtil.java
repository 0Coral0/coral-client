package net.coralclient.util;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

/**
 * Small drawing helpers shared by the custom GUI components.
 */
public final class RenderUtil {

    private RenderUtil() {
    }

    /** Fills a rectangle with 2px "rounded" corners. */
    public static void roundedRect(DrawContext ctx, int x, int y, int w, int h, int color) {
        int r = 2;
        ctx.fill(x + r, y, x + w - r, y + h, color);
        ctx.fill(x, y + r, x + r, y + h - r, color);
        ctx.fill(x + w - r, y + r, x + w, y + h - r, color);
    }

    /** Draws a 1px rounded border around the rectangle. */
    public static void roundedBorder(DrawContext ctx, int x, int y, int w, int h, int color) {
        int r = 2;
        ctx.fill(x + r, y, x + w - r, y + 1, color);
        ctx.fill(x + r, y + h - 1, x + w - r, y + h, color);
        ctx.fill(x, y + r, x + 1, y + h - r, color);
        ctx.fill(x + w - 1, y + r, x + w, y + h - r, color);
    }

    /**
     * Draws horizontally gradient-colored text, scaled about its centre.
     */
    public static void gradientText(DrawContext ctx, TextRenderer tr, String text,
                                    float centerX, float y, float scale, int colorA, int colorB) {
        MatrixStack matrices = ctx.getMatrices();
        float totalWidth = tr.getWidth(text) * scale;
        float cx = centerX - totalWidth / 2.0f;
        int len = text.length();
        for (int i = 0; i < len; i++) {
            String ch = String.valueOf(text.charAt(i));
            float t = len <= 1 ? 0.0f : (float) i / (len - 1);
            int color = CoralColors.lerp(colorA, colorB, t);
            matrices.push();
            matrices.translate(cx, y, 0);
            matrices.scale(scale, scale, 1.0f);
            ctx.drawText(tr, ch, 0, 0, color, true);
            matrices.pop();
            cx += tr.getWidth(ch) * scale;
        }
    }
}
