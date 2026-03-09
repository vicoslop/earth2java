package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.MoobloomButtercupFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.state.TexturedLivingEntityRenderState;
import slexom.earthtojava.entity.passive.MoobloomEntity;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class MoobloomRenderer extends AgeableMobRenderer<MoobloomEntity, TexturedLivingEntityRenderState, CowModel> {

    public MoobloomRenderer(EntityRendererProvider.Context context) {
        super(context, new CowModel(context.bakeLayer(ModelLayers.MOOSHROOM)), new CowModel(context.bakeLayer(ModelLayers.MOOSHROOM_BABY)), 0.7F);
        addLayer(new MoobloomButtercupFeatureRenderer(this, context.getBlockRenderDispatcher()));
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
    public void extractRenderState(MoobloomEntity entity, TexturedLivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("cow", RegistryNames.MOOBLOOM_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("cow", RegistryNames.MOOBLOOM_REGISTRY_NAME);
    }
}
