package net.pixeldreamstudios.mobs_of_mythology.sporelings.registry;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;

public class TabRegistry {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(MythSporelings.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> TAB =
        TABS.register("myth_sporelings_tab", () ->
            CreativeTabRegistry.create(
                Component.translatable("category.myth_sporelings"),
                () -> new ItemStack(ItemRegistry.SPORELING_SPAWN_EGG.get())));

    public static void init() {
        TABS.register();
    }
}
