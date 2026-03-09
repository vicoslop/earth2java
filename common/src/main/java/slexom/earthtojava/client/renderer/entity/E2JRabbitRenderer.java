package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.rabbit.RabbitModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.state.TexturedRabbitRenderState;
import slexom.earthtojava.entity.base.E2JBaseRabbitEntity;

@Environment(EnvType.CLIENT)
public class E2JRabbitRenderer extends AgeableMobRenderer<E2JBaseRabbitEntity, TexturedRabbitRenderState, RabbitModel> {

    private final String registryName;

    public E2JRabbitRenderer(Context context, String registryName) {
        super(context, new RabbitModel(context.bakeLayer(ModelLayers.RABBIT)), new RabbitModel(context.bakeLayer(ModelLayers.RABBIT_BABY)), 0.3F);
        this.registryName = registryName;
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
    public void extractRenderState(E2JBaseRabbitEntity entity, TexturedRabbitRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.jumpCompletion = entity.getJumpCompletion(partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("rabbit", registryName, "blink")
                : TextureUtils.getTextureIdentifier("rabbit", registryName);
    }

}
