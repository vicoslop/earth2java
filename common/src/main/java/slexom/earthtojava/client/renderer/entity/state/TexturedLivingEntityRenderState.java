package slexom.earthtojava.client.renderer.entity.state;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class TexturedLivingEntityRenderState extends LivingEntityRenderState {
    public @Nullable Identifier texture;
}
