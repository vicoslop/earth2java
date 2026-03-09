package slexom.earthtojava.client.renderer.entity.state;

import net.minecraft.client.renderer.entity.state.SnowGolemRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class MelonGolemRenderState extends SnowGolemRenderState {
    public @Nullable Identifier texture;
    public @Nullable BlockState headBlockState;
}
