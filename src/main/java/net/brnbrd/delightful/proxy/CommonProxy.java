package net.brnbrd.delightful.proxy;

import com.mojang.serialization.MapCodec;
import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.common.crafting.EnabledCondition;
import net.brnbrd.delightful.common.crafting.ModCondition;
import net.brnbrd.delightful.common.events.ForgeEvents;
import net.brnbrd.delightful.common.events.KnifeEvents;
import net.brnbrd.delightful.common.events.ModEvents;
import net.brnbrd.delightful.common.events.PieEvents;
import net.brnbrd.delightful.common.fluid.DelightfulFluids;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.knife.Knives;
import net.brnbrd.delightful.common.loot.DelightfulLootItemConditions;
import net.brnbrd.delightful.common.loot.DelightfulLootModifiers;
import net.brnbrd.delightful.common.world.DelightfulPlacementModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class CommonProxy {
	public void start(IEventBus modBus) {
		final var forgeBus = NeoForge.EVENT_BUS;
		forgeBus.register(new ForgeEvents());
		forgeBus.register(new KnifeEvents());
		forgeBus.register(new PieEvents());
		modBus.register(new ModEvents());
		DelightfulBlocks.create(modBus);
		DelightfulFluids.create(modBus);
		Knives.create();
		DelightfulItems.create(modBus);
		DelightfulLootItemConditions.create(modBus);
		DelightfulLootModifiers.create(modBus);
		DelightfulPlacementModifiers.create(modBus);
		DeferredRegister<MapCodec<? extends ICondition>> conditions = DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, Delightful.MODID);
		conditions.register("enabled", () -> EnabledCondition.CODEC);
		conditions.register("mod_condition", () -> ModCondition.CODEC);
		conditions.register(modBus);
	}
}
