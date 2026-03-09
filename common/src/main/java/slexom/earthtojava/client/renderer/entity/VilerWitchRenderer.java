package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.WitchRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.VilerWitchHeldItemFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.model.VilerWitchModel;
import slexom.earthtojava.entity.monster.VilerWitchEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class VilerWitchRenderer extends MobRenderer<VilerWitchEntity, WitchRenderState, VilerWitchModel> {
    private Identifier currentTexture;


    public VilerWitchRenderer(EntityRendererProvider.Context context) {
        super(context, new VilerWitchModel(context.bakeLayer(EntityModelLayersInit.VILER_WITCH_ENTITY_MODEL_LAYER)), 0.5F);
        addLayer(new VilerWitchHeldItemFeatureRenderer(this));
        this.currentTexture = TextureUtils.getTextureIdentifier("witch", RegistryNames.VILER_WITCH_REGISTRY_NAME);
    }

    @Override
    public Identifier getTextureLocation(WitchRenderState state) {
        return this.currentTexture != null ? this.currentTexture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public WitchRenderState createRenderState() {
        return new WitchRenderState();
    }

    @Override
    public void extractRenderState(VilerWitchEntity entity, WitchRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        this.currentTexture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("witch", RegistryNames.VILER_WITCH_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("witch", RegistryNames.VILER_WITCH_REGISTRY_NAME);
    }

    @Override
    protected void scale(WitchRenderState state, com.mojang.blaze3d.vertex.PoseStack matrixStack) {
        matrixStack.scale(0.9375F, 0.9375F, 0.9375F);
    }
}
