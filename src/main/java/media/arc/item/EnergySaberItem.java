package media.arc.item;

import media.arc.ability.DashComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class EnergySaberItem extends SwordItem {
    public EnergySaberItem(Settings settings) {
        // ToolMaterials.DIAMOND = durability & enchantability
        // 3 + 4 = 7 base attack damage (3 is internal, 4 is added)
        super(ToolMaterials.DIAMOND, 4, -2.2f, settings); // 1.8 attack speed = -2.2
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient) {
            DashComponent dash = DashComponent.get(user);
            if (dash.canDash(user)) {
                dash.performDash(user);
            } else {
                user.sendMessage(Text.literal("Dash is on cooldown."), true);
            }
        }
        return TypedActionResult.success(user.getStackInHand(hand));
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // Standard durability loss on hit
        stack.damage(1, attacker, (e) -> e.sendToolBreakStatus(Hand.MAIN_HAND));
        return super.postHit(stack, target, attacker);
    }

    @Override
    public boolean canRepair(ItemStack stack, ItemStack ingredient) {
        // Optional: force it to only be repairable with custom item
        return super.canRepair(stack, ingredient);
    }
}

