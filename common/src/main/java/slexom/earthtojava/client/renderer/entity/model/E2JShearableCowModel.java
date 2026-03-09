package slexom.earthtojava.client.renderer.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelPart;
import slexom.earthtojava.client.renderer.entity.state.ShearableCowRenderState;

@Environment(EnvType.CLIENT)
public class E2JShearableCowModel extends CowModel {
    public E2JShearableCowModel(ModelPart root) {
        super(root);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        if (state instanceof ShearableCowRenderState shearableState) {
            getHead().y = 4.0F + shearableState.headEatPositionScale * 7.0F;
            getHead().xRot = shearableState.headEatAngleScale;
        }
    }
}
