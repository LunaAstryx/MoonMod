package lunaastryx.moon_mod.datagen;

import lunaastryx.moon_mod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {

        getOrCreateTagBuilder(BlockTags.BEACON_BASE_BLOCKS)
                .add(Blocks.COPPER_BLOCK)
                .add(Blocks.WAXED_COPPER_BLOCK)
                .add(Blocks.CUT_COPPER)
                .add(Blocks.WAXED_CUT_COPPER)
                .add(Blocks.EXPOSED_COPPER)
                .add(Blocks.WAXED_EXPOSED_COPPER)
                .add(Blocks.EXPOSED_CUT_COPPER)
                .add(Blocks.WAXED_EXPOSED_CUT_COPPER)
                .add(Blocks.WEATHERED_COPPER)
                .add(Blocks.WAXED_WEATHERED_COPPER)
                .add(Blocks.WEATHERED_CUT_COPPER)
                .add(Blocks.WAXED_WEATHERED_COPPER)
                .add(Blocks.OXIDIZED_COPPER)
                .add(Blocks.WAXED_OXIDIZED_COPPER)
                .add(Blocks.OXIDIZED_CUT_COPPER)
                .add(Blocks.WAXED_OXIDIZED_CUT_COPPER);

        getOrCreateTagBuilder(BlockTags.PLANKS)
                .add(ModBlocks.BLUEBERRY_PLANKS);

        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.BLUEBERRY_LOG)
                .add(ModBlocks.STRIPPED_BLUEBERRY_LOG)
                .add(ModBlocks.BLUEBERRY_WOOD)
                .add(ModBlocks.STRIPPED_BLUEBERRY_WOOD);

        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .add(ModBlocks.BLUEBERRY_PLANKS)
                .add(ModBlocks.BLUEBERRY_LOG)
                .add(ModBlocks.BLUEBERRY_WOOD)
                .add(ModBlocks.STRIPPED_BLUEBERRY_LOG)
                .add(ModBlocks.STRIPPED_BLUEBERRY_WOOD)
                .add(ModBlocks.BLUEBERRY_DOOR)
                .add(ModBlocks.BLUEBERRY_TRAPDOOR)
                .add(ModBlocks.BLUEBERRY_BUTTON)
                .add(ModBlocks.BLUEBERRY_PRESSURE_PLATE)
                .add(ModBlocks.BLUEBERRY_SLAB)
                .add(ModBlocks.BLUEBERRY_STAIRS)
                .add(ModBlocks.BLUEBERRY_FENCE)
                .add(ModBlocks.BLUEBERRY_FENCE_GATE);

        getOrCreateTagBuilder(BlockTags.LEAVES)
                .add(ModBlocks.BLUEBERRY_LEAVES);

        getOrCreateTagBuilder(BlockTags.STAIRS)
                .add(ModBlocks.BLUEBERRY_STAIRS);
        getOrCreateTagBuilder(BlockTags.SLABS)
                .add(ModBlocks.BLUEBERRY_SLAB);

        getOrCreateTagBuilder(BlockTags.FENCES)
                .add(ModBlocks.BLUEBERRY_FENCE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(ModBlocks.BLUEBERRY_FENCE_GATE);
    }
}
