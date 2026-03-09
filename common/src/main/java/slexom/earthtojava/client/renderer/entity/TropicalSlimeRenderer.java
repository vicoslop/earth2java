package slexom.earthtojava.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.slime.SlimeModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.SlimeOuterLayer;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import slexom.earthtojava.client.renderer.entity.state.TexturedSlimeRenderState;
import slexom.earthtojava.entity.passive.TropicalSlimeEntity;

@Environment(EnvType.CLIENT)
public class TropicalSlimeRenderer extends MobRenderer<TropicalSlimeEntity, TexturedSlimeRenderState, SlimeModel> {
    private static final int ANIMATION_FRAMES = 48;
    private static final float ANIMATION_TIME = 12.0F;

    public TropicalSlimeRenderer(EntityRendererProvider.Context context) {
        super(context, new SlimeModel(context.bakeLayer(ModelLayers.SLIME)), 0.25F);
    }

    @Override
    protected float getShadowRadius(TexturedSlimeRenderState state) {
        return state.size * 0.25F;
    }

    @Override
    protected void scale(TexturedSlimeRenderState state, PoseStack poseStack) {
        poseStack.scale(0.999F, 0.999F, 0.999F);
        poseStack.translate(0.0F, 0.001F, 0.0F);
        float size = state.size;
        float squishScale = state.squish / (size * 0.5F + 1.0F);
        float widthScale = 1.0F / (squishScale + 1.0F);
        poseStack.scale(widthScale * size, 1.0F / widthScale * size, widthScale * size);
    }

    @Override
    public Identifier getTextureLocation(TexturedSlimeRenderState state) {
        return state.texture;
    }

    @Override
    public TexturedSlimeRenderState createRenderState() {
        return new TexturedSlimeRenderState();
    }

    @Override
    public void extractRenderState(TropicalSlimeEntity entity, TexturedSlimeRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.size = entity.getSlimeSize();
        state.squish = Mth.lerp(partialTicks, entity.lastStretch, entity.stretch);
        int currentFrame = Mth.floor((entity.tickCount + partialTicks) / ANIMATION_TIME) % ANIMATION_FRAMES;
        state.texture = Identifier.parse("earthtojavamobs:textures/mobs/slime/tropical_slime/tropical_slime_anim_" + (currentFrame + 1) + ".png");
    }
}
