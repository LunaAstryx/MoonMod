package lunaastryx.moon_mod.item;

import lunaastryx.moon_mod.MoonMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item PUFFER_TRIM_ITEM = registerItem("puffer_armor_trim_smithing_template",
            SmithingTemplateItem.of(new Identifier("moon_mod", "puffer_armor_trim")));

    private static void addItemsToCombatItemGroup(FabricItemGroupEntries entries) {

    }

    private static void addItemsToIngredientsItemGroup(FabricItemGroupEntries entries) {
        entries.add(ModItems.PUFFER_TRIM_ITEM);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM,new Identifier(MoonMod.MOD_ID, name), item);
    }

    public static void RegisterModItems() {
        MoonMod.LOGGER.info("Registering Items for " + MoonMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemsToCombatItemGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToIngredientsItemGroup);
    }
}
