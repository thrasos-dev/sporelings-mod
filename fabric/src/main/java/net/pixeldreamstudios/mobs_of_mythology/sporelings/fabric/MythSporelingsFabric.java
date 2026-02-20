package net.pixeldreamstudios.mobs_of_mythology.sporelings.fabric;

import net.fabricmc.api.ModInitializer;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;

public final class MythSporelingsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        MythSporelings.init();
    }
}
