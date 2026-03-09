package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.golem.SnowGolemModel;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.world.level.block.state.BlockState;
import slexom.earthtojava.client.renderer.entity.state.MelonGolemRenderState;

@Environment(EnvType.CLIENT)
public class MelonGolemCarvedMelonFeatureRenderer extends RenderLayer<MelonGolemRenderState, SnowGolemModel> {
    private final BlockRenderDispatcher blockRenderer;

    public MelonGolemCarvedMelonFeatureRenderer(RenderLayerParent<MelonGolemRenderState, SnowGolemModel> featureRendererContext, BlockRenderDispatcher blockRenderManager) {
        super(featureRendererContext);
        this.blockRenderer = blockRenderManager;
    }

    @Override
    public void submit(PoseStack matrixStack, SubmitNodeCollector submitNodeCollector, int light, MelonGolemRenderState state, float yRot, float xRot) {
        if (!state.hasPumpkin || state.headBlockState == null) {
            return;
        }

        boolean hasOutline = state.appearsGlowing() && state.isInvisible;
        if (state.isInvisible && !hasOutline) {
            return;
        }

        BlockState blockState = state.headBlockState;
        BlockStateModel blockModel = this.blockRenderer.getBlockModel(blockState);
        int overlay = LivingEntityRenderer.getOverlayCoords(state, 0.0F);
        RenderType renderType = hasOutline
                ? RenderTypes.outline(TextureAtlas.LOCATION_BLOCKS)
                : ItemBlockRenderTypes.getRenderType(blockState);

        matrixStack.pushPose();
        getParentModel().getHead().translateAndRotate(matrixStack);
        matrixStack.translate(0.0D, -0.34375D, 0.0D);
        matrixStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        matrixStack.scale(0.625F, -0.625F, -0.625F);
        matrixStack.translate(-0.5F, -0.5F, -0.5F);
        submitNodeCollector.submitBlockModel(matrixStack, renderType, blockModel, 0.0F, 0.0F, 0.0F, light, overlay, state.outlineColor);

        matrixStack.popPose();
    }
}
