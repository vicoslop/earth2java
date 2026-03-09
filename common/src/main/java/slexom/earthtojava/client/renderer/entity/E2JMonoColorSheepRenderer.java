package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.sheep.SheepModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.E2JMonoColorSheepWoolFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.state.TexturedSheepRenderState;
import slexom.earthtojava.entity.base.E2JBaseMonoColorSheepEntity;

import java.text.MessageFormat;

@Environment(EnvType.CLIENT)
public class E2JMonoColorSheepRenderer extends AgeableMobRenderer<E2JBaseMonoColorSheepEntity, TexturedSheepRenderState, SheepModel> {

    private final String registryName;

    public E2JMonoColorSheepRenderer(Context context, String registryName) {
        super(context, new SheepModel(context.bakeLayer(ModelLayers.SHEEP)), new SheepModel(context.bakeLayer(ModelLayers.SHEEP_BABY)), 0.7F);
        this.registryName = registryName;
        String woolTexture = MessageFormat.format("earthtojavamobs:textures/mobs/sheep/{0}/{0}_fur.png", registryName);
        addLayer(new E2JMonoColorSheepWoolFeatureRenderer(this, context.getModelSet(), woolTexture));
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
    public void extractRenderState(E2JBaseMonoColorSheepEntity entity, TexturedSheepRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.headEatAngleScale = entity.getHeadEatAngleScale(partialTicks);
        state.headEatPositionScale = entity.getHeadEatPositionScale(partialTicks);
        state.isSheared = entity.isSheared();
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("sheep", registryName, "blink")
                : TextureUtils.getTextureIdentifier("sheep", registryName);
    }
}
