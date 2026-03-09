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
import slexom.earthtojava.client.renderer.entity.feature.HornedSheepWoolFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.model.HornedSheepModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedSheepRenderState;
import slexom.earthtojava.entity.passive.HornedSheepEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class HornedSheepRenderer extends AgeableMobRenderer<HornedSheepEntity, TexturedSheepRenderState, QuadrupedModel<SheepRenderState>> {

    public HornedSheepRenderer(EntityRendererProvider.Context context) {
        super(context, new HornedSheepModel(context.bakeLayer(EntityModelLayersInit.HORNED_SHEEP_ENTITY_MODEL_LAYER)), new SheepModel(context.bakeLayer(ModelLayers.SHEEP_BABY)), 0.7F);
        addLayer(new HornedSheepWoolFeatureRenderer(this, context.getModelSet()));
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
    public void extractRenderState(HornedSheepEntity entity, TexturedSheepRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.headEatAngleScale = entity.getHeadEatAngleScale(partialTicks);
        state.headEatPositionScale = entity.getHeadEatPositionScale(partialTicks);
        state.isSheared = entity.isSheared();
        state.woolColor = entity.getColor();
        state.isJebSheep = checkMagicName(entity, "jeb_");
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("sheep", RegistryNames.HORNED_SHEEP_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("sheep", RegistryNames.HORNED_SHEEP_REGISTRY_NAME);
    }
}
