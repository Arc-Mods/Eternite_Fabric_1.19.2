package media.arc.item;

import media.arc.Eternite;
import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class EterniteItemGroup {
    public static final ItemGroup ETERNITE = FabricItemGroupBuilder.build(
            new Identifier(Eternite.MOD_ID, "eternite"),
            () -> new ItemStack(EterniteItems.FLAMETHROWER)
    );

    public static void init() {
        // this just ensures class loading if needed
    }
}

