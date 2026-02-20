package net.pixeldreamstudios.mobs_of_mythology.sporelings.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;

public final class MythSporelingsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MythSporelings.initClient();
    }
}
