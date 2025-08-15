package media.arc.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.explosion.Explosion;

public class ARPEItem extends Item {
    public ARPEItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (!user.getWorld().isClient) {
            entity.addVelocity(0, 2, 0);
            entity.velocityModified = true;
            entity.getWorld().createExplosion(null, entity.getX(), entity.getY(), entity.getZ(), 2.0f, Explosion.DestructionType.NONE);
            entity.playSound(SoundEvents.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
        }
        return ActionResult.SUCCESS;
    }
}
