package mod.acano.aotv.item;

import java.util.function.Function;

import mod.acano.aotv.MandoSAOTV;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final Item AspectOfTheEnd = registerItems("aspect_of_the_end", Item::new);

	public static void RegisterModItems() {
        MandoSAOTV.LOGGER.info("Registering Items for" + MandoSAOTV.MOD_ID);
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> output.accept(AspectOfTheEnd));
	}
    private static Item registerItems(String name, Function<Item.Properties, Item> function) {
		return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MandoSAOTV.MOD_ID, name)))));
	}

}
