package net.coralclient.gui;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.coralclient.config.CoralConfig;
import net.coralclient.config.ConfigManager;

/**
 * Builds the Cloth Config settings screen for Coral Client. Every option is
 * mirrored into the persisted {@link CoralConfig} and saved on close.
 */
public final class CoralConfigScreen {

    private CoralConfigScreen() {
    }

    public static Screen create(Screen parent) {
        CoralConfig config = ConfigManager.get();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.literal("Coral Settings"))
                .setSavingRunnable(ConfigManager::save);

        ConfigEntryBuilder eb = builder.entryBuilder();

        // ---- General ----
        ConfigCategory general = builder.getOrCreateCategory(Text.literal("General"));
        general.addEntry(eb.startBooleanToggle(Text.literal("Custom Main Menu"), config.customMainMenu)
                .setDefaultValue(true)
                .setSaveConsumer(v -> config.customMainMenu = v)
                .build());
        general.addEntry(eb.startBooleanToggle(Text.literal("Menu Particles"), config.menuParticles)
                .setDefaultValue(true)
                .setSaveConsumer(v -> config.menuParticles = v)
                .build());
        general.addEntry(eb.startBooleanToggle(Text.literal("Coral Cape"), config.coralCape)
                .setDefaultValue(true)
                .setSaveConsumer(v -> config.coralCape = v)
                .build());

        // ---- HUD ----
        ConfigCategory hud = builder.getOrCreateCategory(Text.literal("HUD"));
        hud.addEntry(eb.startBooleanToggle(Text.literal("FPS Counter"), config.fpsCounter)
                .setDefaultValue(true).setSaveConsumer(v -> config.fpsCounter = v).build());
        hud.addEntry(eb.startBooleanToggle(Text.literal("CPS Tracker"), config.cpsTracker)
                .setDefaultValue(true).setSaveConsumer(v -> config.cpsTracker = v).build());
        hud.addEntry(eb.startBooleanToggle(Text.literal("Keystrokes"), config.keystrokesHud)
                .setDefaultValue(true).setSaveConsumer(v -> config.keystrokesHud = v).build());
        hud.addEntry(eb.startBooleanToggle(Text.literal("Coordinates & Direction"), config.coordinatesHud)
                .setDefaultValue(true).setSaveConsumer(v -> config.coordinatesHud = v).build());
        hud.addEntry(eb.startBooleanToggle(Text.literal("Armor Status"), config.armorStatus)
                .setDefaultValue(true).setSaveConsumer(v -> config.armorStatus = v).build());
        hud.addEntry(eb.startBooleanToggle(Text.literal("Potion Status"), config.potionStatus)
                .setDefaultValue(true).setSaveConsumer(v -> config.potionStatus = v).build());

        // ---- Gameplay ----
        ConfigCategory gameplay = builder.getOrCreateCategory(Text.literal("Gameplay"));
        gameplay.addEntry(eb.startBooleanToggle(Text.literal("Toggle Sprint"), config.toggleSprint)
                .setDefaultValue(false).setSaveConsumer(v -> config.toggleSprint = v).build());
        gameplay.addEntry(eb.startBooleanToggle(Text.literal("Toggle Sneak"), config.toggleSneak)
                .setDefaultValue(false).setSaveConsumer(v -> config.toggleSneak = v).build());

        // ---- Crosshair ----
        ConfigCategory crosshair = builder.getOrCreateCategory(Text.literal("Crosshair"));
        crosshair.addEntry(eb.startBooleanToggle(Text.literal("Custom Crosshair"), config.customCrosshair)
                .setDefaultValue(false).setSaveConsumer(v -> config.customCrosshair = v).build());
        crosshair.addEntry(eb.startEnumSelector(Text.literal("Style"),
                        CoralConfig.CrosshairStyle.class, config.crosshairStyle)
                .setDefaultValue(CoralConfig.CrosshairStyle.DOT)
                .setSaveConsumer(v -> config.crosshairStyle = v)
                .build());
        crosshair.addEntry(eb.startFloatField(Text.literal("Scale"), config.crosshairScale)
                .setMin(0.5f).setMax(4.0f)
                .setDefaultValue(1.0f)
                .setSaveConsumer(v -> config.crosshairScale = v)
                .build());

        // ---- Zoom ----
        ConfigCategory zoom = builder.getOrCreateCategory(Text.literal("Zoom"));
        zoom.addEntry(eb.startBooleanToggle(Text.literal("Smooth Zoom"), config.smoothZoom)
                .setDefaultValue(true).setSaveConsumer(v -> config.smoothZoom = v).build());
        zoom.addEntry(eb.startFloatField(Text.literal("Zoom FOV"), config.zoomFov)
                .setMin(5.0f).setMax(70.0f)
                .setDefaultValue(30.0f)
                .setSaveConsumer(v -> config.zoomFov = v)
                .build());

        return builder.build();
    }
}
