package mod.acano.aotv.item;

import java.util.function.Function;

import mod.acano.aotv.MandoSAOTV;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.IronBarsBlock;

// Don't forget to make the Item Key in ModItemIds.java

public class ModItems {

    public static final ToolMaterial AOTE_MATERIAL = new ToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 
		656, 
		1, 
		1.5f, 
		55, 
		ItemTags.DIAMOND_TOOL_MATERIALS);

	public static final Item AspectOfTheEnd = register(
		ModItemIds.AspectOfTheEnd, 
		Item::new,
		new Item.Properties().sword(AOTE_MATERIAL, 6, 1.6f)
	
	);

	

	public static void RegisterModItems() {
        MandoSAOTV.LOGGER.info("Registering Items for" + MandoSAOTV.MOD_ID);
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> output.accept(AspectOfTheEnd));
	}
    //private static Item registerItems(String name, Function<Item.Properties, Item> function) {
	//	return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name)))));

	//}
	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
		// Create the item instance.
		Item item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}

}
