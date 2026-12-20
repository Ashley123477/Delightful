package net.brnbrd.delightful.common.item;

import net.brnbrd.delightful.common.item.food.DFood;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import net.brnbrd.delightful.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import java.util.List;
import java.util.function.Supplier;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.common.block.AcornSackItem;
import net.brnbrd.delightful.common.block.CookieTilesItem;
import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.common.item.food.*;
import net.brnbrd.delightful.compat.*;
import net.brnbrd.delightful.compat.abnormals.AquaticCompat;
import net.brnbrd.delightful.compat.abnormals.AtmosphericCompat;
import net.brnbrd.delightful.compat.ars_nouveau.*;
import net.brnbrd.delightful.compat.brewinandchewin.*;
import net.brnbrd.delightful.compat.collectorsreap.GummyItem;
import net.brnbrd.delightful.compat.undergarden.UndergardenCompat;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.PlaceableItem;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.utility.TextUtils;

public class DelightfulItems {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, Delightful.MODID);

	public static final DeferredHolder<Item, Item> QUARTZ_CABINET = registerItem("quartz_cabinet",
			() -> new BlockItem(DelightfulBlocks.QUARTZ_CABINET.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> BASALT_CABINET = registerItem("basalt_cabinet",
			() -> new BlockItem(DelightfulBlocks.BASALT_CABINET.get(), DelightfulItems.props()));

	public static final DeferredHolder<Item, Item> SALMONBERRY_SACK = registerItem("salmonberry_sack", () ->
			new BlockItem(DelightfulBlocks.SALMONBERRY_SACK.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> ACORN_SACK = registerItem("acorn_sack", () ->
			new AcornSackItem(DelightfulBlocks.ACORN_SACK.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> MENDOSTEEN_CRATE = registerItem("mendosteen_crate", () ->
			new ArsCrateBlockItem(DelightfulBlocks.MENDOSTEEN_CRATE.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> BASTION_FRUIT_CRATE = registerItem("bastion_fruit_crate", () ->
			new ArsCrateBlockItem(DelightfulBlocks.BASTION_FRUIT_CRATE.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> FROSTAYA_CRATE = registerItem("frostaya_crate", () ->
			new ArsCrateBlockItem(DelightfulBlocks.FROSTAYA_CRATE.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> BOMBEGRANATE_CRATE = registerItem("bombegranate_crate", () ->
			new ArsCrateBlockItem(DelightfulBlocks.BOMBEGRANATE_CRATE.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> BLUEBERRY_SACK = registerItem("blueberry_sack", () ->
			new CompatBlockItem(DelightfulBlocks.BLUEBERRY_SACK.get(), DelightfulItems.props(), Modid.BWG));
	public static final DeferredHolder<Item, Item> GREEN_APPLE_CRATE = registerItem("green_apple_crate", () ->
			new CompatBlockItem(DelightfulBlocks.GREEN_APPLE_CRATE.get(), DelightfulItems.props(), Modid.BWG));
	public static final DeferredHolder<Item, Item> YUCCA_FRUIT_CRATE = registerItem("yucca_fruit_crate", () ->
			new CompatBlockItem(DelightfulBlocks.YUCCA_FRUIT_CRATE.get(), DelightfulItems.props(), Modid.BWG));
	public static final DeferredHolder<Item, Item> BAOBAB_FRUIT_CRATE = registerItem("baobab_fruit_crate", () ->
			new CompatBlockItem(DelightfulBlocks.BAOBAB_FRUIT_CRATE.get(), DelightfulItems.props(), Modid.BWG));

	public static final DeferredHolder<Item, Item> GLOW_JAM_COOKIE_TILES = registerItem("glow_jam_cookie_tiles", () ->
			new CookieTilesItem(DelightfulBlocks.GLOW_JAM_COOKIE_TILES.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> GLOW_JAM_COOKIE_TILE_STAIRS = registerItem("glow_jam_cookie_tile_stairs", () ->
			new CookieTilesItem(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_STAIRS.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> GLOW_JAM_COOKIE_TILE_SLAB = registerItem("glow_jam_cookie_tile_slab", () ->
			new CookieTilesItem(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_SLAB.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> GLOW_JAM_COOKIE_TILE_WALL = registerItem("glow_jam_cookie_tile_wall", () ->
			new CookieTilesItem(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_WALL.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_COOKIE_TILES = registerItem("source_berry_cookie_tiles", () ->
			new CookieTilesItem(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILES.get(), DelightfulItems.props(), Modid.AN));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_COOKIE_TILE_STAIRS = registerItem("source_berry_cookie_tile_stairs", () ->
			new CookieTilesItem(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_STAIRS.get(), DelightfulItems.props(), Modid.AN));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_COOKIE_TILE_SLAB = registerItem("source_berry_cookie_tile_slab", () ->
			new CookieTilesItem(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_SLAB.get(), DelightfulItems.props(), Modid.AN));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_COOKIE_TILE_WALL = registerItem("source_berry_cookie_tile_wall", () ->
			new CookieTilesItem(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_WALL.get(), DelightfulItems.props(), Modid.AN));

	public static final DeferredHolder<Item, Item> MATCHA_ICE_CREAM_BLOCK = registerItem("matcha_ice_cream_block", () ->
		new CompatBlockItem(DelightfulBlocks.MATCHA_ICE_CREAM_BLOCK.get(), DelightfulItems.props(), Modid.N));
	public static final DeferredHolder<Item, Item> SALMONBERRY_ICE_CREAM_BLOCK = registerItem("salmonberry_ice_cream_block", () ->
		new CompatBlockItem(DelightfulBlocks.SALMONBERRY_ICE_CREAM_BLOCK.get(), DelightfulItems.props(), Modid.N));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_ICE_CREAM_BLOCK = registerItem("source_berry_ice_cream_block", () ->
		new SourceBerryIceCreamBlockItem(DelightfulBlocks.SOURCE_BERRY_ICE_CREAM_BLOCK.get(), DelightfulItems.props()));

	public static final DeferredHolder<Item, Item> MATCHA_ICE_CREAM = registerItem("matcha_ice_cream",
		() -> new IceCreamItem(DelightfulItems.props().food(Nutrition.MATCHA_ICE_CREAM.food(), Nutrition.MATCHA_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> SALMONBERRY_ICE_CREAM = registerItem("salmonberry_ice_cream",
		() -> new IceCreamItem(DelightfulItems.props().food(Nutrition.SALMONBERRY_ICE_CREAM.food(), Nutrition.SALMONBERRY_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_ICE_CREAM = registerItem("source_berry_ice_cream",
		() -> new SourceBerryIceCreamItem(DelightfulItems.props().food(ArsNouveauCompat.SOURCE_BERRY_ICE_CREAM.food(), ArsNouveauCompat.SOURCE_BERRY_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> MATCHA_MILKSHAKE = registerItem("matcha_milkshake",
		() -> new ShakeItem(DelightfulItems.props().food(Nutrition.MATCHA_MILKSHAKE.food(), Nutrition.MATCHA_MILKSHAKE.shake())));
	public static final DeferredHolder<Item, Item> SALMONBERRY_MILKSHAKE = registerItem("salmonberry_milkshake",
		() -> new ShakeItem(DelightfulItems.props().food(Nutrition.SALMONBERRY_MILKSHAKE.food(), Nutrition.SALMONBERRY_MILKSHAKE.shake())));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_MILKSHAKE = registerItem("source_berry_milkshake",
		() -> new SourceBerryShakeItem(DelightfulItems.props().food(ArsNouveauCompat.SOURCE_BERRY_MILKSHAKE.food(), ArsNouveauCompat.SOURCE_BERRY_MILKSHAKE.shake())));
	public static final DeferredHolder<Item, Item> GREEN_TEA_LEAF = registerItem("green_tea_leaf", () -> new GreenTeaLeavesItem(DelightfulItems.props().food(Nutrition.GREEN_TEA_LEAF.food(), Nutrition.GREEN_TEA_LEAF.consumable())));
	public static final DeferredHolder<Item, Item> MATCHA = registerItem("matcha", () -> new MatchaItem(DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> SALMONBERRIES = registerFood("salmonberries", Nutrition.SALMONBERRIES);
	public static final DeferredHolder<Item, Item> SALMONBERRY_PIPS = registerItem("salmonberry_pips",
		() -> new BlockItem(DelightfulBlocks.SALMONBERRY_BUSH.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> WILD_SALMONBERRIES = registerItem("wild_salmonberries",
		() -> new BlockItem(DelightfulBlocks.WILD_SALMONBERRIES.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> SALMONBERRY_PIE = registerItem("salmonberry_pie",
		() -> new PlaceableItem(DelightfulBlocks.SALMONBERRY_PIE.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> SALMONBERRY_PIE_SLICE = registerItem("salmonberry_pie_slice",
		() -> new DConsumableItem(DelightfulItems.props().food(Nutrition.SALMONBERRY_PIE_SLICE.food(), Nutrition.SALMONBERRY_PIE_SLICE.consumable()), true, false));
	public static final DeferredHolder<Item, Item> GLOOMGOURD_PIE_SLICE = registerCompatPieSlice("gloomgourd_pie",
		UndergardenCompat.GLOOMGOURD_PIE_SLICE.get(), Modid.UG);
	public static final DeferredHolder<Item, Item> BLUEBERRY_PIE_SLICE = registerCompatPieSlice(BWGCompat.blueberry_pie,
		DFood.of(FoodValues.PIE_SLICE, FoodValues.ConsumableValues.PIE_SLICE), Modid.BWG);
	public static final DeferredHolder<Item, Item> GREEN_APPLE_PIE_SLICE = registerCompatPieSlice(BWGCompat.green_apple_pie,
		BWGCompat.GREEN_APPLE_PIE_SLICE.get(), Modid.BWG);
	public static final DeferredHolder<Item, Item> MULBERRY_PIE_SLICE = registerCompatPieSlice(AquaticCompat.mulberry_pie,
		AquaticCompat.MULBERRY_PIE_SLICE, Modid.UA);
	public static final DeferredHolder<Item, Item> PASSION_FRUIT_TART_SLICE = registerCompatPieSlice(AtmosphericCompat.PASSION_FRUIT_TART,
		AtmosphericCompat.PASSION_FRUIT_TART_SLICE, Modid.AT);
	public static final DeferredHolder<Item, Item> MUTTON_PIE_SLICE = registerCompatPieSlice(WindsweptCompat.MUTTON_PIE,
		DFood.of(FoodValues.PIE_SLICE, FoodValues.ConsumableValues.PIE_SLICE), Modid.WS);
	public static final DeferredHolder<Item, Item> CHORUS_PIE_SLICE = registerCompatPieSlice(UnusualEndCompat.chorus_pie,
		UnusualEndCompat.CHORUS_PIE_SLICE, Modid.UE);
	public static final DeferredHolder<Item, Item> CHORUS_MUFFIN = registerItem("chorus_muffin",
		() -> new ChorusMuffinItem(DelightfulItems.props().food(UnusualEndCompat.CHORUS_MUFFIN.food(), UnusualEndCompat.CHORUS_MUFFIN.consumable())));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_PIE_SLICE = registerItem("source_berry_pie_slice",
		() -> new SourceBerryPieSliceItem(DelightfulItems.props().food(ArsNouveauCompat.SOURCE_BERRY_PIE_SLICE.food(), ArsNouveauCompat.SOURCE_BERRY_PIE_SLICE.consumable())));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_COOKIE = registerItem("source_berry_cookie",
		() -> new SourceBerryCookieItem(DelightfulItems.props().food(ArsNouveauCompat.SOURCE_BERRY_COOKIE.food(), ArsNouveauCompat.SOURCE_BERRY_COOKIE.consumable())));
	public static final DeferredHolder<Item, Item> GLOW_JAM_COOKIE = registerItem("glow_jam_cookie",
		() -> new ConsumableItem(DelightfulItems.props().food(Nutrition.GLOW_JAM_COOKIE.food(), Nutrition.GLOW_JAM_COOKIE.consumable()), true, false));
	public static final DeferredHolder<Item, Item> BAKLAVA = registerItem("baklava",
		() -> new PlaceableItem(DelightfulBlocks.BAKLAVA.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> BAKLAVA_SLICE = registerItem("baklava_slice",
		() -> new DConsumableItem(DelightfulItems.props().food(Nutrition.BAKLAVA_SLICE.food(), Nutrition.BAKLAVA_SLICE.consumable()), true, false));
	public static final DeferredHolder<Item, Item> ANIMAL_FAT = registerFood("animal_fat", Nutrition.ANIMAL_FAT);
	public static final DeferredHolder<Item, Item> ANIMAL_OIL_BOTTLE = registerItem("animal_oil_bottle",
		() -> new FurnaceFuelItem(DelightfulItems.props().craftRemainder(Items.GLASS_BOTTLE), 3200));
	public static final DeferredHolder<Item, Item> ACORN = registerItem("acorn", () ->
		new AcornItem(DelightfulItems.props().food(Nutrition.ACORN.food(), Nutrition.ACORN.consumable())));
	public static final DeferredHolder<Item, Item> ROASTED_ACORN = registerFood("roasted_acorn", Nutrition.ROASTED_ACORN);
	public static final DeferredHolder<Item, Item> NUT_DOUGH = registerFood("nut_dough", Nutrition.NUT_DOUGH);
	public static final DeferredHolder<Item, Item> CHOPPED_CLOVER = registerItem("chopped_clover", () -> new ChoppedCloverItem(DelightfulItems.props().food(Nutrition.CHOPPED_CLOVER.food(), Nutrition.CHOPPED_CLOVER.consumable())));
	public static final DeferredHolder<Item, Item> CACTUS_FLESH = registerFood("cactus_flesh", Nutrition.CACTUS_FLESH);
	public static final DeferredHolder<Item, Item> CACTUS_STEAK = registerFood("cactus_steak", Nutrition.CACTUS_STEAK);
	public static final DeferredHolder<Item, Item> CACTUS_CHILI = registerItem("cactus_chili", () -> new DConsumableItem(DelightfulItems.props().food(Nutrition.CACTUS_CHILI.food(), Nutrition.CACTUS_CHILI.consumable()).stacksTo(16).craftRemainder(Items.BOWL), true, false));
	public static final DeferredHolder<Item, Item> CACTUS_SOUP = registerItem("cactus_soup", () -> new DConsumableItem(DelightfulItems.props().food(Nutrition.CACTUS_SOUP.food(), Nutrition.CACTUS_SOUP.consumable()).stacksTo(16).craftRemainder(Items.BOWL), true, false));
	public static final DeferredHolder<Item, Item> CACTUS_SOUP_CUP = registerItem("cactus_soup_cup", () -> new CupItem(DelightfulItems.props().food(Nutrition.CACTUS_SOUP_CUP.food(), Nutrition.CACTUS_SOUP_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> VENISON_STEW = registerItem("venison_stew", () -> new VenisonStewItem(DelightfulItems.props().food(Nutrition.VENISON_STEW.food(), Nutrition.VENISON_STEW.consumable()).stacksTo(16).craftRemainder(Items.BOWL), true, false));
	public static final DeferredHolder<Item, Item> VENISON_STEW_CUP = registerItem("venison_stew_cup", () -> new VenisonStewCupItem(DelightfulItems.props().food(Nutrition.VENISON_STEW_CUP.food(), Nutrition.VENISON_STEW_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> SINIGANG = registerItem("sinigang", () -> new ConsumableItem(DelightfulItems.props().food(Nutrition.SINIGANG.food(), Nutrition.SINIGANG.consumable()).craftRemainder(Items.BOWL).stacksTo(16), true, false));
	public static final DeferredHolder<Item, Item> SINIGANG_CUP = registerItem("sinigang_cup", () -> new CupItem(DelightfulItems.props().food(Nutrition.SINIGANG_CUP.food(), Nutrition.SINIGANG_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> COCONUT_CURRY = registerItem("coconut_curry",
		() -> new CoconutCurryItem(DelightfulItems.props().food(Nutrition.COCONUT_CURRY.food(), Nutrition.COCONUT_CURRY.consumable()).stacksTo(16).craftRemainder(Items.BOWL)));
	public static final DeferredHolder<Item, Item> FIELD_SALAD = registerItem("field_salad",
		() -> new DConsumableItem(DelightfulItems.props().food(Nutrition.FIELD_SALAD.food(), Nutrition.FIELD_SALAD.consumable()).stacksTo(16).craftRemainder(Items.BOWL), true, false));
	public static final DeferredHolder<Item, Item> MATCHA_LATTE = registerItem("matcha_latte",
		() -> new DrinkItem(DelightfulItems.props().food(Nutrition.MATCHA_LATTE.food(), Nutrition.MATCHA_LATTE.drink()).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE), true, false));
	public static final DeferredHolder<Item, Item> BERRY_MATCHA_LATTE = registerItem("berry_matcha_latte",
		() -> new DrinkItem(DelightfulItems.props().food(Nutrition.BERRY_MATCHA_LATTE.food(), Nutrition.BERRY_MATCHA_LATTE.drink()).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE), true, false));
	public static final DeferredHolder<Item, Item> ENDER_NECTAR = registerItem("ender_nectar", () ->
		// TODO 26.1: Modid.BC.loaded() ? BrewinChewinCompat.getEnderNectar() :
		new EnderNectarItem(DelightfulItems.props().food(Nutrition.ENDER_NECTAR.food(), Nutrition.ENDER_NECTAR.drink()).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));
	public static final DeferredHolder<Item, Item> AZALEA_TEA = registerItem("azalea_tea",
		() -> new AzaleaTeaItem(DelightfulItems.props().food(Nutrition.AZALEA_TEA.food(), Nutrition.AZALEA_TEA.drink())));
	public static final DeferredHolder<Item, Item> LAVENDER_TEA = registerItem("lavender_tea",
		() -> new LavenderTeaItem(DelightfulItems.props().food(Nutrition.LAVENDER_TEA.food(), Nutrition.LAVENDER_TEA.drink())));
	public static final DeferredHolder<Item, Item> PRICKLY_PEAR_JUICE = registerItem("prickly_pear_juice",
		() -> new PricklyPearJuiceItem(DelightfulItems.props().food(Nutrition.PRICKLY_PEAR_JUICE.food(), Nutrition.PRICKLY_PEAR_JUICE.drink()).craftRemainder(Items.GLASS_BOTTLE)));
	public static final DeferredHolder<Item, Item> LONG_PRICKLY_PEAR_JUICE = registerItem("long_prickly_pear_juice",
		() -> new PricklyPearJuiceItem(DelightfulItems.props().food(Nutrition.LONG_PRICKLY_PEAR_JUICE.food(), Nutrition.LONG_PRICKLY_PEAR_JUICE.drink()).craftRemainder(Items.GLASS_BOTTLE), Modid.FR));
	public static final DeferredHolder<Item, Item> JAM_JAR = registerItem("jam_jar",
		() -> new JamJarItem(DelightfulItems.props().food(Nutrition.JAM_JAR.food(), Nutrition.JAM_JAR.consumable()).craftRemainder(Items.GLASS_BOTTLE), false, false));
	public static final DeferredHolder<Item, Item> GLOW_JAM_JAR = registerItem("glow_jam_jar",
		() -> new JamJarItem(DelightfulItems.props().food(Nutrition.GLOW_JAM_JAR.food(), Nutrition.GLOW_JAM_JAR.consumable()).craftRemainder(Items.GLASS_BOTTLE), true, false));
	public static final DeferredHolder<Item, Item> NUT_BUTTER_BOTTLE = registerItem("nut_butter_bottle", () -> new NutButterBottleItem((DelightfulItems.props().food(Nutrition.NUT_BUTTER_BOTTLE.food(), Nutrition.NUT_BUTTER_BOTTLE.consumable()).craftRemainder(Items.GLASS_BOTTLE))));
	public static final DeferredHolder<Item, Item> AGED_ROE = registerItem("aged_roe", () ->
		// TODO 26.1: Modid.BC.loaded() && Modid.LFL.loaded() ? BrewinChewinCompat.getAgedRoe() :
		new CompatConsumableItem(DelightfulItems.props().stacksTo(16).food(Nutrition.AGED_ROE.food(), Nutrition.AGED_ROE.consumable()).craftRemainder(Items.GLASS_BOTTLE), false, false, Mods.Strategy.AND, Modid.BC, Modid.LFL)
	);
	public static final DeferredHolder<Item, Item> CAVIAR = registerItem("caviar", () ->
		// TODO 26.1: Modid.BC.loaded() && Modid.LFL.loaded() && Modid.TIDE.loaded() ? BrewinChewinCompat.getCaviar() :
		new CompatConsumableItem(DelightfulItems.props().stacksTo(16).food(Nutrition.CAVIAR.food(), Nutrition.CAVIAR.consumable()).craftRemainder(Items.GLASS_BOTTLE), false, false, Mods.Strategy.AND, Modid.BC, Modid.LFL, Modid.TIDE)
	);
	public static final DeferredHolder<Item, Item> ROE_ROLL = registerItem("roe_roll", () -> new RoeBliniItem(DelightfulItems.props().food(Nutrition.ROE_ROLL.food(), Nutrition.ROE_ROLL.consumable())));
	public static final DeferredHolder<Item, Item> ROE_BLINI = registerItem("roe_blini", () -> new RoeBliniItem(DelightfulItems.props().food(Nutrition.ROE_BLINI.food(), Nutrition.ROE_BLINI.consumable())));
	public static final DeferredHolder<Item, Item> SALMON_AND_ROE_BLINI = registerItem("salmon_and_roe_blini", () -> new RoeBliniItem(DelightfulItems.props().food(Nutrition.SALMON_AND_ROE_BLINI.food(), Nutrition.SALMON_AND_ROE_BLINI.consumable())));
	public static final DeferredHolder<Item, Item> CRAB_RANGOON = registerItem("crab_rangoon",
		() -> new CrabRangoonItem(DelightfulItems.props().food(Nutrition.CRAB_RANGOON.food(), Nutrition.CRAB_RANGOON.consumable()), true));
	public static final DeferredHolder<Item, Item> NUT_BUTTER_AND_JAM_SANDWICH = registerItem("nut_butter_and_jam_sandwich", () -> new NutButterJamSandwichItem(DelightfulItems.props().food(Nutrition.NUT_BUTTER_AND_JAM_SANDWICH.food(), Nutrition.NUT_BUTTER_AND_JAM_SANDWICH.consumable())));
	public static final DeferredHolder<Item, Item> CHEESEBURGER = registerItem("cheeseburger", () -> new CheeseburgerItem(DelightfulItems.props().food(Nutrition.CHEESEBURGER.food(), Nutrition.CHEESEBURGER.consumable())));
	public static final DeferredHolder<Item, Item> DELUXE_CHEESEBURGER = registerConsumable("deluxe_cheeseburger", Nutrition.DELUXE_CHEESEBURGER, null, true, false);
	public static final DeferredHolder<Item, Item> CHUNKWICH = registerCompatFood("chunkwich", Nutrition.CHUNKWICH, true, Modid.RL);
	public static final DeferredHolder<Item, Item> ROCK_CANDY = registerItem("rock_candy",
		() -> new RockCandyItem(DelightfulItems.props().food(Nutrition.ROCK_CANDY.food(), Nutrition.ROCK_CANDY.consumable()).stacksTo(16).craftRemainder(Items.STICK)));
	public static final DeferredHolder<Item, Item> MARSHMALLOW_STICK = registerItem("marshmallow_stick",
		() -> new MarshmallowStickItem(DelightfulItems.props().food(Nutrition.MARSHMALLOW_STICK.food(), Nutrition.MARSHMALLOW_STICK.consumable()).stacksTo(16).craftRemainder(Items.STICK), true));
	public static final DeferredHolder<Item, Item> COOKED_MARSHMALLOW_STICK = registerItem("cooked_marshmallow_stick",
		() -> new MarshmallowStickItem(DelightfulItems.props().food(Nutrition.COOKED_MARSHMALLOW_STICK.food(), Nutrition.COOKED_MARSHMALLOW_STICK.consumable()).stacksTo(16).craftRemainder(Items.STICK), true));
	public static final DeferredHolder<Item, Item> SMORE = registerConsumable("smore", Nutrition.SMORE, null, true, false);
	public static final DeferredHolder<Item, Item> HONEY_GLAZED_WALNUT = registerItem("honey_glazed_walnut",
		() -> new HoneyGlazedWalnutItem(DelightfulItems.props().food(Nutrition.HONEY_GLAZED_WALNUT.food(), Nutrition.HONEY_GLAZED_WALNUT.consumable())));
	public static final DeferredHolder<Item, Item> VENISON_CHOPS = registerItem("venison_chops",
		() -> new VenisonChopsItem(DelightfulItems.props().food(Nutrition.VENISON_CHOPS.food(), Nutrition.VENISON_CHOPS.consumable())));
	public static final DeferredHolder<Item, Item> COOKED_VENISON_CHOPS = registerItem("cooked_venison_chops",
		() -> new VenisonChopsItem(DelightfulItems.props().food(Nutrition.COOKED_VENISON_CHOPS.food(), Nutrition.COOKED_VENISON_CHOPS.consumable())));
	public static final DeferredHolder<Item, Item> RAW_GOAT = registerItem("raw_goat",
		() -> new GoatMeatItem(DelightfulItems.props().food(Nutrition.RAW_GOAT.food(), Nutrition.RAW_GOAT.consumable())));
	public static final DeferredHolder<Item, Item> COOKED_GOAT = registerItem("cooked_goat",
		() -> new GoatMeatItem(DelightfulItems.props().food(Nutrition.COOKED_GOAT.food(), Nutrition.COOKED_GOAT.consumable())));
	public static final DeferredHolder<Item, Item> MINI_MELON = registerItem("mini_melon", () ->
		new BlockItem(DelightfulBlocks.MINI_MELON.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> CANTALOUPE = registerItem("cantaloupe", () ->
		new BlockItem(DelightfulBlocks.CANTALOUPE.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> CANTALOUPE_SEEDS = registerItem("cantaloupe_seeds",
		() -> new BlockItem(DelightfulBlocks.CANTALOUPE_PLANT.get(), DelightfulItems.props()));
	public static final DeferredHolder<Item, Item> CANTALOUPE_SLICE = registerFood("cantaloupe_slice", Nutrition.CANTALOUPE_SLICE);
	public static final DeferredHolder<Item, Item> CANTALOUPE_BREAD = registerConsumable("cantaloupe_bread", Nutrition.CANTALOUPE_BREAD, null, true, false);
	public static final DeferredHolder<Item, Item> WRAPPED_CANTALOUPE = registerConsumable("wrapped_cantaloupe", Nutrition.WRAPPED_CANTALOUPE, null, true, false);
	public static final DeferredHolder<Item, Item> CANTALOUPE_POPSICLE = registerConsumable("cantaloupe_popsicle", Nutrition.CANTALOUPE_POPSICLE, Items.STICK, true, false);
	public static final DeferredHolder<Item, Item> STUFFED_CANTALOUPE_BLOCK = registerItem("stuffed_cantaloupe_block",
		() -> new PlaceableItem(DelightfulBlocks.STUFFED_CANTALOUPE_BLOCK.get(), DelightfulItems.props().stacksTo(1)));
	public static final DeferredHolder<Item, Item> STUFFED_CANTALOUPE = registerConsumable("stuffed_cantaloupe", Nutrition.STUFFED_CANTALOUPE, Items.BOWL, true, false);

	// Gummies
	public static final DeferredHolder<Item, Item> SALMONBERRY_GUMMY = registerItem("salmonberry_gummy", () ->
		new GummyItem(DelightfulItems.props().food(Nutrition.SALMONBERRY_GUMMY.food(), Nutrition.SALMONBERRY_GUMMY.consumable())));
	public static final DeferredHolder<Item, Item> MATCHA_GUMMY = registerItem("matcha_gummy", () ->
		new GummyItem(DelightfulItems.props().food(Nutrition.MATCHA_GUMMY.food(), Nutrition.MATCHA_GUMMY.consumable())));
	public static final DeferredHolder<Item, Item> CANTALOUPE_GUMMY = registerItem("cantaloupe_gummy", () ->
		new GummyItem(DelightfulItems.props().food(Nutrition.CANTALOUPE_GUMMY.food(), Nutrition.CANTALOUPE_GUMMY.consumable())));
	public static final DeferredHolder<Item, Item> SOURCE_BERRY_GUMMY = registerItem("source_berry_gummy", () ->
		new SourceBerryGummyItem(DelightfulItems.props().food(ArsNouveauCompat.SOURCE_BERRY_GUMMY.food(), ArsNouveauCompat.SOURCE_BERRY_GUMMY.consumable())));

	// Roe
	public static final DeferredHolder<Item, Item> STURGEON_ROE = registerItem("sturgeon_roe", () ->
				new CompatItem(DelightfulItems.props(), Modid.LFL)
	);

	// Debug Items
	public static final DeferredHolder<Item, Item> DEBUG_GLOOMGOURD_PIE = registerItem("debug_gloomgourd_pie",
		() -> new BlockItem(DelightfulBlocks.GLOOMGOURD_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_BLUEBERRY_PIE = registerItem("debug_blueberry_pie",
		() -> new BlockItem(DelightfulBlocks.BLUEBERRY_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_GREEN_APPLE_PIE = registerItem("debug_green_apple_pie",
		() -> new BlockItem(DelightfulBlocks.GREEN_APPLE_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_CHORUS_PIE = registerItem("debug_chorus_pie",
		() -> new BlockItem(DelightfulBlocks.CHORUS_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_MULBERRY_PIE = registerItem("debug_mulberry_pie",
		() -> new BlockItem(DelightfulBlocks.MULBERRY_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_PASSION_FRUIT_TART = registerItem("debug_passion_fruit_tart",
		() -> new BlockItem(DelightfulBlocks.PASSION_FRUIT_TART.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_MUTTON_PIE = registerItem("debug_mutton_pie",
		() -> new BlockItem(DelightfulBlocks.MUTTON_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});
	public static final DeferredHolder<Item, Item> DEBUG_SOURCE_BERRY_PIE = registerItem("debug_source_berry_pie",
		() -> new BlockItem(DelightfulBlocks.SOURCE_BERRY_PIE.get(), DelightfulItems.props()) {
			@Override
			public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag flag) {
				List<Component> tooltip = Util.tooltipList(tooltipOut);
				tooltip.add(TextUtils.DEBUG_ITEM);
			}
		});

	// Registers food, optional craftRemainder
	public static DeferredHolder<Item, Item> registerFood(String name, DFood food, Item... remainder) {
		if (remainder.length > 0) {
			if (remainder[0].equals(Items.BOWL)) {
				return registerItem(name,
						() -> new DConsumableItem(DelightfulItems.props().food(food.food(), food.consumable()).craftRemainder(Items.BOWL)));
			} else {
				return registerConsumable(name, food, remainder[0], false, false);
			}
		}
		return registerItem(name, () -> new DConsumableItem(DelightfulItems.props().food(food.food(), food.consumable())));
	}

	public static DeferredHolder<Item, Item> registerConsumable(String name, DFood food, @Nullable Item remainder, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
		return registerItem(name,
			() -> {
				Item.Properties props = DelightfulItems.props().food(food.food(), food.consumable());
				if (remainder != null) props.craftRemainder(remainder);
				return new DConsumableItem(props, hasFoodEffectTooltip, hasCustomTooltip);
			});
	}

	public static DeferredHolder<Item, Item> registerCompatFood(String name, DFood food, boolean hasFoodEffectTooltip, Modid... modid) {
		return registerItem(name,
			() -> new CompatConsumableItem((DelightfulItems.props().food(food.food(), food.consumable())), hasFoodEffectTooltip, false, modid));
	}

	public static DeferredHolder<Item, Item> registerCompatPieSlice(String pieName, DFood food, Modid modid) {
		return registerItem(pieName + "_slice",
			() -> new CompatPieSliceItem((DelightfulItems.props().food(food.food(), food.consumable())), modid));
	}

	private static final ThreadLocal<ResourceKey<Item>> CURRENT = new ThreadLocal<>();

	public static DeferredHolder<Item, Item> registerItem(String name, Supplier<? extends Item> item) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Util.rl(Delightful.MODID, name));
		return ITEMS.register(name, () -> {
			CURRENT.set(key);
			try {
				return item.get();
			} finally {
				CURRENT.remove();
			}
		});
	}

	// Use this instead of new Item.Properties(), it sets the item id
	public static Item.Properties props() {
		Item.Properties properties = new Item.Properties();
		ResourceKey<Item> key = CURRENT.get();
		if (key != null) {
			properties.setId(key);
			if (BuiltInRegistries.BLOCK.containsKey(key.identifier())) {
				properties.useBlockDescriptionPrefix();
			}
		}
		return properties;
	}

	public static void create(IEventBus bus) {
		ITEMS.register(bus);
	}

	public static final List<Identifier> NO_GEN = List.of(
		DEBUG_BLUEBERRY_PIE.getId(),
		DEBUG_CHORUS_PIE.getId(),
		DEBUG_GLOOMGOURD_PIE.getId(),
		DEBUG_MUTTON_PIE.getId(),
		DEBUG_MULBERRY_PIE.getId(),
		DEBUG_GREEN_APPLE_PIE.getId(),
		DEBUG_PASSION_FRUIT_TART.getId(),
		DEBUG_SOURCE_BERRY_PIE.getId()
	);
}
