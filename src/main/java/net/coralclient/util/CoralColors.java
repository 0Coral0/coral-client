package net.coralclient.util;

/**
 * Central theme reference for Coral Client.
 * All colors are stored in ARGB format (0xAARRGGBB).
 */
public final class CoralColors {

    private CoralColors() {
    }

    /** Bright coral, the primary brand color (#FF7F50). */
    public static final int PRIMARY_CORAL = 0xFFFF7F50;

    /** Deep red-coral used for gradients (#E0533C). */
    public static final int SECONDARY_CORAL = 0xFFE0533C;

    /** Matte black background (#0F0F0F). */
    public static final int BACKGROUND_BLACK = 0xFF0F0F0F;

    /** Accent dark fill for buttons / panels (#161616). */
    public static final int ACCENT_DARK = 0xFF161616;

    /** Slightly lighter dark grey used for hover states (#222222). */
    public static final int ACCENT_HOVER = 0xFF222222;

    /** White text. */
    public static final int TEXT_WHITE = 0xFFFFFFFF;

    /** Semi-transparent black used as a HUD background. */
    public static final int HUD_BACKGROUND = 0x800F0F0F;

    /** Semi-transparent coral used for held keystroke highlight. */
    public static final int HUD_CORAL_HIGHLIGHT = 0xCCFF7F50;

    /**
     * Linearly interpolates between two ARGB colors.
     *
     * @param a     start color (ARGB)
     * @param b     end color (ARGB)
     * @param delta progress 0.0 -> 1.0
     * @return the blended ARGB color
     */
    public static int lerp(int a, int b, float delta) {
        delta = Math.max(0.0f, Math.min(1.0f, delta));
        int aa = (a >> 24) & 0xFF;
        int ar = (a >> 16) & 0xFF;
        int ag = (a >> 8) & 0xFF;
        int ab = a & 0xFF;
        int ba = (b >> 24) & 0xFF;
        int br = (b >> 16) & 0xFF;
        int bg = (b >> 8) & 0xFF;
        int bb = b & 0xFF;
        int na = (int) (aa + (ba - aa) * delta);
        int nr = (int) (ar + (br - ar) * delta);
        int ng = (int) (ag + (bg - ag) * delta);
        int nb = (int) (ab + (bb - ab) * delta);
        return (na << 24) | (nr << 16) | (ng << 8) | nb;
    }

    /**
     * Returns the given ARGB color with a replaced alpha component.
     *
     * @param color ARGB color
     * @param alpha new alpha 0-255
     * @return ARGB color with the supplied alpha
     */
    public static int withAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }
}
