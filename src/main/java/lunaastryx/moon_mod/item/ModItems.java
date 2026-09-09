package lunaastryx.moon_mod.item;

import lunaastryx.moon_mod.MoonMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {



    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM,new Identifier(MoonMod.MOD_ID, name), item);
    }

    public static void RegisterModItems() {
        MoonMod.LOGGER.info("Registering Items for " + MoonMod.MOD_ID);
    }
}
