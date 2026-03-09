package slexom.earthtojava.client.renderer.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
public class BoneSpiderEyesFeatureRenderer extends EyesLayer<LivingEntityRenderState, SpiderModel> {
    private static final RenderType BONE_SPIDER_EYES = RenderTypes.eyes(Identifier.parse("earthtojavamobs:textures/mobs/spider/bone_spider/bone_spider_eyes.png"));

    public BoneSpiderEyesFeatureRenderer(RenderLayerParent<LivingEntityRenderState, SpiderModel> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public RenderType renderType() {
        return BONE_SPIDER_EYES;
    }
}
