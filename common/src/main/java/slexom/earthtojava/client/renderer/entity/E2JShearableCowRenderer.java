package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.model.E2JShearableCowModel;
import slexom.earthtojava.client.renderer.entity.state.ShearableCowRenderState;
import slexom.earthtojava.entity.base.E2JBaseShearableCowEntity;

@Environment(EnvType.CLIENT)
public class E2JShearableCowRenderer extends AgeableMobRenderer<E2JBaseShearableCowEntity, ShearableCowRenderState, E2JShearableCowModel> {

    private final String registryName;

    public E2JShearableCowRenderer(EntityRendererProvider.Context context, String registryName) {
        super(context, new E2JShearableCowModel(context.bakeLayer(ModelLayers.COW)), new E2JShearableCowModel(context.bakeLayer(ModelLayers.COW_BABY)), 0.7F);
        this.registryName = registryName;
    }

    @Override
    public Identifier getTextureLocation(ShearableCowRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public ShearableCowRenderState createRenderState() {
        return new ShearableCowRenderState();
    }

    @Override
    public void extractRenderState(E2JBaseShearableCowEntity entity, ShearableCowRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        boolean blink = entity.blinkManager.getBlinkRemainingTicks() > 0;
        if (entity.isSheared()) {
            state.texture = TextureUtils.getTextureIdentifier("cow", registryName, blink ? "sheared_blink" : "sheared");
        } else {
            state.texture = blink ? TextureUtils.getTextureIdentifier("cow", registryName, "blink") : TextureUtils.getTextureIdentifier("cow", registryName);
        }
        state.headEatPositionScale = entity.getHeadEatPositionScale(partialTicks);
        state.headEatAngleScale = entity.getHeadEatAngleScale(partialTicks);
    }
}
