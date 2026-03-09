package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.sheep.SheepFurModel;
import net.minecraft.client.model.animal.sheep.SheepModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.state.TexturedSheepRenderState;

@Environment(EnvType.CLIENT)
public class E2JMonoColorSheepWoolFeatureRenderer extends RenderLayer<TexturedSheepRenderState, SheepModel> {
    private static final int WOOL_COLOR = 0xFFE6E6E6;
    private final SheepFurModel adultModel;
    private final SheepFurModel babyModel;
    private final Identifier texture;

    public E2JMonoColorSheepWoolFeatureRenderer(RenderLayerParent<TexturedSheepRenderState, SheepModel> featureRendererContext, EntityModelSet entityModelLoader, String texture) {
        super(featureRendererContext);
        this.texture = Identifier.parse(texture);
        this.adultModel = new SheepFurModel(entityModelLoader.bakeLayer(ModelLayers.SHEEP_WOOL));
        this.babyModel = new SheepFurModel(entityModelLoader.bakeLayer(ModelLayers.SHEEP_BABY_WOOL));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, TexturedSheepRenderState state, float yRot, float xRot) {
        if (!state.isSheared) {
            SheepFurModel model = state.isBaby ? this.babyModel : this.adultModel;
            coloredCutoutModelCopyLayerRender(model, texture, poseStack, submitNodeCollector, lightCoords, state, WOOL_COLOR, 0);
        }
    }
}
