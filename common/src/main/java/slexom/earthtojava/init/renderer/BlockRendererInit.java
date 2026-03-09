package slexom.earthtojava.init.renderer;

import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import slexom.earthtojava.init.BlockInit;

public class BlockRendererInit {
	private BlockRendererInit() {
		throw new IllegalStateException("Utility class");
	}

	public static void init() {
		RenderTypeRegistry.register(ChunkSectionLayer.CUTOUT, BlockInit.BUTTERCUP.get());
		RenderTypeRegistry.register(ChunkSectionLayer.CUTOUT, BlockInit.POTTED_BUTTERCUP.get());
		RenderTypeRegistry.register(ChunkSectionLayer.CUTOUT, BlockInit.PINK_DAISY.get());
		RenderTypeRegistry.register(ChunkSectionLayer.CUTOUT, BlockInit.POTTED_PINK_DAISY.get());
	}
}
