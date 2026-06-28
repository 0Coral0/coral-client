package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.Sprite;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.text.Text;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudModule;
import net.coralclient.util.CoralColors;

import java.util.Collection;

/**
 * Renders active status effects (icon, name + amplifier, remaining time) down
 * the right side of the screen without needing the inventory open.
 */
public class PotionStatusModule implements HudModule {

    private static final int ENTRY_HEIGHT = 26;
    private static final int ICON_SIZE = 18;

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().potionStatus;
    }

    @Override
    public void render(DrawContext context, MinecraftClient client, float tickDelta) {
        if (client.player == null) {
            return;
        }
        Collection<StatusEffectInstance> effects = client.player.getStatusEffects();
        if (effects.isEmpty()) {
            return;
        }

        int iconX = context.getScaledWindowWidth() - ICON_SIZE - 4;
        int y = 6;

        for (StatusEffectInstance effect : effects) {
            Sprite sprite = client.getStatusEffectSpriteManager().getSprite(effect.getEffectType());
            context.drawSprite(iconX, y, 0, ICON_SIZE, ICON_SIZE, sprite);

            Text name = buildName(effect);
            Text timer = StatusEffectUtil.getDurationText(effect, 1.0f);

            int nameWidth = client.textRenderer.getWidth(name);
            int timerWidth = client.textRenderer.getWidth(timer);

            context.drawTextWithShadow(client.textRenderer, name,
                    iconX - 4 - nameWidth, y, CoralColors.PRIMARY_CORAL);
            context.drawTextWithShadow(client.textRenderer, timer,
                    iconX - 4 - timerWidth, y + client.textRenderer.fontHeight + 1,
                    CoralColors.TEXT_WHITE);

            y += ENTRY_HEIGHT;
        }
    }

    private Text buildName(StatusEffectInstance effect) {
        Text base = effect.getEffectType().getName();
        int amplifier = effect.getAmplifier();
        if (amplifier <= 0) {
            return base;
        }
        if (amplifier < 4) {
            // Vanilla potion potency translation (I..IV).
            return Text.translatable("potion.withAmplifier", base,
                    Text.translatable("potion.potency." + amplifier));
        }
        return Text.translatable("potion.withAmplifier", base, Text.literal(Integer.toString(amplifier + 1)));
    }
}
