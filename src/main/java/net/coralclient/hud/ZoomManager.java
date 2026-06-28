package net.coralclient.hud;

import net.coralclient.config.ConfigManager;
import net.coralclient.keybind.KeyBinds;

/**
 * Drives the OptiFine-style smooth zoom. The current progress is interpolated
 * per frame with a smooth-step curve and consumed by {@code GameRendererMixin}
 * when computing the field of view.
 */
public final class ZoomManager {

    /** 0.0 = no zoom, 1.0 = fully zoomed. */
    private static float progress;
    private static long lastFrameNanos = System.nanoTime();

    private ZoomManager() {
    }

    public static boolean isZooming() {
        return ConfigManager.get().smoothZoom
                && KeyBinds.zoomKey != null
                && KeyBinds.zoomKey.isPressed();
    }

    /** Advances the smooth zoom progress based on elapsed real time. */
    public static void update() {
        long now = System.nanoTime();
        float dt = (now - lastFrameNanos) / 1_000_000_000.0f;
        lastFrameNanos = now;
        // Clamp dt to avoid jumps after pauses.
        dt = Math.min(dt, 0.1f);

        float target = isZooming() ? 1.0f : 0.0f;
        // ~6x per second transition speed feels smooth without lag.
        float speed = 6.0f * dt;
        if (progress < target) {
            progress = Math.min(target, progress + speed);
        } else if (progress > target) {
            progress = Math.max(target, progress - speed);
        }
    }

    /**
     * Applies the zoom to a base field of view value.
     *
     * @param baseFov vanilla field of view
     * @return the (possibly reduced) field of view
     */
    public static double applyZoom(double baseFov) {
        if (progress <= 0.0001f) {
            return baseFov;
        }
        float eased = smoothStep(progress);
        double target = ConfigManager.get().zoomFov;
        return baseFov + (target - baseFov) * eased;
    }

    private static float smoothStep(float t) {
        t = Math.max(0.0f, Math.min(1.0f, t));
        return t * t * (3.0f - 2.0f * t);
    }
}
