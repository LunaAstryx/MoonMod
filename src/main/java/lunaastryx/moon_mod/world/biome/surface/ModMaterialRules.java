package lunaastryx.moon_mod.world.biome.surface;

import lunaastryx.moon_mod.world.biome.ModBiomes;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;

public class ModMaterialRules {
    private static final MaterialRules.MaterialRule MOON_SAND = makeStateRule(Blocks.GRAVEL);
    private static final MaterialRules.MaterialRule MOON_STONE_SURFACE = makeStateRule(Blocks.STONE);
    private static final MaterialRules.MaterialRule RANDOM_BS_1 = makeStateRule(Blocks.GLOWSTONE);
    private static final MaterialRules.MaterialRule RANDOM_BS_2 = makeStateRule(Blocks.SEA_LANTERN);

    public static MaterialRules.MaterialRule make_rules() {
        MaterialRules.MaterialCondition isAtOrAboveWaterLevel = MaterialRules.water(-1, 0);

        MaterialRules.MaterialRule grassSurface = MaterialRules.sequence(MaterialRules.condition(isAtOrAboveWaterLevel, MOON_SAND), MOON_STONE_SURFACE);

        return MaterialRules.sequence(
          MaterialRules.sequence(MaterialRules.condition(MaterialRules.biome(ModBiomes.MOON_BIOME_1),
                  MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, RANDOM_BS_2)),
                  MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING, RANDOM_BS_1)),

                MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, grassSurface)
        );
    }

    private static MaterialRules.MaterialRule makeStateRule(Block block) {
        return MaterialRules.block(block.getDefaultState());
    }
}
