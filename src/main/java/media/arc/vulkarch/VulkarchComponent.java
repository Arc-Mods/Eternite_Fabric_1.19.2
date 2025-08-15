package media.arc.vulkarch;

import net.minecraft.entity.player.PlayerEntity;

import java.util.HashMap;
import java.util.UUID;

public class VulkarchComponent {
    private static final HashMap<UUID, VulkarchComponent> components = new HashMap<>();

    public static VulkarchComponent get(PlayerEntity player) {
        return components.computeIfAbsent(player.getUuid(), uuid -> new VulkarchComponent());
    }

    private boolean active = false;

    public boolean isActive() {
        return active;
    }

    public void activate(PlayerEntity player) {
        active = true;
        player.getAbilities().allowFlying = true;
        player.getAbilities().flying = true;
        player.sendAbilitiesUpdate();
    }

    public void deactivate(PlayerEntity player) {
        active = false;
        player.getAbilities().allowFlying = false;
        player.getAbilities().flying = false;
        player.sendAbilitiesUpdate();
    }

    // For generic use
    public void deactivate() {
        active = false;
    }
}