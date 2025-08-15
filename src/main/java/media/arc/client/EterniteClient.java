package media.arc.client;

import media.arc.item.FlamethrowerItem;
import media.arc.vulkarch.VulkarchComponent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.UUID;

public class EterniteClient implements ClientModInitializer {
    public static KeyBinding STRAFE_KEY;
    private static final HashMap<UUID, Long> strafeCooldowns = new HashMap<>();
    private static final HashMap<UUID, Long> flamethrowerLeftClickCooldowns = new HashMap<>();

    private static final Identifier FIREBALL_PACKET_ID = new Identifier("eternite", "flamethrower_fireball");

    @Override
    public void onInitializeClient() {
        STRAFE_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.eternite.strafe", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.movement"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || !VulkarchComponent.get(client.player).isActive()) return;

            UUID playerId = client.player.getUuid();
            long now = System.currentTimeMillis();

            // 🧃 STRAFE with 0.3s cooldown
            if (STRAFE_KEY.isPressed()) {
                long lastUse = strafeCooldowns.getOrDefault(playerId, 0L);
                if (now - lastUse >= 300) {
                    float forward = client.player.input.movementForward;
                    float sideways = client.player.input.movementSideways;

                    Vec3d look = client.player.getRotationVec(1.0F);
                    Vec3d strafe = look.multiply(forward)
                            .add(look.rotateY((float) Math.toRadians(90)).multiply(sideways));

                    if (!strafe.equals(Vec3d.ZERO)) {
                        Vec3d velocity = strafe.normalize().multiply(1.55);
                        client.player.addVelocity(velocity.x, 0, velocity.z);
                        strafeCooldowns.put(playerId, now);

                        client.player.getItemCooldownManager().set(client.player.getMainHandStack().getItem(), 6);
                    }
                }
            }

            // 🔥 Left-click fireball (only if holding Flamethrower)
            if (client.options.attackKey.isPressed()) {
                if (client.player.getMainHandStack().getItem() instanceof FlamethrowerItem) {
                    long lastShot = flamethrowerLeftClickCooldowns.getOrDefault(playerId, 0L);
                    if (now - lastShot >= 2000) {
                        ClientPlayNetworking.send(FIREBALL_PACKET_ID, PacketByteBufs.empty());
                        flamethrowerLeftClickCooldowns.put(playerId, now);
                    }
                }
            }
        });
    }
}


