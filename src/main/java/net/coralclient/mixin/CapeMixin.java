package net.coralclient.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Identifier;
import net.coralclient.cape.CapeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Hook: redirects the cape texture to Coral Client's local resource for the
 * eligible player(s). All logic lives in {@link CapeManager}.
 */
@Mixin(AbstractClientPlayerEntity.class)
public abstract class CapeMixin {

    @Inject(method = "getCapeTexture", at = @At("HEAD"), cancellable = true)
    private void coral$cape(CallbackInfoReturnable<Identifier> cir) {
        AbstractClientPlayerEntity self = (AbstractClientPlayerEntity) (Object) this;
        if (CapeManager.shouldApply(self.getUuid())) {
            cir.setReturnValue(CapeManager.CAPE_TEXTURE);
        }
    }
}
