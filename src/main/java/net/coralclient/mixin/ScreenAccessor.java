package net.coralclient.mixin;

import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

/**
 * Exposes the {@code drawables} list so the custom title screen can render its
 * widgets after taking over the render loop.
 */
@Mixin(Screen.class)
public interface ScreenAccessor {

    @Accessor("drawables")
    List<Drawable> getDrawables();
}
