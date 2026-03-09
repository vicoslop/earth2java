package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.QuadrupedModel;
import net.minecraft.client.model.animal.sheep.SheepModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.RainbowSheepWoolFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.model.RainbowSheepModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedSheepRenderState;
import slexom.earthtojava.entity.passive.RainbowSheepEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class RainbowSheepRenderer extends AgeableMobRenderer<RainbowSheepEntity, TexturedSheepRenderState, QuadrupedModel<SheepRenderState>> {
    public RainbowSheepRenderer(EntityRendererProvider.Context context) {
        super(context, new RainbowSheepModel(context.bakeLayer(EntityModelLayersInit.RAINBOW_SHEEP_ENTITY_MODEL_LAYER)), new SheepModel(context.bakeLayer(ModelLayers.SHEEP_BABY)), 0.7F);
        addLayer(new RainbowSheepWoolFeatureRenderer(this, context.getModelSet()));
    }

    @Override
    public Identifier getTextureLocation(TexturedSheepRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public TexturedSheepRenderState createRenderState() {
        return new TexturedSheepRenderState();
    }

    @Override
    public void extractRenderState(RainbowSheepEntity entity, TexturedSheepRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.headEatAngleScale = entity.getHeadEatAngleScale(partialTicks);
        state.headEatPositionScale = entity.getHeadEatPositionScale(partialTicks);
        state.isSheared = entity.isSheared();
        state.woolColor = entity.getColor();
        state.isJebSheep = checkMagicName(entity, "jeb_");
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("sheep", RegistryNames.RAINBOW_SHEEP_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("sheep", RegistryNames.RAINBOW_SHEEP_REGISTRY_NAME);
    }
}
