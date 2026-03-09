package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.QuadrupedModel;
import net.minecraft.client.model.animal.sheep.SheepFurModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.model.RainbowSheepWoolModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedSheepRenderState;
import slexom.earthtojava.init.EntityModelLayersInit;

public class RainbowSheepWoolFeatureRenderer extends RenderLayer<TexturedSheepRenderState, QuadrupedModel<SheepRenderState>> {
    private static final Identifier TEXTURE = Identifier.parse("earthtojavamobs:textures/mobs/sheep/rainbow_sheep/rainbow_sheep_fur.png");
    private static final int WOOL_COLOR = 0xFFE6E6E6;
    private final RainbowSheepWoolModel adultModel;
    private final SheepFurModel babyModel;

    public RainbowSheepWoolFeatureRenderer(RenderLayerParent<TexturedSheepRenderState, QuadrupedModel<SheepRenderState>> featureRendererContext, EntityModelSet entityModelSet) {
        super(featureRendererContext);
        this.adultModel = new RainbowSheepWoolModel(entityModelSet.bakeLayer(EntityModelLayersInit.RAINBOW_SHEEP_FUR_ENTITY_MODEL_LAYER));
        this.babyModel = new SheepFurModel(entityModelSet.bakeLayer(ModelLayers.SHEEP_BABY_WOOL));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, TexturedSheepRenderState state, float yRot, float xRot) {
        if (!state.isSheared) {
            QuadrupedModel<SheepRenderState> model = state.isBaby ? this.babyModel : this.adultModel;
            coloredCutoutModelCopyLayerRender(model, TEXTURE, poseStack, submitNodeCollector, lightCoords, state, WOOL_COLOR, 0);
        }
    }
}
