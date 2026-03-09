package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.golem.SnowGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.MelonGolemCarvedMelonFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.state.MelonGolemRenderState;
import slexom.earthtojava.entity.passive.MelonGolemEntity;

@Environment(EnvType.CLIENT)
public class MelonGolemRenderer extends MobRenderer<MelonGolemEntity, MelonGolemRenderState, SnowGolemModel> {
    private static final Identifier SNOW_MAN_TEXTURES =   Identifier.withDefaultNamespace("textures/entity/snow_golem.png");

    public MelonGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new SnowGolemModel(context.bakeLayer(ModelLayers.SNOW_GOLEM)), 0.5F);
        addLayer(new MelonGolemCarvedMelonFeatureRenderer(this, context.getBlockRenderDispatcher()));
    }

    @Override
    public Identifier getTextureLocation(MelonGolemRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public MelonGolemRenderState createRenderState() {
        return new MelonGolemRenderState();
    }

    @Override
    public void extractRenderState(MelonGolemEntity entity, MelonGolemRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = SNOW_MAN_TEXTURES;
        state.hasPumpkin = entity.isMelonEquipped();
        state.headBlockState = entity.isShooting()
                ? slexom.earthtojava.init.BlockInit.MELON_GOLEM_HEAD_SHOOT.get().defaultBlockState()
                : entity.blinkManager.getBlinkRemainingTicks() > 0
                ? slexom.earthtojava.init.BlockInit.MELON_GOLEM_HEAD_BLINK.get().defaultBlockState()
                : slexom.earthtojava.init.BlockInit.CARVED_MELON.get().defaultBlockState();
    }

}
