package net.brnbrd.delightful.common.item.food;

import net.brnbrd.delightful.compat.*;
import net.brnbrd.delightful.compat.abnormals.NeapolitanCompat;
import net.brnbrd.delightful.compat.brewinandchewin.BrewinChewinCompat;
import net.brnbrd.delightful.compat.collectorsreap.CRCompat;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import vectorwing.farmersdelight.common.registry.ModEffects;

public class Nutrition {
	public static final DFood CHEESEBURGER = DFood.builder()
		.nutrition(11).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.STRENGTH, 400, 0), 1F).build();
	public static final DFood DELUXE_CHEESEBURGER = DFood.builder()
		.nutrition(13).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 4800, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.STRENGTH, 600, 0), 1F).build();
	public static final DFood ROCK_CANDY = DFood.builder()
		.nutrition(4).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getSugarRush(), 600, 1), 0.7F).build();
	public static final DFood MARSHMALLOW_STICK = DFood.builder()
		.nutrition(3).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getSugarRush(), 300, 0), 1F).build();
	public static final DFood COOKED_MARSHMALLOW_STICK = DFood.builder()
		.nutrition(5).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getSugarRush(), 600, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.SLOW_FALLING, 300, 0), 1F).build();
	public static final DFood SMORE = DFood.builder()
		.nutrition(8).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 2400, 0), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getSugarRush(), 600, 1), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.SLOW_FALLING, 200, 0), 1F).build();
	public static final DFood CRAB_RANGOON = DFood.builder()
		.nutrition(10).saturationModifier(0.5F)
		.effect(() -> CRCompat.getCorrosionOrResistance(400, 1), 1F).build();
	public static final DFood CHUNKWICH = DFood.builder()
		.nutrition(11).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 600, 0), 1F).build();
	public static final DFood JAM_JAR = DFood.builder()
		.nutrition(5).saturationModifier(0.3F).build();
	public static final DFood GLOW_JAM_JAR = DFood.builder()
		.nutrition(5).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CosmopolitanCompat.getTracer(), 1200, 0), 1F).build();
	public static final DFood NUT_BUTTER_BOTTLE = DFood.builder()
		.nutrition(6).saturationModifier(0.6F).build();
	public static final DFood AGED_ROE = DFood.builder()
		.nutrition(7).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F)
		.effect(() -> new MobEffectInstance(BrewinChewinCompat.getTipsy(), 300, 0), 1F)
		.effect(() -> BrewinChewinCompat.getIntoxicationOrHalfBadLuck(200, 0), 1F).build();
	public static final DFood CAVIAR = DFood.builder()
		.nutrition(8).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.GLOWING, 900), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 900), 1F)
		.effect(() -> new MobEffectInstance(BrewinChewinCompat.getTipsy(), 300, 0), 1F)
		.effect(() -> BrewinChewinCompat.getIntoxicationOrHalfBadLuck(200, 0), 1F).build();
	public static final DFood ROE_ROLL = DFood.builder()
		.nutrition(8).saturationModifier(0.7F)
		.fast()
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final DFood NUT_BUTTER_AND_JAM_SANDWICH = DFood.builder()
		.nutrition(11).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F)
		.effect(() -> new MobEffectInstance(SOBCompat.getToughness(), 1800, 0), 1F).build();
	public static final DFood ROE_BLINI = DFood.builder()
		.nutrition(10).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F)
		.effect(() -> CRCompat.getCorrosionOrResistance(400, 1), 1F).build();
	public static final DFood SALMON_AND_ROE_BLINI = DFood.builder()
		.nutrition(11).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1F)
		.effect(() -> CRCompat.getCorrosionOrResistance(400, 1), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 1200), 1F).build();
	public static final DFood HONEY_GLAZED_WALNUT = DFood.builder()
		.nutrition(6).saturationModifier(1F).build();
	public static final DFood ACORN = DFood.builder()
		.nutrition(2).saturationModifier(0.1F)
		.effect(() -> new MobEffectInstance(MobEffects.HUNGER, 200, 0), 1F).build();
	public static final DFood ROASTED_ACORN = DFood.builder()
		.nutrition(4).saturationModifier(0.5F).build();
	public static final DFood NUT_DOUGH = DFood.builder()
		.nutrition(2).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F).build();
	public static final DFood GREEN_TEA_LEAF = DFood.builder()
		.nutrition(1).saturationModifier(0.1F).build();
	public static final DFood ANIMAL_FAT = DFood.builder()
		.nutrition(1).saturationModifier(2F)
		
		.alwaysEdible()
		.fast().build();
	public static final DFood CHOPPED_CLOVER = DFood.builder()
		.nutrition(1).saturationModifier(0.35F)
		.fast().build();
	public static final DFood CACTUS_FLESH = DFood.builder()
		.nutrition(3).saturationModifier(0.3F).build();
	public static final DFood CACTUS_STEAK = DFood.builder()
		.nutrition(4).saturationModifier(0.5F).build();
	public static final DFood CACTUS_CHILI = DFood.builder()
		.nutrition(10).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.STRENGTH, 400, 0), 1F).build();
	public static final DFood CACTUS_SOUP = DFood.builder()
		.nutrition(12).saturationModifier(0.6F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final DFood CACTUS_SOUP_CUP = DFood.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F).build();
	public static final DFood VENISON_STEW = DFood.builder()
		.nutrition(12).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final DFood VENISON_STEW_CUP = DFood.builder()
		.nutrition(6).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F).build();
	public static final DFood FIELD_SALAD = DFood.builder()
		.nutrition(10).saturationModifier(0.6F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1F).build();
	public static final DFood VENISON_CHOPS = DFood.builder()
		.nutrition(1).saturationModifier(0.3F)
		
		.fast().build();
	public static final DFood COOKED_VENISON_CHOPS = DFood.builder()
		.nutrition(3).saturationModifier(0.8F)
		
		.fast().build();
	public static final DFood RAW_GOAT = DFood.builder()
		.nutrition(2).saturationModifier(0.3F)
		.build();
	public static final DFood COOKED_GOAT = DFood.builder()
		.nutrition(6).saturationModifier(0.8F)
		.build();
	public static final DFood CANTALOUPE_SLICE = DFood.builder()
		.nutrition(4).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 200, 0), 1F).build();
	public static final DFood CANTALOUPE_BREAD = DFood.builder()
		.nutrition(9).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 300, 0), 1F).build();
	public static final DFood WRAPPED_CANTALOUPE = DFood.builder()
		.nutrition(8).saturationModifier(0.95F)
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 300, 0), 1F).build();
	public static final DFood CANTALOUPE_POPSICLE = DFood.builder()
		.nutrition(3).saturationModifier(0.2F)
		.fast()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 600, 0), 1F).build();
	public static final DFood STUFFED_CANTALOUPE = DFood.builder()
		.nutrition(14).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 4800, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 600, 1), 1F).build();
	public static final DFood COCONUT_CURRY = DFood.builder()
		.nutrition(15).saturationModifier(0.9F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.SPEED, 600, 0), 1F).build();
	public static final DFood SINIGANG = DFood.builder()
		.nutrition(12).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F)
		.effect(() -> CRCompat.getCorrosionOrFireResistance(600, 0), 1F).build();
	public static final DFood SINIGANG_CUP = DFood.builder()
		.nutrition(6).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F)
		.effect(() -> CRCompat.getCorrosionOrFireResistance(300, 0), 1F).build();
	public static final DFood PRICKLY_PEAR_JUICE = DFood.builder()
		.effect(() -> new MobEffectInstance(MobEffects.SATURATION, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(SOBCompat.getSpite(), 600, 0), 1F).build();
	public static final DFood LONG_PRICKLY_PEAR_JUICE = DFood.builder()
		.effect(() -> new MobEffectInstance(MobEffects.SATURATION, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(SOBCompat.getSpite(), 1200, 0), 1F).build();
	public static final DFood LAVENDER_TEA = DFood.builder().alwaysEdible()
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getCaffeinated(), 600, 0), 1F).build();
	public static final DFood AZALEA_TEA = DFood.builder().alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.LEVITATION, 60, 1), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getYellowTeaEffect(), 4800, 1), 1F).build();
	public static final DFood MATCHA_LATTE = DFood.builder().alwaysEdible()
		.nutrition(6).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getGreenTeaEffect(), 400, 1), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getCaffeinated(), 3600, 1), 1F).build();
	public static final DFood BERRY_MATCHA_LATTE = DFood.builder().alwaysEdible()
		.nutrition(8).saturationModifier(0.65F)
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getGreenTeaEffect(), 400, 1), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getCaffeinated(), 3600, 1), 1F).build();
	public static final DFood ENDER_NECTAR = DFood.builder()
		.nutrition(4).saturationModifier(0F).alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getCaffeinated(), 3600, 2), 1F)
		.effect(() -> new MobEffectInstance(ExquisitoCompat.getResonance(), 500, 0), 1F)
		.effect(() -> new MobEffectInstance(BrewinChewinCompat.getTipsy(), 2400, 0), 1F)
		.effect(() -> BrewinChewinCompat.getIntoxicationOrHalfBadLuck(1800, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), 1F).build();
	public static final DFood MATCHA_ICE_CREAM = DFood.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(TeaCompat.getGreenTeaEffect(), 500, 1), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getCaffeinated(), 400, 0), 1F).build();
	public static final DFood 	MATCHA_MILKSHAKE = DFood.builder()
		.nutrition(2).saturationModifier(1.5F).alwaysEdible()
		.effect(() -> new MobEffectInstance(TeaCompat.getGreenTeaEffect(), 200, 1), 1F)
		.effect(() -> new MobEffectInstance(TeaCompat.getCaffeinated(), 300, 0), 1F).build();
	public static final DFood SALMONBERRY_ICE_CREAM = DFood.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 1200), 1F).build();
	public static final DFood SALMONBERRY_MILKSHAKE = DFood.builder()
		.nutrition(2).saturationModifier(1.5F).alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 600), 1F).build();
	public static final DFood SALMONBERRIES = DFood.builder()
		.nutrition(2).saturationModifier(0.6F)
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 100, 0), 1F).build();
	public static final DFood SALMONBERRY_PIE_SLICE = DFood.builder()
		.nutrition(3).saturationModifier(0.3F)
		.fast()
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 0), 1F).build();
	public static final DFood GLOW_JAM_COOKIE = DFood.builder()
		.nutrition(2).saturationModifier(0.1F).fast()
		.effect(() -> new MobEffectInstance(CosmopolitanCompat.getTracer(), 300, 0), 1F).build();
	public static final DFood BAKLAVA_SLICE = DFood.builder()
		.nutrition(5).saturationModifier(0.6F)
		.fast()
		.effect(() -> new MobEffectInstance(MobEffects.HASTE, 600, 0, false, false), 1F).build();
	public static final DFood SALMONBERRY_GUMMY = DFood.builder()
		.nutrition(2).saturationModifier(0F).alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 900, 0), 1F).build();
	public static final DFood MATCHA_GUMMY = DFood.builder()
		.nutrition(2).saturationModifier(0F).alwaysEdible()
		.effect(() -> new MobEffectInstance(TeaCompat.getGreenTeaEffect(), 100, 2), 1F).build();
	public static final DFood CANTALOUPE_GUMMY = DFood.builder()
		.nutrition(2).saturationModifier(0F).alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 200, 3), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 100, 0), 1F)
		.build();
}
