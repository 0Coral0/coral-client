package net.coralclient.mixin;

import net.minecraft.client.option.KeyBinding;
import net.coralclient.hud.ToggleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Hook: reports the sprint/sneak key as pressed while a persistent toggle is
 * active. Decision logic lives in {@link ToggleManager}.
 */
@Mixin(KeyBinding.class)
public abstract class KeyBindingMixin {

    @Inject(method = "isPressed", at = @At("HEAD"), cancellable = true)
    private void coral$forceToggle(CallbackInfoReturnable<Boolean> cir) {
        if (ToggleManager.shouldForce((KeyBinding) (Object) this)) {
            cir.setReturnValue(true);
        }
    }
}
