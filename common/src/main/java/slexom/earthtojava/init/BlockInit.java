package slexom.earthtojava.init;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import slexom.earthtojava.Earth2JavaMod;
import slexom.earthtojava.block.CarvedMelonBlock;
import slexom.earthtojava.block.RainbowBedBlock;
import slexom.earthtojava.utils.Utils;

public final class BlockInit {

    public static final RegistrySupplier<Block> BUTTERCUP;
    public static final RegistrySupplier<Block> CARVED_MELON;
    public static final RegistrySupplier<Block> MELON_GOLEM_HEAD_BLINK;
    public static final RegistrySupplier<Block> MELON_GOLEM_HEAD_SHOOT;
    public static final RegistrySupplier<Block> MELON_LANTERN;
    public static final RegistrySupplier<Block> PINK_DAISY;
    public static final RegistrySupplier<FlowerPotBlock> POTTED_BUTTERCUP;
    public static final RegistrySupplier<FlowerPotBlock> POTTED_PINK_DAISY;
    public static final RegistrySupplier<Block> RAINBOW_BED;
    public static final RegistrySupplier<Block> RAINBOW_CARPET;
    public static final RegistrySupplier<Block> RAINBOW_WOOL;


    static {
        BUTTERCUP = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("buttercup"), () -> new FlowerBlock(MobEffects.JUMP_BOOST, 5.0F, flowerSettings("buttercup")));
        PINK_DAISY = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("pink_daisy"), () -> new FlowerBlock(MobEffects.JUMP_BOOST, 5.0F, flowerSettings("pink_daisy")));
        CARVED_MELON = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("carved_melon"), () -> new CarvedMelonBlock(carvedMelonSettings("carved_melon")));
        MELON_GOLEM_HEAD_BLINK = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("melon_golem_blink"), () -> new CarvedMelonBlock(carvedMelonSettings("melon_golem_blink")));
        MELON_GOLEM_HEAD_SHOOT = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("melon_golem_shoot"), () -> new CarvedMelonBlock(carvedMelonSettings("melon_golem_shoot")));
        MELON_LANTERN = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("melon_lantern"), () -> new CarvedMelonBlock(carvedMelonSettings("melon_lantern").lightLevel(state -> 15)));
        POTTED_BUTTERCUP = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("potted_buttercup"), () -> new FlowerPotBlock(BUTTERCUP.get(), pottedFlowerSettings("potted_buttercup")));
        POTTED_PINK_DAISY = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("potted_pink_daisy"), () -> new FlowerPotBlock(PINK_DAISY.get(), pottedFlowerSettings("potted_pink_daisy")));
        RAINBOW_BED = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("rainbow_bed"), () -> new RainbowBedBlock(DyeColor.WHITE, rainbowBedSettings()));
        RAINBOW_CARPET = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("rainbow_carpet"), () -> new CarpetBlock(rainbowCarpetSettings()));
        RAINBOW_WOOL = Earth2JavaMod.BLOCK_REGISTRAR.register(Utils.modIdentifierOf("rainbow_wool"), () -> new Block(rainbowWoolSettings()));
    }

    private BlockInit() {
        throw new IllegalStateException("Utility class");
    }

    public static void init() {

    }

    public static void onPostInit() {
        registerCompostable();
        registerFlammable();
    }

    public static void registerCompostable() {
        ComposterBlock.COMPOSTABLES.put(BUTTERCUP.get().asItem(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(PINK_DAISY.get().asItem(), 0.65F);
    }

    public static void registerFlammable() {
        flammableBlock(BUTTERCUP.get(), 60, 100);
        flammableBlock(PINK_DAISY.get(), 60, 100);
        flammableBlock(RAINBOW_CARPET.get(), 60, 20);
        flammableBlock(RAINBOW_WOOL.get(), 30, 60);
    }

    private static void flammableBlock(Block block, int encouragement, int flammability) {
        FireBlock fire = (FireBlock) Blocks.FIRE;
        fire.setFlammable(block, encouragement, flammability);
    }

    private static ResourceKey<Block> blockKey(String registryName) {
        return ResourceKey.create(Registries.BLOCK, Utils.modIdentifierOf(registryName));
    }

    private static BlockBehaviour.Properties flowerSettings(String registryName) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .instabreak()
                .sound(SoundType.GRASS)
                .offsetType(BlockBehaviour.OffsetType.XZ)
                .pushReaction(PushReaction.DESTROY)
                .setId(blockKey(registryName));
    }

    private static BlockBehaviour.Properties carvedMelonSettings(String registryName) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_LIGHT_GREEN)
                .strength(1.0F)
                .sound(SoundType.WOOD)
                .isValidSpawn((state, world, pos, type) -> true)
                .pushReaction(PushReaction.DESTROY)
                .setId(blockKey(registryName));
    }

    private static BlockBehaviour.Properties pottedFlowerSettings(String registryName) {
        return BlockBehaviour.Properties.of()
                .instabreak()
                .noOcclusion()
                .pushReaction(PushReaction.DESTROY)
                .setId(blockKey(registryName));
    }

    private static BlockBehaviour.Properties rainbowBedSettings() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOL)
                .sound(SoundType.WOOD)
                .strength(0.2F)
                .noOcclusion()
                .ignitedByLava()
                .pushReaction(PushReaction.DESTROY)
                .setId(blockKey("rainbow_bed"));
    }

    private static BlockBehaviour.Properties rainbowCarpetSettings() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.SNOW)
                .strength(0.1F)
                .sound(SoundType.WOOL)
                .ignitedByLava()
                .setId(blockKey("rainbow_carpet"));
    }

    private static BlockBehaviour.Properties rainbowWoolSettings() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.SNOW)
                .instrument(NoteBlockInstrument.GUITAR)
                .strength(0.8F)
                .sound(SoundType.WOOL)
                .ignitedByLava()
                .setId(blockKey("rainbow_wool"));
    }


}
