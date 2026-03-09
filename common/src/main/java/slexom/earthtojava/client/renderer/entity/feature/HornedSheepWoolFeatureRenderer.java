package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.QuadrupedModel;
import net.minecraft.client.model.animal.sheep.SheepFurModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.state.TexturedSheepRenderState;

@Environment(EnvType.CLIENT)
public class HornedSheepWoolFeatureRenderer extends RenderLayer<TexturedSheepRenderState, QuadrupedModel<SheepRenderState>> {
    private static final Identifier TEXTURE = Identifier.parse("textures/entity/sheep/sheep_fur.png");
    private final SheepFurModel adultModel;
    private final SheepFurModel babyModel;

    public HornedSheepWoolFeatureRenderer(RenderLayerParent<TexturedSheepRenderState, QuadrupedModel<SheepRenderState>> featureRendererContext, EntityModelSet entityModelLoader) {
        super(featureRendererContext);
        this.adultModel = new SheepFurModel(entityModelLoader.bakeLayer(ModelLayers.SHEEP_WOOL));
        this.babyModel = new SheepFurModel(entityModelLoader.bakeLayer(ModelLayers.SHEEP_BABY_WOOL));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, TexturedSheepRenderState state, float yRot, float xRot) {
        if (!state.isSheared) {
            SheepFurModel model = state.isBaby ? this.babyModel : this.adultModel;
            coloredCutoutModelCopyLayerRender(model, TEXTURE, poseStack, submitNodeCollector, lightCoords, state, state.getWoolColor(), 0);
        }
    }
}

