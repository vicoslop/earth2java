package slexom.earthtojava.mixins;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import net.minecraft.client.renderer.special.BedSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slexom.earthtojava.init.BlockInit;

/**
 * Mixin to add the rainbow bed to the special block renderer mapping.
 * This allows the rainbow bed to render correctly as an item.
 */
@Mixin(SpecialModelRenderers.class)
public class SpecialModelRenderersMixin {

    @Inject(method = "createBlockRenderers", at = @At("RETURN"), cancellable = true)
    private static void earth2java_addRainbowBedSpecialRenderer(SpecialModelRenderer.BakingContext context,
            CallbackInfoReturnable<java.util.Map<Block, SpecialModelRenderer<?>>> cir) {
        // Get the original map and create a mutable copy
        java.util.Map<Block, SpecialModelRenderer<?>> originalMap = cir.getReturnValue();
        Builder<Block, SpecialModelRenderer<?>> builder = ImmutableMap.builder();
        builder.putAll(originalMap);

        // Add rainbow bed with our custom special renderer
        if (BlockInit.RAINBOW_BED.get() != null) {
            BedSpecialRenderer.Unbaked rainbowBedRenderer = new BedSpecialRenderer.Unbaked(
                    Identifier.parse("earthtojavamobs:entity/bed/rainbow"));
            SpecialModelRenderer<?> bakedRenderer = rainbowBedRenderer.bake(context);
            if (bakedRenderer != null) {
                builder.put(BlockInit.RAINBOW_BED.get(), bakedRenderer);
            }
        }

        cir.setReturnValue(builder.build());
    }
}
