package media.arc.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;

public class EterniteArmorItem extends ArmorItem implements EterniteArmorItemInt {
    public EterniteArmorItem(EquipmentSlot type, Settings settings) {
        super(EterniteArmorMaterial.ETERNITE, type, settings);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return "eternite:models/armor/eternite_layer_" + (slot == EquipmentSlot.LEGS ? "2" : "1") + ".png";

    }
}