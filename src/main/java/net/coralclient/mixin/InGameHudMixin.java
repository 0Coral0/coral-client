package net.coralclient.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.coralclient.config.ConfigManager;
import net.coralclient.gui.CrosshairRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hook: replaces the vanilla crosshair with Coral Client's custom crosshair.
 * Drawing logic lives in {@link CrosshairRenderer}.
 */
@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void coral$crosshair(DrawContext context, CallbackInfo ci) {
        if (!ConfigManager.get().customCrosshair) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options.getPerspective().isFirstPerson()) {
            CrosshairRenderer.render(context);
        }
        ci.cancel();
    }
}
