package net.brnbrd.delightful.compat;

import net.brnbrd.delightful.common.item.food.DFood;
import net.brnbrd.delightful.Util;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;


public class UnusualEndCompat {
	public static final String chorus_pie = "chorus_pie";

	public static Holder<MobEffect> getSwiftStrikes() {
		return Util.effect(Modid.UE, "swift_strikes", MobEffects.HASTE);
	}

	public static Holder<MobEffect> getEnderInfection() {
		return Util.effect(Modid.UE, "ender_infection", MobEffects.NAUSEA);
	}

	public static final DFood CHORUS_PIE_SLICE = DFood.builder()
			.nutrition(3).saturationModifier(0.3F).fast()
			.effect(() -> new MobEffectInstance(getSwiftStrikes(), 300, 1), 1F).build();
	public static final DFood CHORUS_MUFFIN = DFood.builder()
			.nutrition(8).saturationModifier(0.6F)
			.effect(() -> new MobEffectInstance(getSwiftStrikes(), 400, 0), 1F).build();
}
