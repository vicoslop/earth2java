package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.state.WitchRenderState;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.CrossedArmsItemLayer;
import slexom.earthtojava.client.renderer.entity.model.VilerWitchModel;

@Environment(EnvType.CLIENT)
public class VilerWitchHeldItemFeatureRenderer extends CrossedArmsItemLayer<WitchRenderState, VilerWitchModel> {
    public VilerWitchHeldItemFeatureRenderer(RenderLayerParent<WitchRenderState, VilerWitchModel> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    protected void applyTranslation(WitchRenderState state, PoseStack matrixStack) {
        if (state.isHoldingPotion) {
            getParentModel().root().translateAndRotate(matrixStack);
            getParentModel().translateToHead(matrixStack);
            getParentModel().getNose().translateAndRotate(matrixStack);
            matrixStack.translate(0.0625F, 0.25F, 0.0F);
            matrixStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
            matrixStack.mulPose(Axis.XP.rotationDegrees(140.0F));
            matrixStack.mulPose(Axis.ZP.rotationDegrees(10.0F));
            matrixStack.mulPose(Axis.XP.rotationDegrees(180.0F));
            return;
        }

        super.applyTranslation(state, matrixStack);
    }
}
