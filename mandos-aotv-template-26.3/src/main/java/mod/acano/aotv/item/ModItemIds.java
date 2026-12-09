package mod.acano.aotv.item;

import mod.acano.aotv.MandoSAOTV;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
//Create Item IDs here, then make the actual items themselves in ModItems.java


public class ModItemIds {
	public static ResourceKey<Item> create(String name) {
		// Create the item key.
		return ResourceKey.create(Registries.ITEM, MandoSAOTV.id(name));
	}
	//create key for AOTE
	public static final ResourceKey<Item> AspectOfTheEnd = create("aspect_of_the_end");
	//create key for what repairs AOTE
	public static final TagKey<Item> RepairsAOTE = TagKey.create(BuiltInRegistries.ITEM.key(), MandoSAOTV.id("repairs_aote_line"));
}
