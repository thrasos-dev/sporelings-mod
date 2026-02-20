package net.pixeldreamstudios.mobs_of_mythology.sporelings.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;

public record TagRegistry() {
    public static TagKey<Biome> SPORELING_BIOMES =
        TagKey.create(
            Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(MythSporelings.MOD_ID, "sporelings_spawn_in"));
}
