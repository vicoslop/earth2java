package slexom.earthtojava.client.renderer.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrightnessCombiner;
import net.minecraft.client.renderer.blockentity.state.BedRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoubleBlockCombiner;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.Vec3;
import slexom.earthtojava.block.RainbowBedBlock;
import slexom.earthtojava.block.entity.RainbowBedBlockEntity;
import slexom.earthtojava.init.BlockEntityTypeInit;
import slexom.earthtojava.init.EntityModelLayersInit;

@Environment(EnvType.CLIENT)
public class RainbowBedBlockEntityRenderer implements BlockEntityRenderer<RainbowBedBlockEntity, BedRenderState> {
    private static final Material RAINBOW_BED_MATERIAL = new Material(Sheets.BED_SHEET, Identifier.parse("earthtojavamobs:entity/bed/rainbow"));
    private final MaterialSet materials;
    private final Model.Simple headModel;
    private final Model.Simple footModel;

    public RainbowBedBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this(context.materials(), context.entityModelSet());
    }

    public RainbowBedBlockEntityRenderer(SpecialModelRenderer.BakingContext context) {
        this(context.materials(), context.entityModelSet());
    }

    public RainbowBedBlockEntityRenderer(MaterialSet materials, EntityModelSet entityModelSet) {
        this.materials = materials;
        this.headModel = new Model.Simple(entityModelSet.bakeLayer(EntityModelLayersInit.RAINBOW_BED_HEAD_MODEL_LAYER), RenderTypes::entitySolid);
        this.footModel = new Model.Simple(entityModelSet.bakeLayer(EntityModelLayersInit.RAINBOW_BED_FOOT_MODEL_LAYER), RenderTypes::entitySolid);
    }

    public static LayerDefinition createHeadLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();
        partDefinition.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 6.0F), PartPose.ZERO);
        partDefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(50, 6).addBox(0.0F, 6.0F, 0.0F, 3.0F, 3.0F, 3.0F), PartPose.rotation(1.5707964F, 0.0F, 1.5707964F));
        partDefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(50, 18).addBox(-16.0F, 6.0F, 0.0F, 3.0F, 3.0F, 3.0F), PartPose.rotation(1.5707964F, 0.0F, 3.1415927F));
        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    public static LayerDefinition createFootLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();
        partDefinition.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 22).addBox(0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 6.0F), PartPose.ZERO);
        partDefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(50, 0).addBox(0.0F, 6.0F, -16.0F, 3.0F, 3.0F, 3.0F), PartPose.rotation(1.5707964F, 0.0F, 0.0F));
        partDefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(50, 12).addBox(-16.0F, 6.0F, -16.0F, 3.0F, 3.0F, 3.0F), PartPose.rotation(1.5707964F, 0.0F, 4.712389F));
        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    @Override
    public BedRenderState createRenderState() {
        return new BedRenderState();
    }

    @Override
    public void extractRenderState(
            RainbowBedBlockEntity blockEntity,
            BedRenderState state,
            float partialTicks,
            Vec3 cameraPosition,
            ModelFeatureRenderer.CrumblingOverlay breakProgress
    ) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        state.color = blockEntity.getColor();
        state.facing = blockEntity.getBlockState().getValue(RainbowBedBlock.FACING);
        state.isHead = blockEntity.getBlockState().getValue(RainbowBedBlock.PART) == BedPart.HEAD;
        if (blockEntity.getLevel() != null) {
            DoubleBlockCombiner.NeighborCombineResult<? extends RainbowBedBlockEntity> combineResult = DoubleBlockCombiner.combineWithNeigbour(
                    BlockEntityTypeInit.RAINBOW_BED.get(),
                    RainbowBedBlock::getBlockType,
                    RainbowBedBlock::getConnectedDirection,
                    ChestBlock.FACING,
                    blockEntity.getBlockState(),
                    blockEntity.getLevel(),
                    blockEntity.getBlockPos(),
                    (levelAccessor, blockPos) -> false
            );
            state.lightCoords = combineResult.apply(new BrightnessCombiner<>()).get(state.lightCoords);
        }
    }

    @Override
    public void submit(BedRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        submitPiece(
                poseStack,
                submitNodeCollector,
                state.isHead ? this.headModel : this.footModel,
                state.facing,
                RAINBOW_BED_MATERIAL,
                state.lightCoords,
                false,
                state.breakProgress,
                0
        );
    }

    private void submitPiece(
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            Model.Simple model,
            Direction direction,
            Material material,
            int lightCoords,
            boolean translateZ,
            ModelFeatureRenderer.CrumblingOverlay breakProgress,
            int outlineColor
    ) {
        poseStack.pushPose();
        poseStack.translate(0.0F, 0.5625F, translateZ ? -1.0F : 0.0F);
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F + direction.toYRot()));
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        submitNodeCollector.submitModel(
                model,
                Unit.INSTANCE,
                poseStack,
                material.renderType(RenderTypes::entitySolid),
                lightCoords,
                0,
                -1,
                this.materials.get(material),
                outlineColor,
                breakProgress
        );
        poseStack.popPose();
    }

}
