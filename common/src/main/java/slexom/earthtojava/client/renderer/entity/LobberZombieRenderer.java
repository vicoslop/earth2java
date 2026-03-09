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
import slexom.earthtojava.client.renderer.entity.model.LobberZombieModel;
import slexom.earthtojava.client.renderer.entity.state.TexturedZombieRenderState;
import slexom.earthtojava.entity.monster.LobberZombieEntity;
import slexom.earthtojava.init.EntityModelLayersInit;
import slexom.earthtojava.init.RegistryNames;

@Environment(EnvType.CLIENT)
public class LobberZombieRenderer extends AbstractZombieRenderer<LobberZombieEntity, TexturedZombieRenderState, LobberZombieModel> {

    public LobberZombieRenderer(EntityRendererProvider.Context context) {
        this(context, EntityModelLayersInit.LOBBER_ZOMBIE_ENTITY_MODEL_LAYER, EntityModelLayersInit.LOBBER_ZOMBIE_ENTITY_MODEL_LAYER, ModelLayers.ZOMBIE_ARMOR, ModelLayers.ZOMBIE_BABY_ARMOR);
    }

    public LobberZombieRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer, ModelLayerLocation babyLayer, ArmorModelSet<ModelLayerLocation> armorLayers, ArmorModelSet<ModelLayerLocation> babyArmorLayers) {
        super(
                context,
                new LobberZombieModel(context.bakeLayer(layer)),
                new LobberZombieModel(context.bakeLayer(babyLayer)),
                ArmorModelSet.bake(armorLayers, context.getModelSet(), LobberZombieModel::new),
                ArmorModelSet.bake(babyArmorLayers, context.getModelSet(), LobberZombieModel::new)
        );
    }

    @Override
    public Identifier getTextureLocation(TexturedZombieRenderState state) {
        return state.texture != null ? state.texture : MissingTextureAtlasSprite.getLocation();
    }

    @Override
    public TexturedZombieRenderState createRenderState() {
        return new TexturedZombieRenderState();
    }

    @Override
    public void extractRenderState(LobberZombieEntity entity, TexturedZombieRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = entity.blinkManager.getBlinkRemainingTicks() > 0
                ? TextureUtils.getTextureIdentifier("zombie", RegistryNames.LOBBER_ZOMBIE_REGISTRY_NAME, "blink")
                : TextureUtils.getTextureIdentifier("zombie", RegistryNames.LOBBER_ZOMBIE_REGISTRY_NAME);
    }

}
