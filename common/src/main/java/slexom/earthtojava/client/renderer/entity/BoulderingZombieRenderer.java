package slexom.earthtojava.client.renderer.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import slexom.earthtojava.client.renderer.entity.model.BoulderingZombieModel;
import slexom.earthtojava.client.renderer.entity.state.BoulderingZombieRenderState;
import slexom.earthtojava.entity.monster.BoulderingZombieEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class BoulderingZombieRenderer extends AbstractZombieRenderer<BoulderingZombieEntity, BoulderingZombieRenderState, BoulderingZombieModel> {

    public BoulderingZombieRenderer(EntityRendererProvider.Context context) {
        this(context, EntityModelLayersInit.BOULDERING_ZOMBIE_ENTITY_MODEL_LAYER, EntityModelLayersInit.BOULDERING_ZOMBIE_ENTITY_MODEL_LAYER, ModelLayers.ZOMBIE_ARMOR, ModelLayers.ZOMBIE_BABY_ARMOR);
    }

    public BoulderingZombieRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer, ModelLayerLocation babyLayer, ArmorModelSet<ModelLayerLocation> armorLayers, ArmorModelSet<ModelLayerLocation> babyArmorLayers) {
        super(
                context,
                new BoulderingZombieModel(context.bakeLayer(layer)),
                new BoulderingZombieModel(context.bakeLayer(babyLayer)),
                ArmorModelSet.bake(armorLayers, context.getModelSet(), BoulderingZombieModel::new),
                ArmorModelSet.bake(babyArmorLayers, context.getModelSet(), BoulderingZombieModel::new)
        );
    }

    @Override
    public Identifier getTextureLocation(BoulderingZombieRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public BoulderingZombieRenderState createRenderState() {
        return new BoulderingZombieRenderState();
    }

    @Override
    public void extractRenderState(BoulderingZombieEntity entity, BoulderingZombieRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("zombie", RegistryNames.BOULDERING_ZOMBIE_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("zombie", RegistryNames.BOULDERING_ZOMBIE_REGISTRY_NAME);
        state.climbing = entity.isClimbing();
    }

}
