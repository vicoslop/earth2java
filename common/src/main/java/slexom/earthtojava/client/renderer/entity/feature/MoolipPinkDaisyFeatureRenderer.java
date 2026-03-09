package slexom.earthtojava.client.renderer.entity.feature;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.world.level.block.state.BlockState;
import slexom.earthtojava.client.renderer.entity.state.TexturedLivingEntityRenderState;
import slexom.earthtojava.entity.passive.MoolipEntity;
import slexom.earthtojava.init.BlockInit;

@Environment(EnvType.CLIENT)
public class MoolipPinkDaisyFeatureRenderer extends RenderLayer<TexturedLivingEntityRenderState, CowModel> {
    private final BlockRenderDispatcher blockRenderer;

    public MoolipPinkDaisyFeatureRenderer(RenderLayerParent<TexturedLivingEntityRenderState, CowModel> renderLayerParent, BlockRenderDispatcher blockRenderDispatcher) {
        super(renderLayerParent);
        this.blockRenderer = blockRenderDispatcher;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, TexturedLivingEntityRenderState state, float yRot, float xRot) {
        if (state.isBaby) {
            return;
        }

        boolean outline = state.appearsGlowing() && state.isInvisible;
        if (state.isInvisible && !outline) {
            return;
        }

        BlockState blockState = BlockInit.PINK_DAISY.get().defaultBlockState();
        int overlay = LivingEntityRenderer.getOverlayCoords(state, 0.0F);
        BlockStateModel blockModel = this.blockRenderer.getBlockModel(blockState);

        poseStack.pushPose();
        poseStack.translate(0.2F, -0.2F, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-48.0F));
        poseStack.scale(-0.66F, -0.66F, 0.66F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitPinkDaisyBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(-0.2F, -0.2F, 0.4F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-48.0F));
        poseStack.scale(-0.66F, -0.66F, 0.66F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitPinkDaisyBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(-0.15F, -0.2F, -0.3F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-48.0F));
        poseStack.scale(-0.66F, -0.66F, 0.66F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitPinkDaisyBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(0.15F, -0.2F, -0.2F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-48.0F));
        poseStack.scale(-0.66F, -0.66F, 0.66F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitPinkDaisyBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();

        poseStack.pushPose();
        getParentModel().getHead().translateAndRotate(poseStack);
        poseStack.translate(0.1F, -0.5F, -0.2F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-78.0F));
        poseStack.scale(-0.66F, -0.66F, 0.66F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitPinkDaisyBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();
    }

    private void submitPinkDaisyBlock(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, boolean outline, int outlineColor, BlockState blockState, int overlay, BlockStateModel blockModel) {
        if (outline) {
            submitNodeCollector.submitBlockModel(poseStack, RenderTypes.outline(TextureAtlas.LOCATION_BLOCKS), blockModel, 0.0F, 0.0F, 0.0F, lightCoords, overlay, outlineColor);
        } else {
            submitNodeCollector.submitBlock(poseStack, blockState, lightCoords, overlay, outlineColor);
        }
    }
}
