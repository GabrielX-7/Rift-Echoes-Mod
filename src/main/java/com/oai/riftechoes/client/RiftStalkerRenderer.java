package com.oai.riftechoes.client;

import com.oai.riftechoes.RiftEchoes;
import com.oai.riftechoes.entity.RiftStalker;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class RiftStalkerRenderer extends HumanoidMobRenderer<RiftStalker, HumanoidModel<RiftStalker>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            RiftEchoes.MODID, "textures/entity/rift_stalker.png"
    );

    public RiftStalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.55F);
    }

    @Override
    public ResourceLocation getTextureLocation(RiftStalker entity) {
        return TEXTURE;
    }
}
