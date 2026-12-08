package mod.acano.aotv.item;

import mod.acano.aotv.MandoSAOTV;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
	public static ResourceKey<Item> create(String name) {
		// Create the item key.
		return ResourceKey.create(Registries.ITEM, MandoSAOTV.id(name));
	}
	public static final ResourceKey<Item> AspectOfTheEnd = create("aspect_of_the_end");
}
