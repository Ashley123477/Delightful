package net.brnbrd.delightful.common.loot;

import com.mojang.serialization.MapCodec;
import net.brnbrd.delightful.Delightful;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DelightfulLootItemConditions {
	private static final DeferredRegister<MapCodec<? extends LootItemCondition>> LICT = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, Delightful.MODID);

	public static final DeferredHolder<MapCodec<? extends LootItemCondition>, MapCodec<LootItemBlockIsTagCondition>> IS_TAG = LICT.register("is_tag",
			() -> LootItemBlockIsTagCondition.CODEC);
	public static final DeferredHolder<MapCodec<? extends LootItemCondition>, MapCodec<LootItemEnabledCondition>> ENABLED = LICT.register("enabled",
			() -> LootItemEnabledCondition.CODEC);
	public static final DeferredHolder<MapCodec<? extends LootItemCondition>, MapCodec<LootItemModLoadedCondition>> MOD_LOADED = LICT.register("mod_loaded",
			() -> LootItemModLoadedCondition.CODEC);

	public static void create(IEventBus bus) {
		LICT.register(bus);
	}
}
