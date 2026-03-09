package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.state.TexturedLivingEntityRenderState;
import slexom.earthtojava.entity.base.E2JBaseCowEntity;

@Environment(EnvType.CLIENT)
public class E2JCowRenderer extends AgeableMobRenderer<E2JBaseCowEntity, TexturedLivingEntityRenderState, CowModel> {

    private final String registryName;

    public E2JCowRenderer(Context context, String registryName) {
        super(context, new CowModel(context.bakeLayer(ModelLayers.COW)), new CowModel(context.bakeLayer(ModelLayers.COW_BABY)), 0.7F);
        this.registryName = registryName;
    }

    @Override
    public Identifier getTextureLocation(TexturedLivingEntityRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public TexturedLivingEntityRenderState createRenderState() {
        return new TexturedLivingEntityRenderState();
    }

    @Override
    public void extractRenderState(E2JBaseCowEntity entity, TexturedLivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("cow", registryName, "blink")
                : TextureUtils.getTextureIdentifier("cow", registryName);
    }
}
