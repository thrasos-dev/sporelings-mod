package net.pixeldreamstudios.mobs_of_mythology.sporelings.registry;

import dev.architectury.registry.level.biome.BiomeModifications;
import dev.architectury.registry.level.entity.EntityAttributeRegistry;
import dev.architectury.registry.level.entity.SpawnPlacementsRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.Heightmap;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.entity.SporelingEntity;

public class EntityRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(MythSporelings.MOD_ID, Registries.ENTITY_TYPE);

    public static final RegistrySupplier<EntityType<SporelingEntity>> SPORELING =
        ENTITIES.register(
            "sporeling",
            () ->
                EntityType.Builder.of(SporelingEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 0.8f)
                    .build(
                        ResourceLocation.fromNamespaceAndPath(MythSporelings.MOD_ID, "sporeling")
                            .toString()));

    private static void initSpawns() {
        SpawnPlacementsRegistry.register(
            EntityRegistry.SPORELING,
            SpawnPlacementTypes.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            PathfinderMob::checkMobSpawnRules);
        BiomeModifications.addProperties(
            b -> b.hasTag(TagRegistry.SPORELING_BIOMES),
            (ctx, b) ->
                b.getSpawnProperties()
                    .addSpawn(
                        MobCategory.CREATURE,
                        new MobSpawnSettings.SpawnerData(
                            SPORELING.get(), MythSporelings.config.sporelingSpawnWeight, 4, 6)));
    }

    private static void initAttributes() {
        EntityAttributeRegistry.register(SPORELING, SporelingEntity::createAttributes);
    }

    public static void init() {
        ENTITIES.register();
        initAttributes();
        initSpawns();
    }
}
