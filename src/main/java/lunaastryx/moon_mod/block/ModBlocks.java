package lunaastryx.moon_mod.block;

import lunaastryx.moon_mod.MoonMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block BLUEBERRY_PLANKS = registerBlock("blueberry_planks",
            new Block(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS)));

    public static final Block BLUEBERRY_STAIRS = registerBlock("blueberry_stairs",
            new StairsBlock(ModBlocks.BLUEBERRY_PLANKS.getDefaultState(), FabricBlockSettings.copyOf(Blocks.CHERRY_STAIRS)));
    public static final Block BLUEBERRY_SLAB = registerBlock("blueberry_slab",
            new SlabBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_SLAB)));

    public static final Block BLUEBERRY_BUTTON = registerBlock("blueberry_button",
            new ButtonBlock(FabricBlockSettings.copyOf(Blocks.OAK_BUTTON), BlockSetType.CHERRY, 10, true));
    public static final Block BLUEBERRY_PRESSURE_PLATE = registerBlock("blueberry_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, FabricBlockSettings.copyOf(Blocks.CHERRY_PRESSURE_PLATE), BlockSetType.CHERRY));

    public static final Block BLUEBERRY_FENCE = registerBlock("blueberry_fence",
            new FenceBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_FENCE)));
    public static final Block BLUEBERRY_FENCE_GATE = registerBlock("blueberry_fence_gate",
            new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_FENCE_GATE), WoodType.CHERRY));

    public static final Block BLUEBERRY_DOOR = registerBlock("blueberry_door",
            new DoorBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_DOOR).nonOpaque(), BlockSetType.CHERRY));
    public static final Block BLUEBERRY_TRAPDOOR = registerBlock("blueberry_trapdoor",
            new TrapdoorBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_TRAPDOOR).nonOpaque(), BlockSetType.CHERRY));

    public static final Block BLUEBERRY_LOG = registerBlock("blueberry_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_LOG)));
    public static final Block STRIPPED_BLUEBERRY_LOG = registerBlock("stripped_blueberry_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_CHERRY_LOG)));
    public static final Block BLUEBERRY_WOOD = registerBlock("blueberry_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_WOOD)));
    public static final Block STRIPPED_BLUEBERRY_WOOD = registerBlock("stripped_blueberry_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_CHERRY_WOOD)));

    public static final Block BLUEBERRY_LEAVES = registerBlock("blueberry_leaves",
            new LeavesBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_LEAVES).nonOpaque()));


    private static void addBlocksToNaturalTabItemGroup(FabricItemGroupEntries entries) {
        entries.add(ModBlocks.BLUEBERRY_LEAVES);
    }

    private static void addBlocksToBuildingBlocksTabItemGroup(FabricItemGroupEntries entries) {
        entries.add(ModBlocks.BLUEBERRY_LOG);
        entries.add(ModBlocks.STRIPPED_BLUEBERRY_LOG);
        entries.add(ModBlocks.BLUEBERRY_WOOD);
        entries.add(ModBlocks.STRIPPED_BLUEBERRY_WOOD);

        entries.add(ModBlocks.BLUEBERRY_PLANKS);
        entries.add(ModBlocks.BLUEBERRY_STAIRS);
        entries.add(ModBlocks.BLUEBERRY_SLAB);
        entries.add(ModBlocks.BLUEBERRY_FENCE);
        entries.add(ModBlocks.BLUEBERRY_FENCE_GATE);
        entries.add(ModBlocks.BLUEBERRY_DOOR);
        entries.add(ModBlocks.BLUEBERRY_TRAPDOOR);
        entries.add(ModBlocks.BLUEBERRY_PRESSURE_PLATE);
        entries.add(ModBlocks.BLUEBERRY_BUTTON);

    }

    private static Block registerBlock(String name, Block block) {
        return Registry.register(Registries.BLOCK, new Identifier(MoonMod.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(MoonMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void RegisterModBlocks() {
        MoonMod.LOGGER.info("Registering Mod Blocks for " + MoonMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(ModBlocks::addBlocksToNaturalTabItemGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(ModBlocks::addBlocksToBuildingBlocksTabItemGroup);
    }
}
