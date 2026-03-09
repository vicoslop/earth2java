package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import slexom.earthtojava.client.renderer.entity.model.CluckshroomModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedChickenRenderState;

@Environment(EnvType.CLIENT)
public class CluckshroomMushroomFeatureRenderer extends RenderLayer<TexturedChickenRenderState, CluckshroomModel> {
    private final BlockRenderDispatcher blockRenderer;

    public CluckshroomMushroomFeatureRenderer(RenderLayerParent<TexturedChickenRenderState, CluckshroomModel> renderLayerParent, BlockRenderDispatcher blockRenderDispatcher) {
        super(renderLayerParent);
        this.blockRenderer = blockRenderDispatcher;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, TexturedChickenRenderState state, float yRot, float xRot) {
        if (state.isBaby) {
            return;
        }

        boolean outline = state.appearsGlowing() && state.isInvisible;
        if (state.isInvisible && !outline) {
            return;
        }

        BlockState blockState = Blocks.RED_MUSHROOM.defaultBlockState();
        int overlay = LivingEntityRenderer.getOverlayCoords(state, 0.0F);
        BlockStateModel blockModel = this.blockRenderer.getBlockModel(blockState);

        poseStack.pushPose();
        poseStack.translate(-0.1F, 0.6F, 0.05F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-48.0F));
        poseStack.scale(-0.5F, -0.5F, 0.5F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitMushroomBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();

        poseStack.pushPose();
        getParentModel().getHead().translateAndRotate(poseStack);
        poseStack.translate(0.05F, -0.6F, 0.0F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-78.0F));
        poseStack.scale(-0.5F, -0.5F, 0.5F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitMushroomBlock(poseStack, submitNodeCollector, lightCoords, outline, state.outlineColor, blockState, overlay, blockModel);
        poseStack.popPose();
    }

    private void submitMushroomBlock(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, boolean outline, int outlineColor, BlockState blockState, int overlay, BlockStateModel blockModel) {
        if (outline) {
            submitNodeCollector.submitBlockModel(poseStack, RenderTypes.outline(TextureAtlas.LOCATION_BLOCKS), blockModel, 0.0F, 0.0F, 0.0F, lightCoords, overlay, outlineColor);
        } else {
            submitNodeCollector.submitBlock(poseStack, blockState, lightCoords, overlay, outlineColor);
        }
    }
}
