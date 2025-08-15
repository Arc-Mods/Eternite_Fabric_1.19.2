package media.arc.item;

import media.arc.vulkarch.VulkarchHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class VulkarchGeneratorItem extends Item {
    public VulkarchGeneratorItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient) {
            VulkarchHandler.transformPlayer(user);
        }
        return TypedActionResult.success(user.getStackInHand(hand), world.isClient);
    }
}

