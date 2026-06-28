package net.coralclient.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.coralclient.util.CoralColors;
import net.coralclient.util.RenderUtil;

import java.util.function.Consumer;

/**
 * Builds and renders the Coral Client main menu. The {@code TitleScreenMixin}
 * delegates entirely to these methods, keeping the mixin a thin hook.
 */
public final class CoralMainMenu {

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int SPACING = 24;

    private CoralMainMenu() {
    }

    public static void buildButtons(Screen parent, int width, int height, Consumer<ClickableWidget> adder) {
        MinecraftClient client = MinecraftClient.getInstance();
        int x = width / 2 - BUTTON_WIDTH / 2;
        int y = height / 2 - 20;

        adder.accept(new CoralButtonWidget(x, y, BUTTON_WIDTH, BUTTON_HEIGHT,
                Text.literal("Singleplayer"),
                () -> client.setScreen(new SelectWorldScreen(parent))));

        adder.accept(new CoralButtonWidget(x, y + SPACING, BUTTON_WIDTH, BUTTON_HEIGHT,
                Text.literal("Multiplayer"),
                () -> client.setScreen(new MultiplayerScreen(parent))));

        adder.accept(new CoralButtonWidget(x, y + SPACING * 2, BUTTON_WIDTH, BUTTON_HEIGHT,
                Text.literal("Options"),
                () -> client.setScreen(new OptionsScreen(parent, client.options))));

        // Highlighted dedicated Coral Settings button.
        adder.accept(new CoralButtonWidget(x, y + SPACING * 3, BUTTON_WIDTH, BUTTON_HEIGHT,
                Text.literal("Coral Settings"),
                () -> client.setScreen(CoralConfigScreen.create(parent))));

        adder.accept(new CoralButtonWidget(x, y + SPACING * 4, BUTTON_WIDTH, BUTTON_HEIGHT,
                Text.literal("Quit"),
                client::scheduleStop));
    }

    public static void renderBackground(DrawContext context, int width, int height, boolean particles) {
        // Solid matte black base.
        context.fill(0, 0, width, height, CoralColors.BACKGROUND_BLACK);
        // Subtle dark vertical gradient for depth.
        context.fillGradient(0, 0, width, height, 0x000F0F0F, 0x551A1010);

        if (particles) {
            CoralParticleBackground.get().render(context, width, height);
        }
    }

    public static void renderTitle(DrawContext context, TextRenderer tr, int width, int height) {
        float titleY = height * 0.14f;
        RenderUtil.gradientText(context, tr, "CORAL CLIENT", width / 2.0f, titleY, 3.0f,
                CoralColors.PRIMARY_CORAL, CoralColors.SECONDARY_CORAL);

        String subtitle = "Minecraft 1.20.1  \u2022  Fabric";
        int subWidth = tr.getWidth(subtitle);
        context.drawText(tr, subtitle, width / 2 - subWidth / 2,
                (int) (titleY + 30), CoralColors.withAlpha(CoralColors.PRIMARY_CORAL, 180), true);
    }
}
