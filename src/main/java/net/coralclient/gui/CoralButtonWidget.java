package net.coralclient.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Text;
import net.coralclient.util.CoralColors;
import net.coralclient.util.RenderUtil;

/**
 * A custom themed menu button. Default state uses a dark fill with a coral
 * rounded border; hovering animates a lighter fill, a glowing border and a
 * slight up/right text shift.
 */
public class CoralButtonWidget extends PressableWidget {

    private final Runnable action;
    private float hoverAnim;

    public CoralButtonWidget(int x, int y, int width, int height, Text message, Runnable action) {
        super(x, y, width, height, message);
        this.action = action;
    }

    @Override
    public void onPress() {
        action.run();
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        boolean hovered = isHovered();
        float target = hovered ? 1.0f : 0.0f;
        // Frame-rate independent enough for menu use.
        if (hoverAnim < target) {
            hoverAnim = Math.min(target, hoverAnim + 0.15f);
        } else if (hoverAnim > target) {
            hoverAnim = Math.max(target, hoverAnim - 0.15f);
        }

        int fill = CoralColors.lerp(CoralColors.ACCENT_DARK, CoralColors.ACCENT_HOVER, hoverAnim);
        RenderUtil.roundedRect(context, getX(), getY(), getWidth(), getHeight(), fill);

        int borderAlpha = (int) (150 + 105 * hoverAnim);
        int border = CoralColors.withAlpha(CoralColors.PRIMARY_CORAL, borderAlpha);
        RenderUtil.roundedBorder(context, getX(), getY(), getWidth(), getHeight(), border);

        // Soft coral glow ring when hovered.
        if (hoverAnim > 0.01f) {
            int glow = CoralColors.withAlpha(CoralColors.PRIMARY_CORAL, (int) (50 * hoverAnim));
            RenderUtil.roundedBorder(context, getX() - 1, getY() - 1, getWidth() + 2, getHeight() + 2, glow);
        }

        TextRendererHolder holder = TextRendererHolder.get();
        int shiftX = (int) (2 * hoverAnim);
        int shiftY = (int) (1 * hoverAnim);
        int textColor = CoralColors.lerp(CoralColors.TEXT_WHITE, CoralColors.PRIMARY_CORAL, hoverAnim);
        int centerX = getX() + getWidth() / 2 + shiftX;
        int textY = getY() + (getHeight() - holder.fontHeight()) / 2 - shiftY;
        context.drawCenteredTextWithShadow(holder.renderer(), getMessage(), centerX, textY, textColor);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {
        appendDefaultNarrations(builder);
    }

    /** Tiny accessor so the widget can reach the active text renderer. */
    private record TextRendererHolder(net.minecraft.client.font.TextRenderer renderer) {
        static TextRendererHolder get() {
            return new TextRendererHolder(MinecraftClient.getInstance().textRenderer);
        }

        int fontHeight() {
            return renderer.fontHeight;
        }
    }
}
