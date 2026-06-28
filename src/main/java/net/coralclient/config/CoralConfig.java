package net.coralclient.config;

/**
 * Plain data object holding every user-configurable option for Coral Client.
 * Serialized to/from {@code .minecraft/config/coralclient.json} by
 * {@link ConfigManager}.
 */
public class CoralConfig {

    // ---- Custom main menu ----
    public boolean customMainMenu = true;
    public boolean menuParticles = true;

    // ---- Performance / HUD metrics ----
    public boolean fpsCounter = true;
    public boolean cpsTracker = true;
    public boolean keystrokesHud = true;
    public boolean coordinatesHud = true;

    // ---- Gameplay / QoL ----
    public boolean toggleSprint = false;
    public boolean toggleSneak = false;
    public boolean armorStatus = true;
    public boolean potionStatus = true;

    // ---- Crosshair ----
    public boolean customCrosshair = false;
    public CrosshairStyle crosshairStyle = CrosshairStyle.DOT;
    public float crosshairScale = 1.0f;

    // ---- Zoom ----
    public boolean smoothZoom = true;
    public float zoomFov = 30.0f;

    // ---- Cape ----
    public boolean coralCape = true;

    /** HUD element positions, indexed by module id. */
    public int hudPaddingX = 4;
    public int hudPaddingY = 4;

    public enum CrosshairStyle {
        DOT,
        RING
    }
}
