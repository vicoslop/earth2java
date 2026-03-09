package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.SimpleEquipmentLayer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import slexom.earthtojava.client.renderer.entity.model.SootyPigModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedPigRenderState;
import slexom.earthtojava.entity.base.E2JBasePigEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class SootyPigRenderer extends AgeableMobRenderer<E2JBasePigEntity, TexturedPigRenderState, SootyPigModel> {

    public SootyPigRenderer(Context context) {
        super(
                context,
                new SootyPigModel(context.bakeLayer(EntityModelLayersInit.SOOTY_PIG_ENTITY_MODEL_LAYER)),
                new SootyPigModel(context.bakeLayer(EntityModelLayersInit.SOOTY_PIG_ENTITY_MODEL_LAYER)),
                0.7F
        );
        addLayer(
                new SimpleEquipmentLayer<>(
                        this,
                        context.getEquipmentRenderer(),
                        EquipmentClientInfo.LayerType.PIG_SADDLE,
                        state -> state.saddle,
                        new SootyPigModel(context.bakeLayer(ModelLayers.PIG_SADDLE)),
                        new SootyPigModel(context.bakeLayer(ModelLayers.PIG_BABY_SADDLE))
                )
        );
    }

    @Override
    public Identifier getTextureLocation(TexturedPigRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public TexturedPigRenderState createRenderState() {
        return new TexturedPigRenderState();
    }

    @Override
    public void extractRenderState(E2JBasePigEntity entity, TexturedPigRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.saddle = entity.getItemBySlot(EquipmentSlot.SADDLE).copy();
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("pig", RegistryNames.SOOTY_PIG_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("pig", RegistryNames.SOOTY_PIG_REGISTRY_NAME);
    }
}
