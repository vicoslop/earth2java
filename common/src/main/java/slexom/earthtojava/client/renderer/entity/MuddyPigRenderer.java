package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.SimpleEquipmentLayer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import slexom.earthtojava.client.renderer.entity.model.MuddyPigModel;
import slexom.earthtojava.client.renderer.entity.state.MuddyPigRenderState;
import slexom.earthtojava.entity.passive.MuddyPigEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class MuddyPigRenderer extends AgeableMobRenderer<MuddyPigEntity, MuddyPigRenderState, MuddyPigModel> {

    public MuddyPigRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new MuddyPigModel(context.bakeLayer(EntityModelLayersInit.MUDDY_PIG_ENTITY_MODEL_LAYER)),
                new MuddyPigModel(context.bakeLayer(EntityModelLayersInit.MUDDY_PIG_ENTITY_MODEL_LAYER)),
                0.7F
        );
        addLayer(
                new SimpleEquipmentLayer<>(
                        this,
                        context.getEquipmentRenderer(),
                        EquipmentClientInfo.LayerType.PIG_SADDLE,
                        state -> state.saddle,
                        new MuddyPigModel(context.bakeLayer(ModelLayers.PIG_SADDLE)),
                        new MuddyPigModel(context.bakeLayer(ModelLayers.PIG_BABY_SADDLE))
                )
        );
    }

    @Override
    public Identifier getTextureLocation(MuddyPigRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public MuddyPigRenderState createRenderState() {
        return new MuddyPigRenderState();
    }

    @Override
    public void extractRenderState(MuddyPigEntity entity, MuddyPigRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.saddle = entity.getItemBySlot(EquipmentSlot.SADDLE).copy();
        state.headShakeAngle = entity.getShakeAngle(partialTicks, -0.07F);
        state.bodyShakeAngle = entity.getShakeAngle(partialTicks, -0.14F);
        boolean blink = entity.blinkManager.getBlinkRemainingTicks() > 0;
        String textureSuffix;
        if (entity.isInMuddyState()) {
            textureSuffix = blink ? "blink" : null;
        } else {
            textureSuffix = blink ? "dried_blink" : "dried";
        }
        state.texture = textureSuffix == null
                ? TextureUtils.getTextureIdentifier("pig", RegistryNames.MUDDY_PIG_REGISTRY_NAME)
                : TextureUtils.getTextureIdentifier("pig", RegistryNames.MUDDY_PIG_REGISTRY_NAME, textureSuffix);
    }
}
