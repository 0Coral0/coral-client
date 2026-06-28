package net.coralclient.cape;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import net.coralclient.CoralClient;
import net.coralclient.config.ConfigManager;

import java.util.Set;
import java.util.UUID;

/**
 * Decides which players receive the client-side Coral cape and exposes the cape
 * texture identifier. The actual hook lives in {@code CapeMixin}.
 */
public final class CapeManager {

    /** Local resource-pack texture, no premium Mojang API involved. */
    public static final Identifier CAPE_TEXTURE =
            new Identifier(CoralClient.MOD_ID, "textures/capes/coral_cape.png");

    /** Extra UUIDs that always get the cape (useful for testing). */
    private static final Set<UUID> FORCED_UUIDS = Set.of();

    private CapeManager() {
    }

    public static void init() {
        CoralClient.LOGGER.info("Cape manager initialized");
    }

    /**
     * @param uuid the player being rendered
     * @return true if the Coral cape should be shown for that player
     */
    public static boolean shouldApply(UUID uuid) {
        if (!ConfigManager.get().coralCape) {
            return false;
        }
        if (FORCED_UUIDS.contains(uuid)) {
            return true;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        return client.player != null && client.player.getUuid().equals(uuid);
    }
}
