package net.pixeldreamstudios.mobs_of_mythology.sporelings;

import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import mod.azure.azurelib.common.internal.common.AzureLib;
import mod.azure.azurelib.common.internal.common.AzureLibMod;
import mod.azure.azurelib.common.internal.common.config.format.ConfigFormats;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.client.SporelingRenderer;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MythSporelings {
    public static final String MOD_ID = "myth_sporelings";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static MythSporelingsConfig config;

    public static void init() {
        AzureLib.initialize();
        config = AzureLibMod.registerConfig(MythSporelingsConfig.class, ConfigFormats.properties()).getConfigInstance();
        EntityRegistry.init();
        ItemRegistry.init();
        TabRegistry.init();
    }

    public static void initClient() {
        EntityRendererRegistry.register(EntityRegistry.SPORELING, SporelingRenderer::new);
    }
}
