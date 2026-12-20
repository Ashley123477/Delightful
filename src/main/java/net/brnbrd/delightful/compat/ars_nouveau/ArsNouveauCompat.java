package net.brnbrd.delightful.compat.ars_nouveau;

import net.brnbrd.delightful.common.item.food.DFood;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;


public class ArsNouveauCompat {
	public static Holder<MobEffect> getManaRegen() {
		return Util.effect(Modid.AN, "mana_regen", MobEffects.ABSORPTION);
	}

	public static final DFood SOURCE_BERRY_PIE_SLICE = DFood.builder()
			.nutrition(3).saturationModifier(0.3F).fast()
			.effect(() -> new MobEffectInstance(getManaRegen(), 300, 1), 1F).build();

	public static final DFood SOURCE_BERRY_COOKIE = DFood.builder()
			.nutrition(2).saturationModifier(0.1F).fast()
			.effect(() -> new MobEffectInstance(getManaRegen(), 60, 0), 1F).build();

	public static final DFood SOURCE_BERRY_ICE_CREAM = DFood.builder()
			.nutrition(6).saturationModifier(0.4F)
			.effect(() -> new MobEffectInstance(getManaRegen(), 1200, 0), 1F).build();

	public static final DFood SOURCE_BERRY_MILKSHAKE = DFood.builder()
			.nutrition(2).saturationModifier(1.5F).alwaysEdible()
			.effect(() -> new MobEffectInstance(getManaRegen(), 600, 0), 1F).build();

	public static final DFood SOURCE_BERRY_GUMMY = DFood.builder()
			.nutrition(2).saturationModifier(0F).alwaysEdible()
			.effect(() -> new MobEffectInstance(getManaRegen(), 80, 2), 1F).build();
}
