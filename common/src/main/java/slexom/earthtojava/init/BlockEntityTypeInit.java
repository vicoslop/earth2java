package slexom.earthtojava.init;

import dev.architectury.registry.registries.RegistrySupplier;
import java.lang.reflect.Constructor;
import java.lang.reflect.Proxy;
import java.util.Set;
import java.util.function.BiFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import slexom.earthtojava.Earth2JavaMod;
import slexom.earthtojava.block.entity.RainbowBedBlockEntity;
import slexom.earthtojava.utils.Utils;

public final class BlockEntityTypeInit {

    public static final RegistrySupplier<BlockEntityType<RainbowBedBlockEntity>> RAINBOW_BED;

    static {
        RAINBOW_BED = Earth2JavaMod.BLOCK_ENTITY_TYPE_REGISTRAR.register(
                Utils.modIdentifierOf("rainbow_bed"),
                () -> createType(RainbowBedBlockEntity::new, BlockInit.RAINBOW_BED.get())
        );
    }

    @SuppressWarnings("unchecked")
    private static <T extends net.minecraft.world.level.block.entity.BlockEntity> BlockEntityType<T> createType(
            BiFunction<BlockPos, BlockState, T> factory,
            Block... validBlocks
    ) {
        try {
            Class<?> supplierClass = Class.forName("net.minecraft.world.level.block.entity.BlockEntityType$BlockEntitySupplier");
            Object supplier = Proxy.newProxyInstance(
                    BlockEntityTypeInit.class.getClassLoader(),
                    new Class<?>[]{supplierClass},
                    (proxy, method, args) -> method.getName().equals("create") ? factory.apply((BlockPos) args[0], (BlockState) args[1]) : null
            );
            Constructor<BlockEntityType> constructor = BlockEntityType.class.getDeclaredConstructor(supplierClass, Set.class);
            constructor.setAccessible(true);
            return constructor.newInstance(supplier, Set.of(validBlocks));
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Failed to create block entity type", exception);
        }
    }

    private BlockEntityTypeInit() {
        throw new IllegalStateException("Utility class");
    }

    public static void init() {
    }

}
