package lunaastryx.moon_mod.datagen;

import lunaastryx.moon_mod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Blocks;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {

        addDrop(ModBlocks.BLUEBERRY_PLANKS);
        addDrop(ModBlocks.BLUEBERRY_STAIRS);
        addDrop(ModBlocks.BLUEBERRY_FENCE);
        addDrop(ModBlocks.BLUEBERRY_FENCE_GATE);
        addDrop(ModBlocks.BLUEBERRY_BUTTON);
        addDrop(ModBlocks.BLUEBERRY_PRESSURE_PLATE);
        addDrop(ModBlocks.BLUEBERRY_TRAPDOOR);

        addDrop(ModBlocks.BLUEBERRY_DOOR, doorDrops(ModBlocks.BLUEBERRY_DOOR));
        addDrop(ModBlocks.BLUEBERRY_SLAB, slabDrops(ModBlocks.BLUEBERRY_SLAB));

        addDrop(ModBlocks.BLUEBERRY_LEAVES, leavesDrops(ModBlocks.BLUEBERRY_LEAVES, Blocks.BLUE_TERRACOTTA, 0.025f));
    }
}
