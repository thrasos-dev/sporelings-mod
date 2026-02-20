package net.pixeldreamstudios.mobs_of_mythology.sporelings.client;

import com.google.common.collect.Maps;
import java.util.Map;
import mod.azure.azurelib.common.api.client.renderer.GeoEntityRenderer;
import net.minecraft.Util;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.entity.SporelingEntity;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.entity.SporelingVariant;

public class SporelingRenderer extends GeoEntityRenderer<SporelingEntity> {
    public static final Map<SporelingVariant, ResourceLocation> LOCATION_BY_VARIANT =
        Util.make(
            Maps.newEnumMap(SporelingVariant.class),
            (map) -> {
                map.put(
                    SporelingVariant.RED,
                    ResourceLocation.fromNamespaceAndPath(
                        MythSporelings.MOD_ID, "textures/entity/sporeling/sporeling_red.png"));
                map.put(
                    SporelingVariant.BROWN,
                    ResourceLocation.fromNamespaceAndPath(
                        MythSporelings.MOD_ID, "textures/entity/sporeling/sporeling_brown.png"));
            });

    public SporelingRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new SporelingModel());
        this.shadowRadius = 0.32f;
    }

    @Override
    public ResourceLocation getTextureLocation(SporelingEntity animatable) {
        return LOCATION_BY_VARIANT.get(animatable.getVariant());
    }
}
