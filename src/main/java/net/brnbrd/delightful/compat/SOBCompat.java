package net.brnbrd.delightful.compat;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

public class SOBCompat {
	public static Holder<MobEffect> getToughness() {
		return Modid.SOB.effect("toughness", MobEffects.DAMAGE_RESISTANCE);
	}

	public static Holder<MobEffect> getSpite() {
		return Modid.SOB.effect("spite", MobEffects.FIRE_RESISTANCE);
	}
}
