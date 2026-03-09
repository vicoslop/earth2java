package slexom.earthtojava.client.renderer.entity.feature;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.Blocks;
import slexom.earthtojava.client.renderer.entity.state.FurnaceGolemRenderState;

@Environment(EnvType.CLIENT)
public class FurnaceGolemTorchFeatureRenderer extends RenderLayer<FurnaceGolemRenderState, IronGolemModel> {
    public FurnaceGolemTorchFeatureRenderer(RenderLayerParent<FurnaceGolemRenderState, IronGolemModel> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, FurnaceGolemRenderState state, float yRot, float xRot) {
        if (state.offerFlowerTick == 0) {
            return;
        }

        poseStack.pushPose();
        ModelPart modelPart = this.getParentModel().getFlowerHoldingArm();
        modelPart.translateAndRotate(poseStack);
        poseStack.translate(-1.1875F, 1.0625F, -0.9375F);
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.scale(0.5F, 0.5F, 0.5F);
        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitNodeCollector.submitBlock(poseStack, Blocks.TORCH.defaultBlockState(), lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
    }
}
