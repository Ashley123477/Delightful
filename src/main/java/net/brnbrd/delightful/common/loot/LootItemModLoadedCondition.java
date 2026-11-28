package net.brnbrd.delightful.common.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.brnbrd.delightful.compat.Mods;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import org.jetbrains.annotations.NotNull;

public class LootItemModLoadedCondition implements LootItemCondition {
	public static final MapCodec<LootItemModLoadedCondition> CODEC = Codec.STRING.fieldOf("modid").xmap(LootItemModLoadedCondition::new, condition -> condition.modid);
	final String modid;

	public LootItemModLoadedCondition(String modid) {
		this.modid = modid;
	}

	@Override
	public @NotNull LootItemConditionType getType() {
		return DelightfulLootItemConditions.MOD_LOADED.get();
	}

	@Override
	public boolean test(LootContext lootContext) {
		return Mods.stringLoaded(this.modid);
	}

}
