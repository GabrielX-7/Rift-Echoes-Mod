package com.oai.riftechoes.client;

import com.oai.riftechoes.RiftEchoes;
import com.oai.riftechoes.entity.RiftStalker;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RiftStalkerRenderer extends MobRenderer<RiftStalker, RiftStalkerModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            RiftEchoes.MODID, "textures/entity/rift_stalker.png");

    public RiftStalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new RiftStalkerModel(context.bakeLayer(RiftStalkerModel.LAYER_LOCATION)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(RiftStalker entity) {
        return TEXTURE;
    }
}
