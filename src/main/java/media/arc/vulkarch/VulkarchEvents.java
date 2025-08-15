package media.arc.vulkarch;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.minecraft.server.network.ServerPlayerEntity;

public class VulkarchEvents {
    public static void init() {
        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((world, entity, killedEntity) -> {
            if (killedEntity instanceof ServerPlayerEntity deadPlayer) {
                VulkarchComponent.get(deadPlayer).deactivate(); // reset only on player death
            }
        });
    }
}

