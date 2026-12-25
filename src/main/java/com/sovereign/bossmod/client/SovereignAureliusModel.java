package com.sovereign.bossmod.client;

import com.sovereign.bossmod.entity.SovereignAureliusEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SovereignAureliusModel extends GeoModel<SovereignAureliusEntity> {
    @Override
    public ResourceLocation getModelResource(SovereignAureliusEntity entity) {
        return new ResourceLocation("sovereign_boss", "geo/sovereign_aurelius.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SovereignAureliusEntity entity) {
        return new ResourceLocation("sovereign_boss", "textures/entity/sovereign_aurelius.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SovereignAureliusEntity entity) {
        return new ResourceLocation("sovereign_boss", "animations/sovereign_aurelius.animation.json");
    }
}
