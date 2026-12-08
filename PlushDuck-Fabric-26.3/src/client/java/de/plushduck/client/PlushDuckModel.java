package de.plushduck.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

public class PlushDuckModel extends EntityModel<EntityRenderState> {
    public PlushDuckModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Squat plush body, rounded by overlapping pixel cuboids.
        root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -3.0F, -4.0F, 10.0F, 6.0F, 8.0F),
            net.minecraft.client.model.geom.PartPose.offset(0.0F, 18.0F, 0.0F));

        root.addOrReplaceChild("head",
            CubeListBuilder.create().texOffs(32, 0).addBox(-3.5F, -4.0F, -3.5F, 7.0F, 7.0F, 7.0F),
            net.minecraft.client.model.geom.PartPose.offset(0.0F, 13.0F, -4.0F));

        root.addOrReplaceChild("beak",
            CubeListBuilder.create().texOffs(48, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 3.0F),
            net.minecraft.client.model.geom.PartPose.offset(0.0F, 14.0F, -8.0F));

        root.addOrReplaceChild("left_wing",
            CubeListBuilder.create().texOffs(0, 32).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 3.0F, 6.0F),
            net.minecraft.client.model.geom.PartPose.offset(5.0F, 17.0F, 0.0F));

        root.addOrReplaceChild("right_wing",
            CubeListBuilder.create().texOffs(16, 32).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 3.0F, 6.0F),
            net.minecraft.client.model.geom.PartPose.offset(-5.0F, 17.0F, 0.0F));

        root.addOrReplaceChild("tail",
            CubeListBuilder.create().texOffs(32, 32).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F),
            net.minecraft.client.model.geom.PartPose.offset(0.0F, 17.0F, 4.0F));

        root.addOrReplaceChild("left_foot",
            CubeListBuilder.create().texOffs(0, 32).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F),
            net.minecraft.client.model.geom.PartPose.offset(2.5F, 21.0F, -1.0F));

        root.addOrReplaceChild("right_foot",
            CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F),
            net.minecraft.client.model.geom.PartPose.offset(-2.5F, 21.0F, -1.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }
}
