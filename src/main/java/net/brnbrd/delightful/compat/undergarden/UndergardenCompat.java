package net.brnbrd.delightful.compat.undergarden;

import net.brnbrd.delightful.common.item.food.DFood;
import java.util.function.Supplier;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;


public class UndergardenCompat {
	public static Holder<MobEffect> getVirulentResistance() {
		return Util.effect(Modid.UG, "virulent_resistance", MobEffects.FIRE_RESISTANCE);
	}

	public static final Supplier<DFood> GLOOMGOURD_PIE_SLICE = () -> DFood.builder()
		.nutrition(3).saturationModifier(0.3F)
		.fast()
		.effect(() -> new MobEffectInstance(getVirulentResistance(), 600, 0), 1F).build();
}
