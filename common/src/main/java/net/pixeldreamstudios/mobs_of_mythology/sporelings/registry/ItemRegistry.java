package net.pixeldreamstudios.mobs_of_mythology.sporelings.registry;

import dev.architectury.core.item.ArchitecturySpawnEggItem;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(MythSporelings.MOD_ID, Registries.ITEM);

    public static final RegistrySupplier<Item> SPORELING_SPAWN_EGG =
        ITEMS.register(
            "sporeling_spawn_egg",
            () ->
                new ArchitecturySpawnEggItem(
                    EntityRegistry.SPORELING,
                    0xE53935,
                    0xFEFEFE,
                    new Item.Properties().arch$tab(TabRegistry.TAB)));

    public static void init() {
        ITEMS.register();
    }
}
