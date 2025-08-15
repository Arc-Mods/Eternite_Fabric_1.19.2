package media.arc.item;

import media.arc.Eternite;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.util.Rarity;
import net.minecraft.util.registry.Registry;

public class EterniteItems {
    // basic items
    public static final Item FLAMETHROWER = register("flamethrower", new FlamethrowerItem(new FabricItemSettings().maxCount(1).group(EterniteItemGroup.ETERNITE).rarity(Rarity.RARE)));
    public static final Item ARPE = register("arpe", new ARPEItem(new FabricItemSettings().maxCount(1).group(EterniteItemGroup.ETERNITE).rarity(Rarity.EPIC)));
    public static final Item ENERGY_SABER = register("energy_saber", new EnergySaberItem(new FabricItemSettings().maxCount(1).group(EterniteItemGroup.ETERNITE).rarity(Rarity.RARE)));
    public static final Item VULKARCH_GENERATOR = register("vulkarch_generator", new VulkarchGeneratorItem(new FabricItemSettings().maxCount(1).group(EterniteItemGroup.ETERNITE).rarity(Rarity.EPIC)));
    public static final Item ETERNITE_INGOT = register("eternite_ingot", new Item(new Item.Settings().group(EterniteItemGroup.ETERNITE)));

    // armor
    public static final ArmorMaterial ETERNITE_MATERIAL = new EterniteArmorMaterial();

    public static final Item ETERNITE_HELMET = register("eternite_helmet",
            new EterniteArmorItem(EquipmentSlot.HEAD, new Item.Settings().group(EterniteItemGroup.ETERNITE)));

    public static final Item ETERNITE_CHESTPLATE = register("eternite_chestplate",
            new EterniteArmorItem(EquipmentSlot.CHEST, new Item.Settings().group(EterniteItemGroup.ETERNITE)));

    public static final Item ETERNITE_LEGGINGS = register("eternite_leggings",
            new EterniteArmorItem(EquipmentSlot.LEGS, new Item.Settings().group(EterniteItemGroup.ETERNITE)));

    public static final Item ETERNITE_BOOTS = register("eternite_boots",
            new EterniteArmorItem(EquipmentSlot.FEET, new Item.Settings().group(EterniteItemGroup.ETERNITE)));


    // registry method
    public static void registerEterniteItems() {
        Eternite.LOGGER.info("Registering Eternite items");
                // nothing needs to go here — all registration is done statically
    }

    // Additional registry method, makes things a bit easier
    private static Item register(String name, Item item) {
        return Registry.register(Registry.ITEM, Eternite.id(name), item);
    }
}
