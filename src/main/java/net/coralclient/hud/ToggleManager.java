package net.coralclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.coralclient.config.ConfigManager;

/**
 * Tracks persistent toggle-sprint / toggle-sneak state. The actual key press
 * forcing happens in {@code KeyBindingMixin} which queries
 * {@link #shouldForce(KeyBinding)}.
 */
public final class ToggleManager {

    private static boolean sprintActive;
    private static boolean sneakActive;

    private ToggleManager() {
    }

    public static void toggleSprint() {
        if (!ConfigManager.get().toggleSprint) {
            return;
        }
        sprintActive = !sprintActive;
    }

    public static void toggleSneak() {
        if (!ConfigManager.get().toggleSneak) {
            return;
        }
        sneakActive = !sneakActive;
    }

    public static void setSprintActive(boolean active) {
        sprintActive = active;
    }

    public static void setSneakActive(boolean active) {
        sneakActive = active;
    }

    public static boolean isSprintActive() {
        return sprintActive && ConfigManager.get().toggleSprint;
    }

    public static boolean isSneakActive() {
        return sneakActive && ConfigManager.get().toggleSneak;
    }

    /**
     * Whether the given key binding should be reported as pressed because of an
     * active toggle. Only forces input while the player is in-world and no
     * screen is open.
     */
    public static boolean shouldForce(KeyBinding binding) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.currentScreen != null) {
            return false;
        }
        if (binding == client.options.sprintKey) {
            return isSprintActive();
        }
        if (binding == client.options.sneakKey) {
            return isSneakActive();
        }
        return false;
    }
}
