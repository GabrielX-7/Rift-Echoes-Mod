package com.oai.riftechoes.client;

import com.oai.riftechoes.RiftEchoes;
import com.oai.riftechoes.entity.RiftStalker;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** A custom, non-humanoid silhouette for the Rift Stalker. */
public class RiftStalkerModel extends HierarchicalModel<RiftStalker> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(RiftEchoes.MODID, "rift_stalker"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart tail;

    public RiftStalkerModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -8.0F, -4.0F, 12.0F, 16.0F, 8.0F)
                .texOffs(0, 48).addBox(-8.0F, -5.0F, -2.0F, 2.0F, 10.0F, 4.0F)
                .texOffs(0, 48).addBox(6.0F, -5.0F, -2.0F, 2.0F, 10.0F, 4.0F)
                .texOffs(24, 48).addBox(-4.0F, 5.0F, -5.0F, 8.0F, 4.0F, 10.0F),
                PartPose.offset(0.0F, 10.0F, 0.0F));

        body.addOrReplaceChild("chest_core", CubeListBuilder.create()
                .texOffs(40, 32).addBox(-2.5F, -3.0F, -0.8F, 5.0F, 6.0F, 1.0F),
                PartPose.offset(0.0F, -1.0F, -4.15F));
        body.addOrReplaceChild("back_spines", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.0F, -7.0F, 2.0F, 2.0F, 8.0F, 5.0F)
                .texOffs(48, 16).addBox(-5.0F, -4.0F, 2.0F, 3.0F, 5.0F, 4.0F)
                .texOffs(48, 16).addBox(2.0F, -4.0F, 2.0F, 3.0F, 5.0F, 4.0F),
                PartPose.ZERO);

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-4.5F, -5.0F, -4.5F, 9.0F, 9.0F, 9.0F)
                .texOffs(24, 20).addBox(-3.5F, 2.0F, -5.0F, 7.0F, 3.0F, 6.0F)
                .texOffs(52, 32).addBox(-1.5F, -1.0F, -5.3F, 3.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -8.0F, -0.5F));
        head.addOrReplaceChild("left_horn", CubeListBuilder.create()
                .texOffs(40, 40).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                PartPose.offset(3.0F, -3.0F, 0.0F));
        head.addOrReplaceChild("right_horn", CubeListBuilder.create()
                .texOffs(40, 40).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                PartPose.offset(-3.0F, -3.0F, 0.0F));

        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-3.0F, -2.0F, -3.0F, 5.0F, 10.0F, 6.0F)
                .texOffs(0, 44).addBox(-3.5F, 6.0F, -4.0F, 6.0F, 7.0F, 7.0F)
                .texOffs(24, 40).addBox(-2.5F, 11.0F, -5.0F, 1.0F, 5.0F, 2.0F)
                .texOffs(24, 40).addBox(0.0F, 11.0F, -5.0F, 1.0F, 5.0F, 2.0F),
                PartPose.offset(-7.0F, -4.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 28).mirror().addBox(-2.0F, -2.0F, -3.0F, 5.0F, 10.0F, 6.0F)
                .texOffs(0, 44).mirror().addBox(-2.5F, 6.0F, -4.0F, 6.0F, 7.0F, 7.0F)
                .texOffs(24, 40).addBox(1.5F, 11.0F, -5.0F, 1.0F, 5.0F, 2.0F)
                .texOffs(24, 40).addBox(-1.0F, 11.0F, -5.0F, 1.0F, 5.0F, 2.0F),
                PartPose.offset(7.0F, -4.0F, 0.0F));

        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(28, 44).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 10.0F, 6.0F)
                .texOffs(44, 52).addBox(-3.5F, 8.0F, -5.0F, 7.0F, 3.0F, 8.0F),
                PartPose.offset(-3.0F, 16.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(28, 44).mirror().addBox(-3.0F, 0.0F, -3.0F, 6.0F, 10.0F, 6.0F)
                .texOffs(44, 52).mirror().addBox(-3.5F, 8.0F, -5.0F, 7.0F, 3.0F, 8.0F),
                PartPose.offset(3.0F, 16.0F, 0.0F));
        root.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(48, 40).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 4.0F, 10.0F)
                .texOffs(56, 48).addBox(-1.0F, 0.0F, 8.0F, 2.0F, 2.0F, 5.0F),
                PartPose.offset(0.0F, 10.0F, 4.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(RiftStalker entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);
        this.body.y = 10.0F + Mth.sin(ageInTicks * 0.12F) * 0.35F;
        this.body.zRot = Mth.cos(ageInTicks * 0.07F) * 0.035F;
        this.rightArm.xRot = Mth.cos(limbSwing * 0.62F + (float) Math.PI) * 0.75F * limbSwingAmount - 0.12F;
        this.leftArm.xRot = Mth.cos(limbSwing * 0.62F) * 0.75F * limbSwingAmount - 0.12F;
        this.rightArm.zRot = -0.10F;
        this.leftArm.zRot = 0.10F;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.62F) * 0.65F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.62F + (float) Math.PI) * 0.65F * limbSwingAmount;
        this.tail.yRot = Mth.sin(ageInTicks * 0.12F) * 0.28F;
        this.tail.xRot = 0.22F + Mth.cos(ageInTicks * 0.09F) * 0.08F;

        float attack = entity.getAttackAnim(0.0F);
        if (attack > 0.0F) {
            float swing = Mth.sin(attack * (float) Math.PI);
            this.rightArm.xRot = -1.35F - swing * 1.35F;
            this.leftArm.xRot = -1.35F - swing * 1.35F;
        }
    }

    @Override
    public ModelPart root() {
        return this.root;
    }
}
