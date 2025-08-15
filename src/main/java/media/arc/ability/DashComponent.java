package media.arc.ability;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class DashComponent {
    private static final HashMap<UUID, DashComponent> components = new HashMap<>();

    public static DashComponent get(PlayerEntity player) {
        return components.computeIfAbsent(player.getUuid(), uuid -> new DashComponent());
    }

    private int dashCount = 0;

    public boolean canDash(PlayerEntity player) {
        return !player.getItemCooldownManager().isCoolingDown(player.getMainHandStack().getItem());
    }

    public void performDash(PlayerEntity player) {
        World world = player.getWorld();
        Vec3d look = player.getRotationVec(1.0F);

        //  Dash speed tuned to match +0.16 base movement (but feel faster)
        float speed = 4.5F; // tweakeroonies
        player.setVelocity(look.x * speed, look.y * speed, look.z * speed);
        player.velocityModified = true;

        //  SFX
        world.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ITEM_TRIDENT_RIPTIDE_3, SoundCategory.PLAYERS, 1.0f, 1.0f);

        // AOE slash on dash or smth i tried
        Box hitbox = player.getBoundingBox().expand(2.5); // 2.5-block radius
        List<Entity> targets = world.getOtherEntities(player, hitbox, entity -> entity instanceof LivingEntity && entity.isAttackable());

        for (Entity target : targets) {
            if (target instanceof LivingEntity living) {
                living.damage(DamageSource.thorns(player.getRecentDamageSource().getAttacker()), 6.0F); // 6 damage flat AOE
                // knockback effect
                Vec3d away = living.getPos().subtract(player.getPos()).normalize().multiply(0.5);
                living.addVelocity(away.x, 0.2, away.z);
            }
        }

        dashCount++;

        //  Cooldown logic
        if (dashCount < 3) {
            player.getItemCooldownManager().set(player.getMainHandStack().getItem(), 10); // 0.5 sec
        } else {
            player.getItemCooldownManager().set(player.getMainHandStack().getItem(), 60); // 3 sec
            dashCount = 0;
        }

        // ️ Rubberband protection
        if (player instanceof ServerPlayerEntity serverPlayer) {
            serverPlayer.networkHandler.requestTeleport(
                    player.getX(), player.getY(), player.getZ(),
                    player.getYaw(), player.getPitch()
            );
        }
    }
}