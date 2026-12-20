package net.brnbrd.delightful.common.events;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.network.DPacketHandler;
import net.brnbrd.delightful.common.block.DelightfulCauldronInteractions;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.IConfigured;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ComposterBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.RegisterEvent;
import vectorwing.farmersdelight.common.registry.ModCreativeTabs;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

public class ModEvents {
	@SubscribeEvent
	void cabinetBlocks(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntityTypes.CABINET.get(),
			DelightfulBlocks.QUARTZ_CABINET.get(),
			DelightfulBlocks.BASALT_CABINET.get());
	}

	@SubscribeEvent
	void payloads(RegisterPayloadHandlersEvent event) {
		DPacketHandler.register(event);
	}

	@SubscribeEvent
	void registerAliases(RegisterEvent event) {
		Registry<?> registry = event.getRegistry();
		if (event.getRegistryKey().equals(Registries.ITEM)) {
			registry.addAlias(Util.delight("aged_fish_roe"), Util.delight("aged_roe"));
			registry.addAlias(Util.delight("aged_prawn_roe"), Util.delight("aged_roe"));
			registry.addAlias(Util.delight("pumpkin_pie_slice"), Modid.FD.rl("pumpkin_pie_slice"));
			if (Modid.EP.loaded()) registry.addAlias(Util.delight("crystalline_knife"), Modid.EP.rl("crystalline_knife"));
		} else if (event.getRegistryKey().equals(Registries.BLOCK)) {
			registry.addAlias(Util.delight("pumpkin_pie"), Modid.FD.rl("pumpkin_pie"));
		} else if (event.getRegistryKey().equals(Registries.FLUID)) {
			registry.addAlias(Util.delight("aged_fish_roe"), Util.delight("aged_roe"));
			registry.addAlias(Util.delight("aged_prawn_roe"), Util.delight("aged_roe"));
		}
	}

	@SubscribeEvent
	void setup(FMLCommonSetupEvent e) {
		e.enqueueWork(() -> {
			// Flammables

			// Compostables
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.ACORN.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.ROASTED_ACORN.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SALMONBERRIES.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SALMONBERRY_PIPS.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SALMONBERRY_PIE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SALMONBERRY_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.MULBERRY_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.PASSION_FRUIT_TART_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.MUTTON_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BAKLAVA.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BAKLAVA_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CHORUS_MUFFIN.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CHORUS_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.GLOOMGOURD_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BLUEBERRY_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.GREEN_APPLE_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SOURCE_BERRY_PIE_SLICE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SOURCE_BERRY_COOKIE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.GLOW_JAM_COOKIE.get(), 0.85F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.GREEN_TEA_LEAF.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.MATCHA.get(), 0.6F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CHOPPED_CLOVER.get(), 0.5F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CACTUS_FLESH.get(), 0.25F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CACTUS_STEAK.get(), 0.25F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CANTALOUPE_SLICE.get(), 0.6F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CANTALOUPE_SEEDS.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.MINI_MELON.get(), 0.65F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CANTALOUPE.get(), 0.75F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.WILD_SALMONBERRIES.get(), 0.65F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SMORE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.ACORN_SACK.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SALMONBERRY_SACK.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BLUEBERRY_SACK.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.MENDOSTEEN_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BASTION_FRUIT_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.FROSTAYA_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BOMBEGRANATE_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.GREEN_APPLE_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.YUCCA_FRUIT_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.BAOBAB_FRUIT_CRATE.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CANTALOUPE_BREAD.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.STUFFED_CANTALOUPE_BLOCK.get(), 1F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SALMONBERRY_GUMMY.get(), 0.65F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.MATCHA_GUMMY.get(), 0.65F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.CANTALOUPE_GUMMY.get(), 0.65F);
			ComposterBlock.COMPOSTABLES.put(DelightfulItems.SOURCE_BERRY_GUMMY.get(), 0.65F);

			if (Modid.N.loaded()) {
				DelightfulCauldronInteractions.registerCauldronInteractions();
			}
		});
	}

	@SubscribeEvent
	public void buildContents(BuildCreativeModeTabContentsEvent event) {
		Registry<Item> reg = BuiltInRegistries.ITEM;
		
		Identifier TOAST_WITH_BLUEBERRIES = Util.rl(Modid.MOD, "toast_with_blueberries");
		// Delightful Items
		if (event.getTab() == ModCreativeTabs.TAB_FARMERS_DELIGHT.get()) {
			DelightfulItems.ITEMS.getEntries().stream()
				.filter(DeferredHolder::isBound)
				.filter((object) -> !DelightfulItems.NO_GEN.contains(object.getId()))
				.forEach((item) -> {
				Item i = item.get();
				ItemStack inst = i instanceof DKnifeItem ? ((DKnifeItem) i).getCreativeItem(event.getParameters().holders()) : new ItemStack(i);
				if (
					(i instanceof IConfigured conf && conf.enabled() && !inst.isEmpty()) ||
					!(i instanceof IConfigured)
				) {
					event.accept(inst, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
				}
			});
		} else if (
			Modid.MOD.loaded() &&
			event.getTabKey().identifier().getNamespace().equals(Modid.MOD.get())
		) {
			if (
				!Modid.NF.loaded() &&
				reg.containsKey(TOAST_WITH_BLUEBERRIES) &&
				reg.get(DelightfulItemTags.FRUITS_BLUEBERRIES).isPresent()
			) {
				Item toast = reg.getValue(TOAST_WITH_BLUEBERRIES);
				if (toast != null) event.accept(toast);
			}
		}
	}

	@SubscribeEvent
	public void addPackFinders(AddPackFindersEvent event) {
		event.addPackFinders(Util.delight("builtin/overhauls"), PackType.CLIENT_RESOURCES,
			Component.literal("Delightful ").append(Component.translatable("delightful.overhauls")),
			PackSource.BUILT_IN, false, Pack.Position.TOP);
		if (Modid.UG.loaded()) {
			event.addPackFinders(Util.delight("builtin/undergarden"), PackType.CLIENT_RESOURCES,
				Component.literal("Delightful Undergarden"), PackSource.BUILT_IN, true, Pack.Position.TOP);
		}
	}
}
