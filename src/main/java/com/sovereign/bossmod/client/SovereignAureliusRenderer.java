package com.sovereign.bossmod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.sovereign.bossmod.entity.SovereignAureliusEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SovereignAureliusRenderer extends GeoEntityRenderer<SovereignAureliusEntity> {
    public SovereignAureliusRenderer(EntityRendererProvider.Context context) {
        super(context, new SovereignAureliusModel());
        this.shadowRadius = 0.88F;
    }

    @Override
    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack, SovereignAureliusEntity animatable,
                                    software.bernie.geckolib.cache.object.BakedGeoModel model, boolean isReRender,
                                    float partialTick, int packedLight, int packedOverlay) {
        float divineScale = 1.35F;
        super.scaleModelForRender(divineScale, divineScale, poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
    }
}
