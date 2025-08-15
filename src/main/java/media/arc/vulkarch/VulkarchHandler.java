package media.arc.vulkarch;

import media.arc.item.EterniteItems;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class VulkarchHandler {
    public static void transformPlayer(PlayerEntity player) {
        // Only run on server
        if (player.getWorld().isClient) return;

        // Give weapons
        player.getInventory().insertStack(new ItemStack(EterniteItems.ENERGY_SABER));
        player.getInventory().insertStack(new ItemStack(EterniteItems.ARPE));
        player.getInventory().insertStack(new ItemStack(EterniteItems.FLAMETHROWER));

        // Activate Vulkarch mode
        VulkarchComponent.get(player).activate(player);

        // Set max health to 40
        EntityAttributeInstance healthAttr = player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
        if (healthAttr != null) {
            healthAttr.setBaseValue(40.0);
        }
        player.setHealth(40.0f); // Syncs health change with client

        // Boost speed slightly
        EntityAttributeInstance speedAttr = player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.setBaseValue(0.16); // Default is 0.1, so +0.15 total
        }
    }
}