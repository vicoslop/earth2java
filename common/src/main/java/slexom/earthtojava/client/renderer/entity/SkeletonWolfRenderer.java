package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.entity.monster.SkeletonWolfEntity;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class SkeletonWolfRenderer extends AgeableMobRenderer<SkeletonWolfEntity, WolfRenderState, WolfModel> {

    public SkeletonWolfRenderer(EntityRendererProvider.Context context) {
        super(context, new WolfModel(context.bakeLayer(ModelLayers.WOLF)), new WolfModel(context.bakeLayer(ModelLayers.WOLF_BABY)), 0.5F);
    }

    @Override
    public Identifier getTextureLocation(WolfRenderState state) {
        return state.texture;
    }

    @Override
    public WolfRenderState createRenderState() {
        return new WolfRenderState();
    }

    @Override
    public void extractRenderState(SkeletonWolfEntity entity, WolfRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.isAngry = entity.isAngry();
        state.tailAngle = entity.getTailAngle();
        state.texture = entity.isAngry()
                ? TextureUtils.getTextureIdentifier("wolf", RegistryNames.SKELETON_WOLF_REGISTRY_NAME, "angry")
                : TextureUtils.getTextureIdentifier("wolf", RegistryNames.SKELETON_WOLF_REGISTRY_NAME);
    }
}
