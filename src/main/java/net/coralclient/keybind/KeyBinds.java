package net.coralclient.keybind;

import net.minecraft.client.util.InputUtil;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.coralclient.config.ConfigManager;
import net.coralclient.gui.CoralConfigScreen;
import net.coralclient.hud.ToggleManager;
import org.lwjgl.glfw.GLFW;

/**
 * Registers and dispatches Coral Client key bindings.
 */
public final class KeyBinds {

    private static final String CATEGORY = "key.categories.coralclient";

    public static KeyBinding zoomKey;
    public static KeyBinding toggleSprintKey;
    public static KeyBinding toggleSneakKey;
    public static KeyBinding settingsKey;

    private KeyBinds() {
    }

    public static void register() {
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.coralclient.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, CATEGORY));
        toggleSprintKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.coralclient.toggle_sprint", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_J, CATEGORY));
        toggleSneakKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.coralclient.toggle_sneak", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, CATEGORY));
        settingsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.coralclient.settings", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_O, CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(KeyBinds::onEndTick);
    }

    private static void onEndTick(MinecraftClient client) {
        while (toggleSprintKey.wasPressed()) {
            ToggleManager.toggleSprint();
        }
        while (toggleSneakKey.wasPressed()) {
            ToggleManager.toggleSneak();
        }
        while (settingsKey.wasPressed()) {
            if (client.player != null) {
                client.setScreen(CoralConfigScreen.create(client.currentScreen));
            }
        }

        // Keep persisted toggle flags in sync with config switches: when a
        // feature is disabled in config, its active toggle must clear.
        if (!ConfigManager.get().toggleSprint) {
            ToggleManager.setSprintActive(false);
        }
        if (!ConfigManager.get().toggleSneak) {
            ToggleManager.setSneakActive(false);
        }
    }
}
