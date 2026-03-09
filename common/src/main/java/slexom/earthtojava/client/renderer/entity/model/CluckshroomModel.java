package slexom.earthtojava.client.renderer.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.animal.chicken.ChickenModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;

@Environment(EnvType.CLIENT)
public class CluckshroomModel extends ChickenModel {
    private final ModelPart head;

    public CluckshroomModel(ModelPart root) {
        super(root);
        this.head = root.getChild(PartNames.HEAD);
    }

    public ModelPart getHead() {
        return this.head;
    }
}
