package net.brnbrd.delightful.common.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import org.jetbrains.annotations.NotNull;

public class LootItemBlockIsTagCondition implements LootItemCondition {
	public static final MapCodec<LootItemBlockIsTagCondition> CODEC = TagKey.codec(Registries.BLOCK).fieldOf("tag").xmap(LootItemBlockIsTagCondition::new, condition -> condition.tag);
	final TagKey<Block> tag;

	public LootItemBlockIsTagCondition(TagKey<Block> tag) {
		this.tag = tag;
	}

	@Override
	public @NotNull MapCodec<LootItemBlockIsTagCondition> codec() {
		return CODEC;
	}

	@Override
	public boolean test(LootContext lootContext) {
		BlockState state = lootContext.getOptionalParameter(LootContextParams.BLOCK_STATE);
		return state != null && state.is(this.tag);
	}

}
