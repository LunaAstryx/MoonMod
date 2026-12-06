package lunaastryx.moon_mod.datagen;

import lunaastryx.moon_mod.block.ModBlocks;
import lunaastryx.moon_mod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

        BlockStateModelGenerator.BlockTexturePool blueberrypool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.BLUEBERRY_PLANKS);

        /*blueberrypool.stairs(ModBlocks.BLUEBERRY_STAIRS);
        blueberrypool.slab(ModBlocks.BLUEBERRY_SLAB);
        blueberrypool.button(ModBlocks.BLUEBERRY_BUTTON);
        blueberrypool.pressurePlate(ModBlocks.BLUEBERRY_PRESSURE_PLATE);
        blueberrypool.fenceGate(ModBlocks.BLUEBERRY_FENCE_GATE);
        blueberrypool.fence(ModBlocks.BLUEBERRY_FENCE);

        blockStateModelGenerator.registerDoor(ModBlocks.BLUEBERRY_DOOR);
        blockStateModelGenerator.registerTrapdoor(ModBlocks.BLUEBERRY_TRAPDOOR);*/

        blockStateModelGenerator.registerLog(ModBlocks.BLUEBERRY_LOG).log(ModBlocks.BLUEBERRY_LOG).wood(ModBlocks.BLUEBERRY_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.STRIPPED_BLUEBERRY_LOG).log(ModBlocks.STRIPPED_BLUEBERRY_LOG).wood(ModBlocks.STRIPPED_BLUEBERRY_WOOD);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BLUEBERRY_LEAVES);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.PUFFER_TRIM_ITEM, Models.GENERATED);
    }
}
