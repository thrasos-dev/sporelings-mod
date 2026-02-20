package net.pixeldreamstudios.mobs_of_mythology.sporelings.neoforge;

import dev.architectury.utils.EnvExecutor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;

@Mod(MythSporelings.MOD_ID)
public final class MythSporelingsNeoForge {
    public MythSporelingsNeoForge() {
        MythSporelings.init();
        EnvExecutor.runInEnv(Dist.CLIENT, () -> MythSporelings::initClient);
    }
}
