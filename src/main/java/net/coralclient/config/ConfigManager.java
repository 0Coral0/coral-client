package net.coralclient.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.coralclient.CoralClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loads, holds and persists the {@link CoralConfig}.
 *
 * <p>Configuration lives at {@code .minecraft/config/coralclient.json}. The
 * config is read once on client initialization and written whenever an option
 * changes (see {@link #save()}).</p>
 */
public final class ConfigManager {

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("coralclient.json");

    private static CoralConfig config = new CoralConfig();

    private ConfigManager() {
    }

    public static CoralConfig get() {
        return config;
    }

    /** Reads the config from disk, creating a default file if none exists. */
    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String json = Files.readString(CONFIG_PATH);
                CoralConfig loaded = GSON.fromJson(json, CoralConfig.class);
                if (loaded != null) {
                    config = loaded;
                }
            } catch (Exception e) {
                CoralClient.LOGGER.error("Failed to read coralclient.json, using defaults", e);
                config = new CoralConfig();
            }
        }
        // Always persist to materialize any newly added fields.
        save();
    }

    /** Writes the current config to disk. */
    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(config));
        } catch (IOException e) {
            CoralClient.LOGGER.error("Failed to save coralclient.json", e);
        }
    }
}
