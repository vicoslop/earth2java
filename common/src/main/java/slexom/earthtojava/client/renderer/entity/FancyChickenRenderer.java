package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.model.FancyChickenModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedChickenRenderState;
import slexom.earthtojava.entity.passive.FancyChickenEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class FancyChickenRenderer extends MobRenderer<FancyChickenEntity, TexturedChickenRenderState, FancyChickenModel> {

    public FancyChickenRenderer(EntityRendererProvider.Context context) {
        super(context, new FancyChickenModel(context.bakeLayer(EntityModelLayersInit.FANCY_CHICKEN_ENTITY_MODEL_LAYER)), 0.3F);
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
    public void extractRenderState(FancyChickenEntity entity, TexturedChickenRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.flap = net.minecraft.util.Mth.lerp(partialTicks, entity.oFlap, entity.flap);
        state.flapSpeed = net.minecraft.util.Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("chicken", RegistryNames.FANCY_CHICKEN_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("chicken", RegistryNames.FANCY_CHICKEN_REGISTRY_NAME);
    }
}
