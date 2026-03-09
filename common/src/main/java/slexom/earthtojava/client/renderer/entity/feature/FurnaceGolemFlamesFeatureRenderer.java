package slexom.earthtojava.client.renderer.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.state.FurnaceGolemRenderState;

import java.text.MessageFormat;

@Environment(EnvType.CLIENT)
public class FurnaceGolemFlamesFeatureRenderer extends RenderLayer<FurnaceGolemRenderState, IronGolemModel> {

    private static final int ANIMATION_FRAMES = 6;
    private static final float ANIMATION_TIME = 6.0F;

    public FurnaceGolemFlamesFeatureRenderer(RenderLayerParent<FurnaceGolemRenderState, IronGolemModel> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public void submit(PoseStack matrices, SubmitNodeCollector submitNodeCollector, int light, FurnaceGolemRenderState state, float yRot, float xRot) {
        if (!state.angry || state.isInvisible) {
            return;
        }

        int currentFrame = (int) (Math.floor(state.ageInTicks / ANIMATION_TIME) % ANIMATION_FRAMES);
        String frameLocation = MessageFormat.format("earthtojavamobs:textures/mobs/iron_golem/furnace_golem/furnace_golem_flames_layer_anim_{0}.png", currentFrame + 1);
        Identifier identifier = Identifier.parse(frameLocation);
        renderColoredCutoutModel(getParentModel(), identifier, matrices, submitNodeCollector, light, state, -1, 0);
    }
}
