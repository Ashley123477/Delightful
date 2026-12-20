package net.brnbrd.delightful.data.gen;

import java.util.Collections;
import java.util.List;
import net.brnbrd.delightful.Delightful;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Delightful.MODID)
public class Generators {

	// Gathering data
	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client e) {
		e.createProvider((output, lookup) -> new LootTableProvider(output, Collections.emptySet(),
				List.of(new LootTableProvider.SubProviderEntry(DelightfulBlockLoot::new, LootContextParamSets.BLOCK)), lookup));
		e.createProvider(DelightfulRecipeProvider.Runner::new);
		e.createBlockAndItemTags(DelightfulBlockTagProvider::new, (output, lookup, blockTags) -> new DelightfulItemTagProvider(output, lookup));
		e.createProvider(DelightfulEntityTagProvider::new);
		//e.createProvider(DelightfulLootModifierProvider::new);

		e.createProvider(DelightfulBlockStateProvider::new);
		e.createProvider(DelightfulItemModelProvider::new);
		e.createProvider(DelightfulLanguageProvider::new);
	}
}
