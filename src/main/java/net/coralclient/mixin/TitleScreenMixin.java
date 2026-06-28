package net.coralclient.mixin;

import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import net.coralclient.config.ConfigManager;
import net.coralclient.gui.CoralMainMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hook: replaces the vanilla title screen with the Coral Client main menu. All
 * layout/rendering lives in {@link CoralMainMenu}; the mixin only wires the
 * engine hooks (widget setup + render takeover).
 */
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void coral$init(CallbackInfo ci) {
        if (!ConfigManager.get().customMainMenu) {
            return;
        }
        this.clearChildren();
        CoralMainMenu.buildButtons(this, this.width, this.height, this::addDrawableChild);
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void coral$render(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (!ConfigManager.get().customMainMenu) {
            return;
        }
        CoralMainMenu.renderBackground(context, this.width, this.height, ConfigManager.get().menuParticles);
        CoralMainMenu.renderTitle(context, this.textRenderer, this.width, this.height);

        for (Drawable drawable : ((ScreenAccessor) this).getDrawables()) {
            drawable.render(context, mouseX, mouseY, delta);
        }
        ci.cancel();
    }
}
