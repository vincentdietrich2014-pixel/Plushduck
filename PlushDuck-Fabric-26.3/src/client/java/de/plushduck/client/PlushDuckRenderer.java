package de.plushduck.client;

import de.plushduck.PlushDuckEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;

public class PlushDuckRenderer extends EntityRenderer<PlushDuckEntity, EntityRenderState> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("plushduck", "plush_duck"), "main");
    private static final ResourceLocation TEXTURE =
        ResourceLocation.fromNamespaceAndPath("plushduck", "textures/entity/plush_duck.png");
    private final PlushDuckModel model;

    public PlushDuckRenderer(EntityRendererProvider.Context context) {
        super(context);
        ModelPart root = context.bakeLayer(LAYER);
        this.model = new PlushDuckModel(root);
    }

    @Override
    public EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    @Override
    public void render(EntityRenderState state, PoseStack poseStack, MultiBufferSource buffers, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.55F, 0.55F, 0.55F);
        model.renderToBuffer(poseStack, buffers.getBuffer(RenderType.entityCutout(TEXTURE)), packedLight,
            net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(state, poseStack, buffers, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityRenderState state) {
        return TEXTURE;
    }
}
