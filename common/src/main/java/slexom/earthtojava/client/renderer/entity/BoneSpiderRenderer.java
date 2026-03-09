package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.BoneSpiderEyesFeatureRenderer;
import slexom.earthtojava.entity.monster.BoneSpiderEntity;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class BoneSpiderRenderer extends MobRenderer<BoneSpiderEntity, LivingEntityRenderState, SpiderModel> {
    private Identifier currentTexture;

    public BoneSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderModel(context.bakeLayer(ModelLayers.SPIDER)), 0.8F);
        addLayer(new BoneSpiderEyesFeatureRenderer(this));
        this.currentTexture = TextureUtils.getTextureIdentifier("spider", RegistryNames.BONE_SPIDER_REGISTRY_NAME);
    }

    @Override
    protected float getFlipDegrees() {
        return 180.0F;
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return this.currentTexture != null ? this.currentTexture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void extractRenderState(BoneSpiderEntity entity, LivingEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        this.currentTexture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("spider", RegistryNames.BONE_SPIDER_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("spider", RegistryNames.BONE_SPIDER_REGISTRY_NAME);
    }
}
