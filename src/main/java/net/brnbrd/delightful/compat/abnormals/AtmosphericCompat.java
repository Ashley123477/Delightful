package net.brnbrd.delightful.compat.abnormals;

import net.brnbrd.delightful.common.item.food.DFood;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;


public class AtmosphericCompat {
	public static final String YUCCA = "yucca_fruit";
	public static final String PASSION_FRUIT_TART = "passion_fruit_tart";

	public static Holder<MobEffect> getSpitting() {
		return Modid.AT.effect("spitting", MobEffects.SPEED);
	}

	public static final DFood PASSION_FRUIT_TART_SLICE = DFood.builder()
		.nutrition(3)
		.saturationModifier(0.3F)
		.fast()
		.effect(() -> new MobEffectInstance(getSpitting(), 160, 0, false, false), 1F)
		.build();
}
