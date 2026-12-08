package mod.acano.aotv.item;

import java.util.function.Function;

import mod.acano.aotv.MandoSAOTV;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;x
import net.minecraft.world.item.Item;

public class ModItems {

    public static final Item AspectOfTheEnd = registerItems("aspect_of_the_end", Item::new);

	public static void RegisterModItems() {
        MandoSAOTV.LOGGER.info("Registering Items for" + MandoSAOTV.MOD_ID);
	}
    private static Item registerItems(String name, Function<Item.Properties, Item> function) {
		return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name)))));

	}
	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
		// Create the item instance.
		Item item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}

}
