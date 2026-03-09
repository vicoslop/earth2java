package slexom.earthtojava.client.renderer.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.QuadrupedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import slexom.earthtojava.client.renderer.entity.state.MuddyPigRenderState;

@Environment(EnvType.CLIENT)
public class MuddyPigModel extends QuadrupedModel<MuddyPigRenderState> {

    public MuddyPigModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition getTexturedModelData(CubeDeformation dilation) {
        float mudBoxX = -1.0F;
        float mudBoxY = -5.0F;
        float mudBoxZ = -7.0F;
        MeshDefinition modelData = QuadrupedModel.createBodyMesh(6, true, false, dilation);
        PartDefinition modelPartData = modelData.getRoot();
        modelPartData.addOrReplaceChild(
                PartNames.HEAD,
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, -4.0F, -8.0F, 8.0F, 8.0F, 8.0F, dilation)
                        .texOffs(16, 16)
                        .addBox(-2.0F, 0.0F, -9.0F, 4.0F, 3.0F, 1.0F, dilation)
                        .texOffs(24, 0)
                        .addBox(mudBoxX, mudBoxY, mudBoxZ, 4.0F, 1.0F, 4.0F, dilation)
                        .texOffs(40, 0)
                        .addBox(mudBoxX, mudBoxY - 6.0F, mudBoxZ + 2.0F, 4.0F, 6.0F, 1.0F, dilation),
                PartPose.offset(0.0F, 12.0F, -6.0F)
        );
        return LayerDefinition.create(modelData, 64, 32);
    }

    @Override
    public void setupAnim(MuddyPigRenderState state) {
        super.setupAnim(state);
        this.head.zRot = state.headShakeAngle;
        this.head.xRot += (float) Math.PI / 8.0F;
        this.body.zRot = state.bodyShakeAngle;
    }
}
