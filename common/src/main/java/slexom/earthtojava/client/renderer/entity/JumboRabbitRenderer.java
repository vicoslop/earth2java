package slexom.earthtojava.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.model.JumboRabbitModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedRabbitRenderState;
import slexom.earthtojava.entity.passive.JumboRabbitEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

public class JumboRabbitRenderer extends AgeableMobRenderer<JumboRabbitEntity, TexturedRabbitRenderState, JumboRabbitModel> {


    public JumboRabbitRenderer(EntityRendererProvider.Context context) {
        super(context, new JumboRabbitModel(context.bakeLayer(EntityModelLayersInit.JUMBO_RABBIT_ENTITY_MODEL_LAYER)), new JumboRabbitModel(context.bakeLayer(EntityModelLayersInit.JUMBO_RABBIT_ENTITY_MODEL_LAYER)), 0.6F);
    }

    @Override
    public Identifier getTextureLocation(TexturedRabbitRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public TexturedRabbitRenderState createRenderState() {
        return new TexturedRabbitRenderState();
    }

    @Override
    public void extractRenderState(JumboRabbitEntity entity, TexturedRabbitRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.jumpCompletion = entity.getJumpCompletion(partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("rabbit", RegistryNames.JUMBO_RABBIT_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("rabbit", RegistryNames.JUMBO_RABBIT_REGISTRY_NAME);
    }

    @Override
    protected void scale(TexturedRabbitRenderState state, PoseStack poseStack) {
        float scale = state.isBaby ? 0.4F : 0.6F;
        poseStack.scale(scale, scale, scale);
    }

}
