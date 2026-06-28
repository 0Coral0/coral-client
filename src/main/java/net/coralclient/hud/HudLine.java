package net.coralclient.hud;

/**
 * A single line of HUD text with its ARGB color. Pre-built by modules so the
 * render loop avoids allocating new strings each frame where possible.
 */
public record HudLine(String text, int color) {
}
