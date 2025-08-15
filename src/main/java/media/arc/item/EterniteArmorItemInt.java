package media.arc.item;

import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Wearable;

public interface EterniteArmorItemInt extends ItemConvertible, FabricItem, Wearable {
    String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type);
}
