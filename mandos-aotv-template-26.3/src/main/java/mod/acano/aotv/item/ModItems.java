package mod.acano.aotv.item;

import mod.acano.aotv.MandoSAOTV;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import java.util.function.Function;

public class ModItems {

    public static final Item AspectOfTheEnd = 

	public static void RegisterModItems() {
        MandoSAOTV.LOGGER.info("Registering Items for" + MandoSAOTV.MOD_ID);
	}
    private static Item registerItems(String name, Function<Item.Properties, Item> function) {
		return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name)))));
	}

}
