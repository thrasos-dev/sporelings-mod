package net.pixeldreamstudios.mobs_of_mythology.sporelings.client;

import mod.azure.azurelib.common.api.client.model.GeoModel;
import net.minecraft.resources.ResourceLocation;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.MythSporelings;
import net.pixeldreamstudios.mobs_of_mythology.sporelings.entity.SporelingEntity;

public class SporelingModel extends GeoModel<SporelingEntity> {

    @Override
    public ResourceLocation getModelResource(SporelingEntity object) {
        return ResourceLocation.fromNamespaceAndPath(
            MythSporelings.MOD_ID, "geo/entity/sporeling.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SporelingEntity object) {
        return SporelingRenderer.LOCATION_BY_VARIANT.get(object.getVariant());
    }

    @Override
    public ResourceLocation getAnimationResource(SporelingEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(
            MythSporelings.MOD_ID, "animations/entity/sporeling.animation.json");
    }
}
