package net.brnbrd.delightful.data.gen;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.brnbrd.delightful.Delightful;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Delightful.MODID, bus = EventBusSubscriber.Bus.MOD)
public class Generators {

	// Gathering data
	@SubscribeEvent
	public static void gatherData(GatherDataEvent e) {
		DataGenerator gen = e.getGenerator();
		PackOutput output = gen.getPackOutput();
		CompletableFuture<HolderLookup.Provider> lookup = e.getLookupProvider();
		ExistingFileHelper helper = e.getExistingFileHelper();

		gen.addProvider(e.includeServer(), new LootTableProvider(output, Collections.emptySet(),
				List.of(new LootTableProvider.SubProviderEntry(DelightfulBlockLoot::new, LootContextParamSets.BLOCK)), lookup));
		e.getGenerator().addProvider(e.includeServer(), new DelightfulRecipeProvider(output, lookup));
		DelightfulBlockTagProvider blockTag = new DelightfulBlockTagProvider(output, lookup, helper);
		e.getGenerator().addProvider(e.includeServer(), blockTag);
		e.getGenerator().addProvider(e.includeServer(), new DelightfulItemTagProvider(output, lookup, blockTag.contentsGetter(), helper));
		e.getGenerator().addProvider(e.includeServer(), new DelightfulEntityTagProvider(output, lookup, helper));
		//e.getGenerator().addProvider(e.includeServer(), new DelightfulLootModifierProvider(output));

		e.getGenerator().addProvider(e.includeClient(), new DelightfulBlockStateProvider(output, helper));
		e.getGenerator().addProvider(e.includeClient(), new DelightfulItemModelProvider(output, helper));
		e.getGenerator().addProvider(e.includeClient(), new DelightfulLanguageProvider(output));
	}
}
