package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.CluckshroomMushroomFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.model.CluckshroomModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedChickenRenderState;
import slexom.earthtojava.entity.passive.CluckshroomEntity;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class CluckshroomRenderer extends AgeableMobRenderer<CluckshroomEntity, TexturedChickenRenderState, CluckshroomModel> {

    public CluckshroomRenderer(Context context) {
        super(context, new CluckshroomModel(context.bakeLayer(ModelLayers.CHICKEN)), new CluckshroomModel(context.bakeLayer(ModelLayers.CHICKEN_BABY)), 0.3F);
        addLayer(new CluckshroomMushroomFeatureRenderer(this, context.getBlockRenderDispatcher()));
    }

    @Override
    public Identifier getTextureLocation(TexturedChickenRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public TexturedChickenRenderState createRenderState() {
        return new TexturedChickenRenderState();
    }

    @Override
    public void extractRenderState(CluckshroomEntity entity, TexturedChickenRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.flap = net.minecraft.util.Mth.lerp(partialTicks, entity.oFlap, entity.flap);
        state.flapSpeed = net.minecraft.util.Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("chicken", RegistryNames.CLUCKSHROOM_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("chicken", RegistryNames.CLUCKSHROOM_REGISTRY_NAME);
    }
}
