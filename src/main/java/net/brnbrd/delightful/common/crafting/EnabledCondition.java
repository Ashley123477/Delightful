package net.brnbrd.delightful.common.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.brnbrd.delightful.Util;
import net.neoforged.neoforge.common.conditions.ICondition;

public record EnabledCondition(String value) implements ICondition {
	public static final MapCodec<EnabledCondition> CODEC = Codec.STRING.fieldOf("value")
		.xmap(EnabledCondition::new, EnabledCondition::value);

	@Override
	public boolean test(IContext context) {
		return Util.configEnabled(value);
	}

	@Override
	public MapCodec<? extends ICondition> codec() {
		return CODEC;
	}
}
