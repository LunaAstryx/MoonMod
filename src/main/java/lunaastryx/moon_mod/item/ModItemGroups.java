package lunaastryx.moon_mod.item;

import lunaastryx.moon_mod.MoonMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup MOON_MOD_GROUP = Registry.register(Registries.ITEM_GROUP,
            new Identifier(MoonMod.MOD_ID, "moon_mod"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.moon_mod"))
                    .icon(() -> new ItemStack(Blocks.END_STONE)).entries((displayContext, entries) -> {

                        entries.add(Blocks.END_STONE);

                    }).build());

    public static void RegisterModItemGroups() {
        MoonMod.LOGGER.info("Registering Mod Item Groups for " + MoonMod.MOD_ID);
    }
}
