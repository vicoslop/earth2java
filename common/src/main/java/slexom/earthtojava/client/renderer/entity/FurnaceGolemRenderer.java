package slexom.earthtojava.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.feature.FurnaceGolemFlamesFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.feature.FurnaceGolemTorchFeatureRenderer;
import slexom.earthtojava.client.renderer.entity.state.FurnaceGolemRenderState;
import slexom.earthtojava.entity.passive.FurnaceGolemEntity;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class FurnaceGolemRenderer extends MobRenderer<FurnaceGolemEntity, FurnaceGolemRenderState, IronGolemModel> {

    public FurnaceGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new IronGolemModel(context.bakeLayer(ModelLayers.IRON_GOLEM)), 0.7F);
        addLayer(new FurnaceGolemFlamesFeatureRenderer(this));
        addLayer(new FurnaceGolemTorchFeatureRenderer(this));
    }

    @Override
    protected void setupRotations(FurnaceGolemRenderState state, PoseStack matrices, float bodyYaw, float scale) {
        super.setupRotations(state, matrices, bodyYaw, scale);
        if ((double) state.walkAnimationSpeed < 0.01) {
            return;
        }

        float f1 = state.walkAnimationPos + 6.0F;
        float f2 = (Math.abs(f1 % 13.0F - 6.5F) - 3.25F) / 3.25F;
        matrices.mulPose(Axis.ZP.rotationDegrees(6.5F * f2));
    }

    @Override
    public Identifier getTextureLocation(FurnaceGolemRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public FurnaceGolemRenderState createRenderState() {
        return new FurnaceGolemRenderState();
    }

    @Override
    public void extractRenderState(FurnaceGolemEntity entity, FurnaceGolemRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = entity.isAngry()
                ? TextureUtils.getTextureIdentifier("iron_golem", RegistryNames.FURNACE_GOLEM_REGISTRY_NAME, "angry")
                : entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("iron_golem", RegistryNames.FURNACE_GOLEM_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("iron_golem", RegistryNames.FURNACE_GOLEM_REGISTRY_NAME);
        state.angry = entity.isAngry();
    }

}
