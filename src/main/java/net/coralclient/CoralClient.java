package net.coralclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.coralclient.cape.CapeManager;
import net.coralclient.config.ConfigManager;
import net.coralclient.hud.HudManager;
import net.coralclient.keybind.KeyBinds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client entry point for Coral Client.
 *
 * <p>Mixins are kept strictly for engine hooks; all logic lives in the
 * managers wired up here.</p>
 */
public class CoralClient implements ClientModInitializer {

    public static final String MOD_ID = "coralclient";
    public static final Logger LOGGER = LoggerFactory.getLogger("Coral Client");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Coral Client");

        ConfigManager.load();
        CapeManager.init();
        KeyBinds.register();
        HudManager.init();

        HudRenderCallback.EVENT.register(HudManager::render);

        LOGGER.info("Coral Client ready");
    }
}
