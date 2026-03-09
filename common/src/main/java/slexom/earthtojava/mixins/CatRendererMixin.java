package slexom.earthtojava.mixins;

import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.feline.Cat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CatRenderer.class)
public class CatRendererMixin {
    @Unique
    final Identifier PEANUT_BUTTER_TEXTURE = Identifier.parse("earthtojavamobs:textures/mobs/cat/peanut_butter/peanut_butter_jellie.png");

    @Inject(at = @At("TAIL"), method = "extractRenderState")
    public void earth2java_extractRenderState(Cat cat, CatRenderState state, float partialTicks, CallbackInfo ci) {
        String catName = ChatFormatting.stripFormatting(cat.getName().getString());
        if ("Peanut Butter".equals(catName)) {
            state.texture = PEANUT_BUTTER_TEXTURE;
        }
    }

}
