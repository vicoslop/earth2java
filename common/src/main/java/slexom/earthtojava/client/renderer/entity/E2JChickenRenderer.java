package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.chicken.ChickenModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import slexom.earthtojava.client.renderer.entity.state.TexturedChickenRenderState;
import slexom.earthtojava.entity.base.E2JBaseChickenEntity;

@Environment(EnvType.CLIENT)
public class E2JChickenRenderer extends AgeableMobRenderer<E2JBaseChickenEntity, TexturedChickenRenderState, ChickenModel> {
    private final String registryName;

    public E2JChickenRenderer(Context context, String registryName) {
        super(context, new ChickenModel(context.bakeLayer(ModelLayers.CHICKEN)), new ChickenModel(context.bakeLayer(ModelLayers.CHICKEN_BABY)), 0.3F);
        this.registryName = registryName;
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
    public void extractRenderState(E2JBaseChickenEntity entity, TexturedChickenRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.flap = Mth.lerp(partialTicks, entity.oFlap, entity.flap);
        state.flapSpeed = Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("chicken", registryName, "blink")
                : TextureUtils.getTextureIdentifier("chicken", registryName);
    }

}
