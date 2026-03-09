package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.model.JollyLlamaModel;
import slexom.earthtojava.client.renderer.entity.state.JollyLlamaRenderState;
import slexom.earthtojava.entity.passive.JollyLlamaEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class JollyLlamaRenderer extends AgeableMobRenderer<JollyLlamaEntity, JollyLlamaRenderState, JollyLlamaModel> {

    public JollyLlamaRenderer(EntityRendererProvider.Context context) {
        super(context, new JollyLlamaModel(context.bakeLayer(EntityModelLayersInit.JOLLY_LLAMA_ENTITY_MODEL_LAYER)), new JollyLlamaModel(context.bakeLayer(EntityModelLayersInit.JOLLY_LLAMA_ENTITY_MODEL_LAYER)), 0.7F);
    }

    @Override
    public Identifier getTextureLocation(JollyLlamaRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public JollyLlamaRenderState createRenderState() {
        return new JollyLlamaRenderState();
    }

    @Override
    public void extractRenderState(JollyLlamaEntity entity, JollyLlamaRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.neckAngle = entity.getNeckAngle(partialTicks);
        state.headAngle = entity.getHeadAngle(partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("llama", RegistryNames.JOLLY_LLAMA_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("llama", RegistryNames.JOLLY_LLAMA_REGISTRY_NAME);
    }

    @Override
    protected void scale(JollyLlamaRenderState state, com.mojang.blaze3d.vertex.PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.6F, 0.6F, 0.6F);
        }
    }

}
