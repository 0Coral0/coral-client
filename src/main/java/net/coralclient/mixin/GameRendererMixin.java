package net.coralclient.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.coralclient.hud.ZoomManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Hook: applies the smooth-zoom field-of-view adjustment. Interpolation lives
 * in {@link ZoomManager}.
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void coral$zoom(Camera camera, float tickDelta, boolean changingFov,
                            CallbackInfoReturnable<Double> cir) {
        double base = cir.getReturnValueD();
        double zoomed = ZoomManager.applyZoom(base);
        if (zoomed != base) {
            cir.setReturnValue(zoomed);
        }
    }
}
