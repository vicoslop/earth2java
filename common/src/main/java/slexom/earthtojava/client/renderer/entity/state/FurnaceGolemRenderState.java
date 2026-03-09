package slexom.earthtojava.client.renderer.entity.state;

import net.minecraft.client.renderer.entity.state.IronGolemRenderState;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class FurnaceGolemRenderState extends IronGolemRenderState {
    public @Nullable Identifier texture;
    public boolean angry;
}
