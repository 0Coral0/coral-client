package net.coralclient.hud.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudModule;
import net.coralclient.util.CoralColors;

import java.util.List;

/**
 * Renders equipped armor (and the held item) vertically next to the hotbar,
 * each annotated with its exact remaining durability.
 */
public class ArmorStatusModule implements HudModule {

    @Override
    public boolean isEnabled() {
        return ConfigManager.get().armorStatus;
    }

    @Override
    public void render(DrawContext context, MinecraftClient client, float tickDelta) {
        if (client.player == null) {
            return;
        }

        List<ItemStack> armor = client.player.getInventory().armor;
        int slotSize = 18;
        int startX = context.getScaledWindowWidth() / 2 + 100;
        int bottomY = context.getScaledWindowHeight() - 22;

        // Render helmet -> boots top to bottom.
        int rendered = 0;
        for (int i = armor.size() - 1; i >= 0; i--) {
            ItemStack stack = armor.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            int y = bottomY - (armor.size() - rendered) * slotSize;
            renderEntry(context, client, stack, startX, y);
            rendered++;
        }
    }

    private void renderEntry(DrawContext context, MinecraftClient client, ItemStack stack, int x, int y) {
        context.drawItem(stack, x, y);
        context.drawItemInSlot(client.textRenderer, stack, x, y);

        if (stack.isDamageable()) {
            int remaining = stack.getMaxDamage() - stack.getDamage();
            String text = Integer.toString(remaining);
            context.drawTextWithShadow(client.textRenderer, text, x + 20, y + 4,
                    durabilityColor(stack));
        }
    }

    private int durabilityColor(ItemStack stack) {
        float ratio = 1.0f - (float) stack.getDamage() / stack.getMaxDamage();
        if (ratio > 0.5f) {
            return CoralColors.TEXT_WHITE;
        }
        if (ratio > 0.2f) {
            return CoralColors.PRIMARY_CORAL;
        }
        return 0xFFE0533C;
    }
}
