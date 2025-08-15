package media.arc;

import media.arc.enchant.JetEnchantment;
import media.arc.item.EterniteItemGroup;
import media.arc.item.EterniteItems;
import media.arc.item.FlamethrowerItem;
import media.arc.vulkarch.VulkarchComponent;
import media.arc.vulkarch.VulkarchEvents;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemGroup;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Eternite implements ModInitializer {
	public static final String MOD_ID = "eternite";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}

	public static final Enchantment JET = Registry.register(
			Registry.ENCHANTMENT,
			new Identifier("eternite", "jet"),
			new JetEnchantment()
	);

	@Override
	public void onInitialize() {
		VulkarchEvents.init();
		ItemGroup eternite = EterniteItemGroup.ETERNITE;
		EterniteItems.registerEterniteItems();
		FlamethrowerItem.registerServerReceiver();
		EterniteItemGroup.init();

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
				if (VulkarchComponent.get(player).isActive()) {
					if (!player.getAbilities().allowFlying) {
						player.getAbilities().allowFlying = true;
						player.sendAbilitiesUpdate();
					}
					player.fallDistance = 0;
				}
			}
		});




		LOGGER.info("Launching Eternite");
	}
}