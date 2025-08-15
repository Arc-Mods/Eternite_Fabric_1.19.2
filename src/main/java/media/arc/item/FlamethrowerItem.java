package media.arc.item;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class FlamethrowerItem extends Item {
    public static final Identifier FIREBALL_PACKET_ID = new Identifier("eternite", "fire_big_fireball");
    private static final int NORMAL_OVERHEAT_TICKS = 100;
    private static final int JET_OVERHEAT_TICKS = 50;
    private static final int OVERHEAT_COOLDOWN_TICKS = 60;

    public FlamethrowerItem(Settings settings) {
        super(settings);
    }

    public static void registerServerReceiver() {
        ServerPlayNetworking.registerGlobalReceiver(FIREBALL_PACKET_ID, (server, player, handler, buf, sender) -> {
            server.execute(() -> {
                if (player.getMainHandStack().getItem() instanceof FlamethrowerItem flamethrower) {
                    flamethrower.fireBigFireball(player);
                }
            });
        });
    }

    @Override
    public int getMaxUseTime(ItemStack stack) {
        return 72000;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (user.isSneaking()) {
            if (world.isClient) {
                net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(FIREBALL_PACKET_ID, PacketByteBufs.empty());
            }
            return TypedActionResult.success(user.getStackInHand(hand), world.isClient);
        }

        user.setCurrentHand(hand); // normal hold flamethrower behavior
        return TypedActionResult.consume(user.getStackInHand(hand));
    }

    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        if (!(user instanceof PlayerEntity player) || world.isClient) return;

        int useTicks = getMaxUseTime(stack) - remainingUseTicks;
        boolean jet = stack.hasEnchantments() && stack.getEnchantments()
                .toString().contains("eternite:jet"); // Better way if tracked directly later

        int overheatTicks = jet ? JET_OVERHEAT_TICKS : NORMAL_OVERHEAT_TICKS;

        if (useTicks % 5 == 0 && useTicks < overheatTicks) {
            Vec3d look = player.getRotationVec(1.0f);
            Vec3d offset = look.multiply(1.0);

            int fireballCount = jet ? 1 : 2;

            for (int i = 0; i < fireballCount; i++) {
                SmallFireballEntity fireball = new SmallFireballEntity(
                        world, player,
                        jet ? look.x : look.x + randomOffset(world),
                        jet ? look.y : look.y + randomOffset(world),
                        jet ? look.z : look.z + randomOffset(world)
                );
                fireball.setPos(player.getX() + offset.x, player.getEyeY(), player.getZ() + offset.z);
                world.spawnEntity(fireball);
            }

            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ITEM_FIRECHARGE_USE, SoundCategory.PLAYERS, 0.6f, 1.2f);
        }

        if (useTicks == overheatTicks) {
            player.stopUsingItem();
            player.setOnFireFor(4);
            player.damage(DamageSource.ON_FIRE, 4.0f);
            player.getItemCooldownManager().set(this, OVERHEAT_COOLDOWN_TICKS);
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ENTITY_BLAZE_HURT, SoundCategory.PLAYERS, 1.0f, 0.8f);
        }
    }


    private double randomOffset(World world) {
        return (world.random.nextDouble() - 0.5) * 0.3;
    }

    public void fireBigFireball(PlayerEntity player) {
        if (player.getWorld().isClient) return;

        if (!player.getItemCooldownManager().isCoolingDown(this)) {
            Vec3d look = player.getRotationVec(1.0f);

            FireballEntity bigFireball = new FireballEntity(
                    player.getWorld(), player,
                    look.x, look.y, look.z,
                    2
            );

            bigFireball.setPos(player.getX() + look.x, player.getEyeY(), player.getZ() + look.z);
            player.getWorld().spawnEntity(bigFireball);

            player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ENTITY_GHAST_SHOOT, SoundCategory.PLAYERS, 1.0f, 1.0f);

            player.getItemCooldownManager().set(this, 40);
        }
    }
}