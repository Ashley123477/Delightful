package net.brnbrd.delightful.data.gen;

import java.util.concurrent.CompletableFuture;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.knife.Knives;
import net.brnbrd.delightful.compat.BWGCompat;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.UnusualEndCompat;
import net.brnbrd.delightful.compat.WindsweptCompat;
import net.brnbrd.delightful.compat.abnormals.AquaticCompat;
import net.brnbrd.delightful.compat.abnormals.AtmosphericCompat;
import net.brnbrd.delightful.compat.brewinandchewin.BrewinChewinCompat;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.CompatibilityTags;
import vectorwing.farmersdelight.common.tag.ModTags;

public class DelightfulItemTagProvider extends ItemTagsProvider {
	public DelightfulItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider, Delightful.MODID);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		// Minecraft
		this.tag(ItemTags.MEAT).add(DelightfulItems.ANIMAL_FAT.get(), DelightfulItems.VENISON_CHOPS.get(),
			DelightfulItems.COOKED_VENISON_CHOPS.get(), DelightfulItems.RAW_GOAT.get(), DelightfulItems.COOKED_GOAT.get());
		this.tag(ItemTags.FLOWERS).addTag(DelightfulItemTags.FLOWERS_LAVENDER);
		this.tag(ItemTags.SMALL_FLOWERS)
			.addTag(DelightfulItemTags.FLOWERS_AZALEA)
			.add(DelightfulItems.WILD_SALMONBERRIES.get());
		this.tag(ItemTags.FOX_FOOD).addTag(Util.it("c", "foods/berry"));
		this.tag(ItemTags.STAIRS)
			.add(DelightfulItems.GLOW_JAM_COOKIE_TILE_STAIRS.get())
			.add(DelightfulItems.SOURCE_BERRY_COOKIE_TILE_STAIRS.get());
		this.tag(ItemTags.SLABS)
			.add(DelightfulItems.GLOW_JAM_COOKIE_TILE_SLAB.get())
			.add(DelightfulItems.SOURCE_BERRY_COOKIE_TILE_SLAB.get());
		this.tag(ItemTags.WALLS)
			.add(DelightfulItems.GLOW_JAM_COOKIE_TILE_WALL.get())
			.add(DelightfulItems.SOURCE_BERRY_COOKIE_TILE_WALL.get());

		// Farmer's Delight
		this.tag(ModTags.Items.SNACKS) // multi-ingredient food which don't need a container
			.add(DelightfulItems.CHEESEBURGER.get())
			.add(DelightfulItems.CHUNKWICH.get())
			.add(DelightfulItems.CRAB_RANGOON.get())
			.add(DelightfulItems.DELUXE_CHEESEBURGER.get())
			.add(DelightfulItems.NUT_BUTTER_AND_JAM_SANDWICH.get())
			.add(DelightfulItems.ROASTED_ACORN.get())
			.add(DelightfulItems.ROE_ROLL.get())
			.add(DelightfulItems.ROE_BLINI.get())
			.add(DelightfulItems.SALMON_AND_ROE_BLINI.get())
			.add(DelightfulItems.WRAPPED_CANTALOUPE.get());
		this.tag(ModTags.Items.SWEETS) // sweet prepared foods, usually desserts
			.add(DelightfulItems.BAKLAVA_SLICE.get())
			.add(DelightfulItems.BLUEBERRY_PIE_SLICE.get())
			.add(DelightfulItems.CANTALOUPE_BREAD.get())
			.add(DelightfulItems.CANTALOUPE_POPSICLE.get())
			.add(DelightfulItems.CHORUS_MUFFIN.get())
			.add(DelightfulItems.CHORUS_PIE_SLICE.get())
			.add(DelightfulItems.COOKED_MARSHMALLOW_STICK.get())
			.add(DelightfulItems.GLOOMGOURD_PIE_SLICE.get())
			.add(DelightfulItems.GLOW_JAM_COOKIE.get())
			.add(DelightfulItems.GREEN_APPLE_PIE_SLICE.get())
			.add(DelightfulItems.HONEY_GLAZED_WALNUT.get())
			.add(DelightfulItems.MARSHMALLOW_STICK.get())
			.add(DelightfulItems.MULBERRY_PIE_SLICE.get())
			.add(DelightfulItems.MUTTON_PIE_SLICE.get())
			.add(DelightfulItems.PASSION_FRUIT_TART_SLICE.get())
			.add(DelightfulItems.ROCK_CANDY.get())
			.add(DelightfulItems.SALMONBERRY_PIE_SLICE.get())
			.add(DelightfulItems.SMORE.get())
			.add(DelightfulItems.SOURCE_BERRY_COOKIE.get());
		this.tag(ModTags.Items.MEALS)
			.add(DelightfulItems.CACTUS_CHILI.get())
			.add(DelightfulItems.CACTUS_SOUP.get())
			.add(DelightfulItems.VENISON_STEW.get())
			.add(DelightfulItems.SINIGANG.get())
			.add(DelightfulItems.COCONUT_CURRY.get())
			.add(DelightfulItems.FIELD_SALAD.get())
			.add(DelightfulItems.STUFFED_CANTALOUPE.get());
		this.tag(ModTags.Items.FEASTS)
			.add(DelightfulItems.STUFFED_CANTALOUPE_BLOCK.get());
		this.tag(ModTags.Items.PIES).addTag(DelightfulItemTags.COMPAT_PIES);
		this.tag(ModTags.Items.WILD_CROPS).add(DelightfulItems.WILD_SALMONBERRIES.get());
		this.tag(DelightfulItemTags.STONE_CABINETS)
			.add(DelightfulItems.BASALT_CABINET.get())
			.add(DelightfulItems.QUARTZ_CABINET.get());
		this.tag(ModTags.Items.CABINETS).addTag(DelightfulItemTags.STONE_CABINETS);

		// Knives
		var FDknives = this.tag(ModTags.Items.KNIVES);
		var toolsknives = this.tag(Util.it("c", "tools/knife"));
		DelightfulItems.ITEMS.getEntries().stream()
			.map(DeferredHolder::get).filter(i -> i instanceof KnifeItem).forEach(knife -> {
				FDknives.add(knife);
				toolsknives.add(knife);
			});
		this.tag(ItemTags.PIGLIN_LOVED).add(Knives.REFINED_GLOWSTONE.get());

		// Delightful
		this.tag(DelightfulItemTags.ROASTED_MARSHMALLOWS)
			.add(DelightfulItems.COOKED_MARSHMALLOW_STICK.get())
			.add(TagEntry.optionalElement(Modid.HH.rl("roasted_marshmallow_stick")));
		this.tag(DelightfulItemTags.VEGETARIAN_PATTIES)
			.add(TagEntry.optionalElement(Modid.MD.rl("vegan_patty")))
			.add(TagEntry.optionalElement(Modid.VEG.rl("cooked_vegetarian_patty")));
		this.tag(DelightfulItemTags.PATTIES)
			.addTag(DelightfulItemTags.VEGETARIAN_PATTIES)
			.add(ModItems.BEEF_PATTY.get());
		this.tag(DelightfulItemTags.ROTTEN)
			.add(Items.ROTTEN_FLESH)
			.add(TagEntry.optionalElement(Modid.RL.rl("rotten_chunk")))
			.add(TagEntry.optionalElement(Modid.UG.rl("rotten_blisterberry")));
		this.tag(DelightfulItemTags.SPITE)
			.add(TagEntry.optionalElement(Modid.ECO.rl("prickly_pear")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("cooked_prickly_pear")));
		this.tag(DelightfulItemTags.FIRE_KNIVES)
			.add(Knives.FIERY.get())
			.add(Knives.KIWANO.get())
			.add(Knives.BLAZING.get());
		this.tag(DelightfulItemTags.COMPAT_PIES)
			.add(TagEntry.optionalElement(Modid.AN.rl("source_berry_pie")))
			.add(TagEntry.optionalElement(Modid.UG.rl("gloomgourd_pie")))
			.add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.blueberry_pie)))
			.add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.green_apple_pie)))
			.add(TagEntry.optionalElement(Modid.UE.rl(UnusualEndCompat.chorus_pie)))
			.add(TagEntry.optionalElement(Modid.UA.rl(AquaticCompat.mulberry_pie)))
			.add(TagEntry.optionalElement(Modid.AT.rl(AtmosphericCompat.PASSION_FRUIT_TART)))
			.add(TagEntry.optionalElement(Modid.WS.rl(WindsweptCompat.MUTTON_PIE)));

		// FD/Vanilla Crops
		this.tag(CommonTags.Items.CROPS_TOMATO).add(TagEntry.optionalElement(Modid.SAS.rl("tomato_slices")));
		this.tag(CommonTags.Items.CROPS_ONION)
			.add(TagEntry.optionalElement(Modid.BWG.rl("oddion_bulb")))
			.add(TagEntry.optionalElement(Modid.SAS.rl("sliced_onion")));
		this.tag(Tags.Items.CROPS_POTATO)
			.add(TagEntry.optionalElement(Modid.MOD.rl("diced_potatoes")))
			.add(TagEntry.optionalElement(Modid.CAD.rl("potato_slice")));
		this.tag(Tags.Items.CROPS_CARROT).add(TagEntry.optionalElement(Modid.SAS.rl("chopped_carrot")));
		this.tag(Tags.Items.CROPS_BEETROOT).add(TagEntry.optionalElement(Modid.SAS.rl("chopped_beetroot")));

		// Other Crops
		this.tag(DelightfulItemTags.CROPS_ACORN).addTag(DelightfulItemTags.NUTS_ACORN);
		this.tag(DelightfulItemTags.CROPS_CACTUS)
			.add(DelightfulItems.CACTUS_FLESH.get())
			.add(TagEntry.optionalTag(Modid.C.rl("crops/cactus_paddle")));
		this.tag(DelightfulItemTags.CROPS_CORN)
			.add(TagEntry.optionalElement(Modid.CD.rl("corn_cob")))
			.add(TagEntry.optionalElement(Modid.HH.rl("corn")))
			.add(TagEntry.optionalElement(Modid.CORN.rl("corn")));
		this.tag(DelightfulItemTags.CROPS_GINGER)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/vegetable/ginger")))
			.add(TagEntry.optionalElement(Modid.SS.rl("ginger")))
			.add(TagEntry.optionalElement(Modid.WS.rl("ginger_root")));
		this.tag(Util.it("c", "crops")).replace(false)
			.addTag(DelightfulItemTags.CROPS_ACORN)
			.addTag(DelightfulItemTags.CROPS_CACTUS)
			.addTag(DelightfulItemTags.CROPS_CORN)
			.addTag(DelightfulItemTags.CROPS_GINGER);

		// Salad Ingredients
		this.tag(DelightfulItemTags.SALAD_INGREDIENTS_CLOVER).add(DelightfulItems.CHOPPED_CLOVER.get());
		this.tag(Util.it("c", "foods/leafy_green")).addTag(DelightfulItemTags.SALAD_INGREDIENTS_CLOVER);

		// Vegetables
		this.tag(Util.it("c", "foods/vegetable/ghost_pepper"))
			.add(TagEntry.optionalTag(Util.rl("c", "foods/ghost_pepper")))
			.add(TagEntry.optionalTag(Util.rl("c", "vegetables/ghost_pepper")))
			.add(TagEntry.optionalElement(Modid.VD.rl("ghost_pepper")));
		this.tag(DelightfulItemTags.VEGETABLES_SPICY)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/vegetable/ghost_pepper")))
			.add(TagEntry.optionalTag(Modid.C.rl("chilipepper")))
			.add(TagEntry.optionalTag(Modid.C.rl("chile_peppers")))
			.add(TagEntry.optionalTag(Modid.C.rl("crops/chile_pepper")))
			.add(TagEntry.optionalTag(Modid.CR.rl("hot_nether_fruits")))
			.add(TagEntry.optionalElement(Modid.MND.rl("bullet_pepper")));
		this.tag(DelightfulItemTags.VEGETABLES_CUCUMBER).add(TagEntry.optionalElement(Modid.CD.rl("cucumber")));
		this.tag(Util.it("c", "foods/vegetable")).replace(false)
			.addTag(DelightfulItemTags.VEGETABLES_CUCUMBER)
			.addTag(DelightfulItemTags.VEGETABLES_SPICY);

		// Fruits
		// only one way, or the tags loop
		for (String fruit : new String[]{"apple", "banana", "baobab", "bayberry", "blackberries", "blackcurrant",
			"blood_orange", "blueberries", "cantaloupe", "cherry", "chorus", "citron", "citrus", "cranberries",
			"currant", "dragon_fruit", "elderberry", "fig", "gearo_berry", "glow_berries", "grapefruit",
			"green_apple", "hawberry", "jabuticaba", "kiwano", "kiwi", "lemon", "lime", "lucuma", "mandarin",
			"mangosteen", "melon", "mulberry", "orange", "passion_fruit", "peanut", "pitaya", "plum",
			"pomegranate", "pomelo", "prickly_pear", "rambutan", "raspberries", "redcurrant", "salmonberries",
			"sourceberry", "strawberry", "sweet_berries", "torchberries", "walnut", "whitecurrant", "wild_berries", "yucca"}) {
			this.tag(Util.it("c", "foods/fruit/" + fruit))
				.add(TagEntry.optionalTag(Util.rl("c", "foods/" + fruit)))
				.add(TagEntry.optionalTag(Util.rl("c", "fruits/" + fruit)));
		}
		for (String fruit : new String[]{"banana", "strawberry", "fig", "lemon", "lime", "mangosteen",
			"mulberry", "orange", "passion_fruit", "pomegranate"}) {
			this.tag(DelightfulItemTags.FRUITS).addTag(Util.it("c", "foods/fruit/" + fruit));
		}
		this.tag(Util.it("c", "foods/fruit/banana"))
			.add(TagEntry.optionalElement(Modid.N.rl("banana")));
		this.tag(Util.it("c", "foods/fruit/strawberry"))
			.add(TagEntry.optionalElement(Modid.N.rl("strawberries")));
		this.tag(Util.it("c", "foods/fruit/mulberry")).add(TagEntry.optionalElement(Modid.UA.rl("mulberry")));
		this.tag(DelightfulItemTags.FRUITS_APPLE).add(Items.APPLE);
		this.tag(DelightfulItemTags.FRUITS_MELON).add(Items.MELON_SLICE);
		this.tag(DelightfulItemTags.FRUITS_CHORUS).add(Items.CHORUS_FRUIT);
		this.tag(DelightfulItemTags.FRUITS_SWEET_BERRIES).add(Items.SWEET_BERRIES);
		this.tag(DelightfulItemTags.FRUITS_GLOW_BERRIES).add(Items.GLOW_BERRIES);
		this.tag(DelightfulItemTags.FRUITS_CANTALOUPE).add(DelightfulItems.CANTALOUPE_SLICE.get());
		this.tag(DelightfulItemTags.FRUITS_SALMONBERRIES).add(DelightfulItems.SALMONBERRIES.get());
		this.tag(DelightfulItemTags.FRUITS_KIWI).add(TagEntry.optionalElement(Modid.HED.rl("kiwi")));
		this.tag(DelightfulItemTags.FRUITS_GREEN_APPLE).add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.green_apple)));
		this.tag(DelightfulItemTags.FRUITS_YUCCA)
			.add(TagEntry.optionalElement(Modid.AT.rl(AtmosphericCompat.YUCCA)))
			.add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.yucca)));
		this.tag(DelightfulItemTags.FRUITS_BLUEBERRIES)
			.add(TagEntry.optionalElement(Modid.HH.rl("blueberries")))
			.add(TagEntry.optionalElement(Modid.BWG.rl("blueberries")))
			.add(TagEntry.optionalElement(Modid.WB.rl("blueberries")))
			.add(TagEntry.optionalElement(Modid.NF.rl("blueberries")));
		this.tag(DelightfulItemTags.FRUITS_CURRANT)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/blackcurrant")))
			.add(TagEntry.optionalElement(Modid.RC.rl("blackcurrant")));
		this.tag(DelightfulItemTags.FRUITS_REDCURRANT).add(TagEntry.optionalElement(Modid.RC.rl("redcurrant")));
		this.tag(DelightfulItemTags.FRUITS_WHITECURRANT).add(TagEntry.optionalElement(Modid.RC.rl("whitecurrant")));
		this.tag(DelightfulItemTags.FRUITS_BAOBAB).add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.baobab)));
		this.tag(DelightfulItemTags.FRUITS_PRICKLY_PEAR).add(TagEntry.optionalElement(Modid.ECO.rl("prickly_pear")));
		this.tag(DelightfulItemTags.FRUITS_TORCHBERRIES).add(TagEntry.optionalElement(Modid.TF.rl("torchberries")));
		this.tag(DelightfulItemTags.FRUITS_SOURCEBERRY).add(TagEntry.optionalElement(Modid.AN.rl("sourceberry_bush")));
		this.tag(DelightfulItemTags.FRUITS_ELDERBERRY).add(TagEntry.optionalElement(Modid.RC.rl("elderberry")));
		this.tag(DelightfulItemTags.FRUITS_GEARO_BERRY).add(TagEntry.optionalElement(Modid.VD.rl("gearo_berry")));
		this.tag(DelightfulItemTags.FRUITS_RASPBERRIES)
			.add(TagEntry.optionalElement(Modid.HH.rl("raspberry")))
			.add(TagEntry.optionalElement(Modid.WB.rl("raspberry")));
		this.tag(DelightfulItemTags.FRUITS_BLACKBERRIES).add(TagEntry.optionalElement(Modid.WB.rl("blackberry")));
		this.tag(DelightfulItemTags.FRUITS_CRANBERRIES).add(TagEntry.optionalElement(Modid.WB.rl("cranberries")));
		this.tag(DelightfulItemTags.FRUITS_WILD_BERRIES).add(TagEntry.optionalElement(Modid.WS.rl("wild_berries")));
		this.tag(DelightfulItemTags.FRUITS_CHERRY)
			.add(TagEntry.optionalElement(Modid.HH.rl("cherry")))
			.add(TagEntry.optionalElement(Modid.FA.rl("cherry_peach")));
		this.tag(DelightfulItemTags.FRUITS_PLUM).add(TagEntry.optionalElement(Modid.ENV.rl("plum")));
		this.tag(DelightfulItemTags.FRUITS_BLOOD_ORANGE).add(TagEntry.optionalElement(Modid.AT.rl("blood_orange")));
		this.tag(DelightfulItemTags.FRUITS_DRAGON_FRUIT).add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/pitaya")));
		this.tag(DelightfulItemTags.FRUITS).replace(false)
			.addTag(Util.it("c", "foods/berry"))
			.addTag(DelightfulItemTags.FRUITS_CITRUS)
			.addTag(DelightfulItemTags.FRUITS_CHORUS)
			.addTag(DelightfulItemTags.FRUITS_GREEN_APPLE)
			.addTag(DelightfulItemTags.FRUITS_YUCCA)
			.add(TagEntry.optionalTag(Modid.C.rl("black_grapes")))
			.add(TagEntry.optionalTag(Modid.C.rl("green_grapes")))
			.add(TagEntry.optionalElement(Modid.AN.rl("mendosteen_pod")))
			.add(TagEntry.optionalElement(Modid.AN.rl("bombegranate_pod")))
			.add(TagEntry.optionalElement(Modid.AN.rl("frostaya_pod")))
			.add(TagEntry.optionalElement(Modid.AN.rl("bastion_pod")))
			.add(TagEntry.optionalElement(Modid.EE.rl("bolloom_fruit")))
			.add(TagEntry.optionalElement(Modid.EP.rl("oblifruit")))
			.add(TagEntry.optionalElement(Modid.UG.rl("droopvine_item")))
			.add(TagEntry.optionalElement(Util.rl("ars_elemental", "flashpine_pod")));
		this.tag(Util.it("c", "foods/berry")).replace(false)
			.addTag(DelightfulItemTags.FRUITS_SWEET_BERRIES)
			.addTag(DelightfulItemTags.FRUITS_GLOW_BERRIES)
			.addTag(DelightfulItemTags.FRUITS_SALMONBERRIES)
			.addTag(DelightfulItemTags.FRUITS_TORCHBERRIES)
			.addTag(DelightfulItemTags.FRUITS_SOURCEBERRY)
			.addTag(DelightfulItemTags.FRUITS_ELDERBERRY)
			.addTag(DelightfulItemTags.FRUITS_CURRANT)
			.addTag(DelightfulItemTags.FRUITS_REDCURRANT)
			.addTag(DelightfulItemTags.FRUITS_WHITECURRANT)
			.addTag(DelightfulItemTags.FRUITS_BLUEBERRIES)
			.addTag(DelightfulItemTags.FRUITS_RASPBERRIES)
			.addTag(DelightfulItemTags.FRUITS_BLACKBERRIES)
			.addTag(DelightfulItemTags.FRUITS_CRANBERRIES)
			.addTag(DelightfulItemTags.FRUITS_CHERRY)
			.addTag(DelightfulItemTags.FRUITS_WILD_BERRIES)
			.addTag(DelightfulItemTags.FRUITS_GEARO_BERRY)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/strawberry")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/mulberry")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/hawberry")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/bayberry")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("soul_berry")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("wither_berry")))
			.add(TagEntry.optionalElement(Modid.UG.rl("blisterberry")))
			.add(TagEntry.optionalElement(Modid.DD.rl("bloom_berries")))
			.add(TagEntry.optionalElement(Modid.EN.rl("zure_berry")))
			.add(TagEntry.optionalElement(Modid.EP.rl("pream_berry")))
			.add(TagEntry.optionalElement(Modid.UE.rl("warped_berries")))
			.add(TagEntry.optionalElement(Modid.AE.rl("blue_berry")))
			.add(TagEntry.optionalElement(Modid.AER.rl("zanberry")))
			.add(TagEntry.optionalElement(Modid.DA.rl("goldenleaf_berries")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("midnight_berries")));
		this.tag(DelightfulItemTags.FRUITS_CITRUS).replace(false)
			.addTag(DelightfulItemTags.FRUITS_CITRON)
			.addTag(DelightfulItemTags.FRUITS_BLOOD_ORANGE)
			.addOptionalTag(DelightfulItemTags.FRUITS_ORANGE)
			.addOptionalTag(DelightfulItemTags.FRUITS_MANDARIN)
			.addOptionalTag(DelightfulItemTags.FRUITS_LIME)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/lemon")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/grapefruit")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/pomelo")));

		// Crab
		this.tag(DelightfulItemTags.RAW_CRAB) // Whole Crab
			.add(TagEntry.optionalElement(Modid.CRAB.rl("crab")))
			.add(TagEntry.optionalTag(Util.rl("finsandtails", "spindly_gem_crabs")));
		this.tag(DelightfulItemTags.COOKED_CRAB) // Whole Crab
			.add(TagEntry.optionalElement(Modid.CRAB.rl("cooked_crab")));
		// Cooked Crab Meat or Legs
		this.tag(DelightfulItemTags.RAW_CRAB_MEAT)
			.add(TagEntry.optionalElement(Modid.Q.rl("crab_leg")));
		this.tag(DelightfulItemTags.COOKED_CRAB_MEAT)
			.add(TagEntry.optionalElement(Modid.CRAB.rl("crab_legs")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("crab_meat")))
			.add(TagEntry.optionalElement(Modid.Q.rl("cooked_crab_leg")));
		this.tag(DelightfulItemTags.CRAB_CLAW_COOKED)
			.add(TagEntry.optionalElement(Modid.CR.rl("chieftain_claw")))
			.add(TagEntry.optionalElement(Util.rl("finsandtails", "cooked_bull_crab_claw")));
		this.tag(DelightfulItemTags.CRAB_CLAW)
			.addTag(DelightfulItemTags.CRAB_CLAW_COOKED)
			.add(TagEntry.optionalElement(Modid.CRAB.rl("crab_claw")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("crab_claw")))
			.add(TagEntry.optionalElement(Util.rl("finsandtails", "red_bull_crab_claw")))
			.add(TagEntry.optionalElement(Util.rl("finsandtails", "white_bull_crab_claw")));

		// Forge
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_SALMONBERRIES).add(DelightfulItems.SALMONBERRY_SACK.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_ACORN).add(DelightfulItems.ACORN_SACK.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_BLUEBERRIES).add(DelightfulItems.BLUEBERRY_SACK.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_MENDOSTEEN).add(DelightfulItems.MENDOSTEEN_CRATE.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_BASTION_FRUIT).add(DelightfulItems.BASTION_FRUIT_CRATE.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_FROSTAYA).add(DelightfulItems.FROSTAYA_CRATE.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_BOMBEGRANATE).add(DelightfulItems.BOMBEGRANATE_CRATE.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_GREEN_APPLE).add(DelightfulItems.GREEN_APPLE_CRATE.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_YUCCA_FRUIT).add(DelightfulItems.YUCCA_FRUIT_CRATE.get());
		this.tag(DelightfulItemTags.STORAGE_BLOCKS_BAOBAB_FRUIT).add(DelightfulItems.BAOBAB_FRUIT_CRATE.get());
		this.tag(Tags.Items.STORAGE_BLOCKS)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_SALMONBERRIES)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_ACORN)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_BLUEBERRIES)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_MENDOSTEEN)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_BASTION_FRUIT)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_FROSTAYA)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_BOMBEGRANATE)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_GREEN_APPLE)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_YUCCA_FRUIT)
			.addTag(DelightfulItemTags.STORAGE_BLOCKS_BAOBAB_FRUIT);
		this.tag(Tags.Items.MUSHROOMS).add(TagEntry.optionalElement(Modid.FORA.rl("blewit_mushroom")));
		this.tag(Tags.Items.TOOLS_FISHING_ROD).add(TagEntry.optionalElement(Modid.RA.rl("flux_fishing_rod")));
		this.tag(DelightfulItemTags.TOOLS_WRENCH).add(TagEntry.optionalElement(Modid.FOR.rl("wrench")));
		this.tag(Tags.Items.TOOLS).addTag(DelightfulItemTags.TOOLS_WRENCH);
		this.tag(DelightfulItemTags.WRENCHES).addTag(DelightfulItemTags.TOOLS_WRENCH);
		this.tag(DelightfulItemTags.ROE)
			.add(DelightfulItems.STURGEON_ROE.get())
			.add(TagEntry.optionalElement(Modid.LFL.rl("cod_roe")))
			.add(TagEntry.optionalElement(Modid.LFL.rl("pufferfish_roe")))
			.add(TagEntry.optionalElement(Modid.LFL.rl("salmon_roe")))
			.add(TagEntry.optionalElement(Modid.LFL.rl("tropical_fish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("bass_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("blizzard_fin_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("catfish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("koi_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("lanternfish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("lionfish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("perch_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("pike_roe")))
			.add(TagEntry.optionalElement(Modid.CR.rl("tiger_prawn_roe")));
		this.tag(DelightfulItemTags.WATER)
			.addTag(Util.it("c", "buckets/water"))
			.add(TagEntry.optionalElement(Modid.MD.rl("water_cup")));
		this.tag(DelightfulItemTags.FLOWERS_AZALEA)
			.add(TagEntry.optionalElement(Modid.ECO.rl("azalea_flower")))
			.add(TagEntry.optionalElement(Modid.TWIG.rl("azalea_flowers")));
		this.tag(DelightfulItemTags.FLOWERS_LAVENDER)
			.add(TagEntry.optionalElement(Modid.WS.rl("lavender")))
			.add(TagEntry.optionalElement(Modid.BOP.rl("lavender")))
			.add(TagEntry.optionalElement(Modid.BOP.rl("tall_lavender")));
		this.tag(DelightfulItemTags.CLOVER)
			.add(TagEntry.optionalElement(Modid.BOP.rl("clover")))
			.add(TagEntry.optionalElement(Modid.BWG.rl("clover_patch")))
			.add(TagEntry.optionalElement(Modid.TF.rl("clover_patch")))
			.add(TagEntry.optionalElement(Util.rl("regions_unexplored", "clover")));
		this.tag(DelightfulItemTags.CACTI)
			// Large
			.add(Items.CACTUS)
			.add(TagEntry.optionalElement(Modid.BWG.rl("barrel_cactus")))
			.add(TagEntry.optionalElement(Modid.BWG.rl("flowering_barrel_cactus")))
			.add(TagEntry.optionalElement(Modid.BWG.rl("prickly_pear_cactus")))
			.add(TagEntry.optionalElement(Modid.BWG.rl("golden_spined_cactus")))
			.add(TagEntry.optionalElement(Modid.HAB.rl("ball_cactus_block")))
			.add(TagEntry.optionalElement(Modid.BM.rl("saguaro_cactus")))
			// Small
			.add(TagEntry.optionalTag(Modid.HAB.rl("ball_cacti")))
			.add(TagEntry.optionalElement(Modid.BWG.rl("mini_cactus")))
			.add(TagEntry.optionalElement(Modid.BOP.rl("tiny_cactus")))
			.add(TagEntry.optionalElement(Modid.AT.rl("barrel_cactus")))
			.add(TagEntry.optionalElement(Modid.BM.rl("barrel_cactus")))
			.add(TagEntry.optionalElement(Util.rl("naturesaura", "aura_cactus")));
		this.tag(DelightfulItemTags.MATCHA).add(DelightfulItems.MATCHA.get());
		this.tag(Tags.Items.EGGS)
			.add(Items.TURTLE_EGG)
			.add(TagEntry.optionalElement(Modid.SM.rl("tortoise_egg")))
			.add(TagEntry.optionalElement(Modid.NA.rl("tortoise_egg")))
			.add(TagEntry.optionalElement(Modid.NA.rl("duck_egg")))
			.add(TagEntry.optionalElement(Modid.Q.rl("egg_parrot_red_blue")))
			.add(TagEntry.optionalElement(Modid.Q.rl("egg_parrot_blue")))
			.add(TagEntry.optionalElement(Modid.Q.rl("egg_parrot_green")))
			.add(TagEntry.optionalElement(Modid.Q.rl("egg_parrot_yellow_blue")))
			.add(TagEntry.optionalElement(Modid.Q.rl("egg_parrot_gray")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("turkey_egg")))
			.add(TagEntry.optionalElement(Modid.DA.rl("quail_egg")))
			.add(TagEntry.optionalElement(Util.rl("farmlife", "galliraptor_egg")))
			.add(TagEntry.optionalElement(Util.rl("etcetera", "eggple")));
		this.tag(Util.it("c", "foods/cooked_egg"))
			.add(TagEntry.optionalElement(Modid.AA.rl("fried_egg")))
			.add(TagEntry.optionalElement(Modid.IN.rl("fried_egg")))
			.add(TagEntry.optionalElement(Modid.NA.rl("cooked_egg")));
		this.tag(DelightfulItemTags.DUSTS_SALT)
			.add(TagEntry.optionalElement(Modid.HH.rl("salt")))
			.add(TagEntry.optionalElement(Modid.VGND.rl("salt")));
		this.tag(DelightfulItemTags.SALT).addTag(DelightfulItemTags.DUSTS_SALT);
		this.tag(DelightfulItemTags.DUSTS_FLOUR_WHEAT)
			.add(TagEntry.optionalTag(Util.rl("c", "flours/wheat")))
			.add(TagEntry.optionalElement(Modid.CRE.rl("wheat_flour")))
			.add(TagEntry.optionalElement(Modid.PN.rl("wheat_flour")))
			.add(TagEntry.optionalElement(Modid.EIO.rl("flour")));
		this.tag(DelightfulItemTags.DUSTS_FLOUR)
			.addTag(DelightfulItemTags.DUSTS_FLOUR_WHEAT)
			.addOptionalTag(DelightfulItemTags.DUSTS_FLOUR_NUT);
		this.tag(DelightfulItemTags.FLOUR).addTag(DelightfulItemTags.DUSTS_FLOUR);
		this.tag(DelightfulItemTags.DUSTS_ENDER_PEARL)
			.add(TagEntry.optionalElement(Modid.TH.rl("ender_pearl_dust")))
			.add(TagEntry.optionalElement(Modid.EIO.rl("powdered_ender_pearl")))
			.add(TagEntry.optionalElement(Modid.AE2.rl("ender_dust")));
		this.tag(DelightfulItemTags.DUSTS_WOOD).add(TagEntry.optionalElement(Modid.FOR.rl("wood_pulp")));
		this.tag(Tags.Items.DUSTS)
			.addTag(DelightfulItemTags.DUSTS_SALT)
			.addTag(DelightfulItemTags.DUSTS_FLOUR)
			.addTag(DelightfulItemTags.DUSTS_ENDER_PEARL)
			.addTag(DelightfulItemTags.DUSTS_WOOD)
			.add(TagEntry.optionalElement(Modid.AND.rl("wilden_horn_powder")))
			.add(TagEntry.optionalElement(Modid.AND.rl("wilden_spike_powder")))
			.add(TagEntry.optionalElement(Modid.DD.rl("soul_dust")))
			.add(TagEntry.optionalElement(Modid.RA.rl("flux_dust")))
			.add(TagEntry.optionalTag(Modid.C.rl("dusts/prismalium")))
			.add(TagEntry.optionalTag(Modid.C.rl("dusts/melodium")))
			.add(TagEntry.optionalTag(Modid.C.rl("dusts/stellarium")));
		this.tag(DelightfulItemTags.DOUGH_CORN)
			.add(TagEntry.optionalTag(Util.rl("c", "dough/corn")))
			.add(TagEntry.optionalElement(Modid.CD.rl("corn_dough")));
		this.tag(DelightfulItemTags.DOUGH_NUT)
			.add(DelightfulItems.NUT_DOUGH.get())
			.add(TagEntry.optionalTag(Util.rl("c", "dough/nut")));
		this.tag(Util.it("c", "foods/dough"))
			.addTag(DelightfulItemTags.DOUGH_NUT)
			.addTag(DelightfulItemTags.DOUGH_CORN)
			.add(TagEntry.optionalTag(Util.rl("c", "doughs")));
		this.tag(DelightfulItemTags.CORNBREAD)
			.add(TagEntry.optionalElement(Modid.CORN.rl("cornbread")))
			.add(TagEntry.optionalElement(Modid.HH.rl("cornbread")));
		this.tag(DelightfulItemTags.BURGER_BUN).add(TagEntry.optionalElement(Modid.SAS.rl("burger_bun")));
		this.tag(DelightfulItemTags.BATTER)
			.add(TagEntry.optionalElement(Modid.RUST.rl("batter")))
			.add(TagEntry.optionalElement(Modid.HH.rl("batter")));
		this.tag(DelightfulItemTags.PANCAKES)
			.add(TagEntry.optionalElement(Modid.SUP.rl("pancake")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("pancake")))
			.add(TagEntry.optionalElement(Modid.RUST.rl("pancake")))
			.add(TagEntry.optionalElement(Modid.RUST.rl("honey_pancake")))
			.add(TagEntry.optionalElement(Modid.RUST.rl("chocolate_pancake")))
			.add(TagEntry.optionalElement(Modid.RUST.rl("cherry_blossom_pancake")))
			.add(TagEntry.optionalElement(Modid.RUST.rl("vegetable_pancake")))
			.add(TagEntry.optionalElement(Modid.RUST.rl("pumpkin_pancake")));
		this.tag(Util.it("c", "foods/bread"))
			.addTag(DelightfulItemTags.CORNBREAD)
			.addTag(DelightfulItemTags.BURGER_BUN);
		this.tag(DelightfulItemTags.HOT_SPICES)
			.add(Items.BLAZE_POWDER)
			.addTag(DelightfulItemTags.VEGETABLES_SPICY)
			.add(TagEntry.optionalTag(Modid.MND.rl("hot_spice")));
		this.tag(DelightfulItemTags.AGED_ROES)
			.add(DelightfulItems.AGED_ROE.get())
			.add(DelightfulItems.CAVIAR.get());
		this.tag(DelightfulItemTags.PUMPKINS_PUMPKIN_BLOCKS)
			.add(Items.PUMPKIN)
			.add(Items.CARVED_PUMPKIN)
			.add(TagEntry.optionalElement(Modid.AUT.rl("large_pumpkin_slice")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("carved_large_pumpkin_slice")));
		this.tag(DelightfulItemTags.PUMPKINS)
			.addTag(DelightfulItemTags.PUMPKINS_PUMPKIN_BLOCKS)
			.add(ModItems.PUMPKIN_SLICE.get());
		this.tag(DelightfulItemTags.COCONUT).add(TagEntry.optionalElement(Modid.ECO.rl("coconut_slice")));
		this.tag(DelightfulItemTags.NUTS_ACORN)
			.add(DelightfulItems.ACORN.get())
			.add(TagEntry.optionalElement(Modid.SEED.rl("acorn")))
			.add(TagEntry.optionalElement(Modid.FORA.rl("black_acorn")));
		this.tag(DelightfulItemTags.NUTS_WALNUT)
			.add(TagEntry.optionalTag(Modid.C.rl("walnut")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/walnut")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("walnut")))
			.add(TagEntry.optionalElement(Util.rl("caupona", "walnut")));
		this.tag(DelightfulItemTags.NUTS_PEANUT)
			.add(TagEntry.optionalTag(Modid.C.rl("peanut")))
			.add(TagEntry.optionalTag(Modid.C.rl("foods/fruit/peanut")))
			.add(TagEntry.optionalTag(Modid.C.rl("crops/peanut")))
			.add(TagEntry.optionalElement(Modid.HH.rl("peanut")))
			.add(TagEntry.optionalElement(Util.rl("sprout", "peanut")));
		this.tag(DelightfulItemTags.NUTS)
			.addTag(DelightfulItemTags.NUTS_ACORN)
			.addTag(DelightfulItemTags.NUTS_WALNUT)
			.addTag(DelightfulItemTags.NUTS_PEANUT)
			.add(TagEntry.optionalElement(Modid.WS.rl("chestnuts")))
			.add(TagEntry.optionalElement(Modid.THI.rl("hazelnut")))
			.add(TagEntry.optionalElement(Util.rl("alexscaves", "pine_nuts")));
		this.tag(DelightfulItemTags.COOKED_NUTS)
			.add(DelightfulItems.ROASTED_ACORN.get())
			.add(TagEntry.optionalElement(Modid.WS.rl("roasted_chestnuts")))
			.add(TagEntry.optionalElement(Modid.SOB.rl("roasted_peanuts")))
			.add(TagEntry.optionalElement(Modid.HH.rl("roasted_peanuts")))
			.add(TagEntry.optionalElement(Modid.VD.rl("roasted_peanut")));
		this.tag(Tags.Items.STRINGS).add(TagEntry.optionalElement(Modid.AN.rl("magebloom_fiber")));
		this.tag(DelightfulItemTags.JAMS_GLOW)
			.add(DelightfulItems.GLOW_JAM_JAR.get())
			.add(TagEntry.optionalTag(Modid.C.rl("jams/glow_berries")))
			.add(TagEntry.optionalTag(Modid.C.rl("jams/glow_berry")))
			.add(TagEntry.optionalElement(BrewinChewinCompat.glowMarmalade))
			.add(TagEntry.optionalElement(Modid.FRD.rl("glowberry_jelly")))
			.add(TagEntry.optionalElement(Modid.HH.rl("glow_berry_jam")));
		this.tag(DelightfulItemTags.JAMS)
			.addTag(DelightfulItemTags.JAMS_GLOW)
			.add(DelightfulItems.JAM_JAR.get())
			.add(DelightfulItems.GLOW_JAM_JAR.get())
			.add(TagEntry.optionalTag(Modid.C.rl("jam")))
			.add(TagEntry.optionalTag(Modid.C.rl("jam_bottles")))
			.add(TagEntry.optionalTag(Modid.SOB.rl("ingredients/preserves")))
			.add(TagEntry.optionalTag(Modid.HH.rl("jelly")))
			.add(TagEntry.optionalTag(Modid.WB.rl("berry_jams")))
			.add(TagEntry.optionalTag(Modid.VD.rl("sweet_jam_bottles")))
			.add(TagEntry.optionalElement(Modid.BC.rl("sweet_berry_jam")))
			.add(TagEntry.optionalElement(Modid.BC.rl("apple_jelly")))
			.add(TagEntry.optionalElement(Modid.AND.rl("source_berry_jam")))
			.add(TagEntry.optionalElement(Modid.AND.rl("activated_mendosteen_jam")))
			.add(TagEntry.optionalElement(Modid.AND.rl("activated_bastion_jam")))
			.add(TagEntry.optionalElement(Modid.AND.rl("neutralized_frostaya_jam")))
			.add(TagEntry.optionalElement(Modid.AND.rl("neutralized_bombegrante_jam"))) // Intentionally misspelled
			.add(TagEntry.optionalElement(Modid.NE.rl("jaboticaba_juice_bottle")))
			.add(TagEntry.optionalElement(Modid.NE.rl("jaboticaba_juice_fire_resistance")))
			.add(TagEntry.optionalElement(Modid.NE.rl("jaboticaba_juice_night_vision")))
			.add(TagEntry.optionalElement(Modid.NE.rl("jaboticaba_juice_saturation")))
			.add(TagEntry.optionalElement(Modid.NE.rl("jaboticaba_juice_wither_cure")))
			.add(TagEntry.optionalElement(Modid.SEED.rl("cherry_jam_jar")))
			.add(TagEntry.optionalElement(Modid.SEED.rl("rosehip_jam_jar")))
			.add(TagEntry.optionalElement(Modid.UA.rl("mulberry_jam_bottle")))
			.add(TagEntry.optionalElement(Modid.WS.rl("pinecone_jam_bottle")))
			.add(TagEntry.optionalElement(Modid.TH.rl("jelly")));
		this.tag(DelightfulItemTags.PEANUT_BUTTER)
			.add(TagEntry.optionalElement(Modid.HH.rl("peanut_butter")))
			.add(TagEntry.optionalElement(Modid.TH.rl("peanut_butter")))
			.add(TagEntry.optionalElement(Modid.CT.rl("peanut_butter")));
		this.tag(DelightfulItemTags.NUT_BUTTER)
			.addTag(DelightfulItemTags.PEANUT_BUTTER)
			.add(DelightfulItems.NUT_BUTTER_BOTTLE.get())
			.add(TagEntry.optionalElement(Modid.THI.rl("hazelbutter")))
			.add(TagEntry.optionalElement(Modid.VD.rl("nut_mash_bottle")));
		this.tag(Util.it("c", "buckets/milk"))
			.add(TagEntry.optionalElement(Modid.AE.rl("skyroot_milk_bucket")))
			.add(TagEntry.optionalElement(Modid.BS.rl("ventium_milk_bucket")))
			.add(TagEntry.optionalElement(Modid.FA.rl("edelwood_milk_bucket")));
		this.tag(DelightfulItemTags.CHEESE_MILD)
			.add(TagEntry.optionalElement(Modid.BC.rl("flaxen_cheese_wedge")))
			.add(TagEntry.optionalElement(Modid.HH.rl("cheddar_cheese_slice")))
			.add(TagEntry.optionalElement(Modid.HH.rl("goat_cheese_slice")))
			.add(TagEntry.optionalElement(Modid.CT.rl("cheese")))
			.add(TagEntry.optionalElement(Modid.TH.rl("cheese_wedge")))
			.add(TagEntry.optionalElement(Modid.CAD.rl("cheese_wheel_slice")))
			.add(TagEntry.optionalElement(Util.rl("ad_astra", "cheese")));
		this.tag(DelightfulItemTags.CHEESE_SPICY).add(TagEntry.optionalElement(Modid.BC.rl("scarlet_cheese_wedge")));
		this.tag(DelightfulItemTags.CHEESE_SWEET)
			.add(TagEntry.optionalElement(Modid.SOB.rl("eumozz_cheese_wedge")))
			.add(TagEntry.optionalElement(Util.rl("farmlife", "tribull_cheese_wedge")));
		this.tag(DelightfulItemTags.CHEESE)
			.addTag(DelightfulItemTags.CHEESE_MILD)
			.addTag(DelightfulItemTags.CHEESE_SPICY)
			.addTag(DelightfulItemTags.CHEESE_SWEET)
			.add(TagEntry.optionalTag(Modid.C.rl("cheeses")))
			.add(TagEntry.optionalTag(Modid.BC.rl("cheese_wedges")))
			.add(TagEntry.optionalTag(Modid.BC.rl("foods/cheese_wedge")));
		this.tag(DelightfulItemTags.TEA_LEAVES_GREEN)
			.add(DelightfulItems.GREEN_TEA_LEAF.get())
			.add(TagEntry.optionalElement(Modid.FR.rl("green_tea_leaves")))
			.add(TagEntry.optionalElement(Modid.TH.rl("tea")))
			.add(TagEntry.optionalElement(Modid.CT.rl("tea_leaves")));
		this.tag(DelightfulItemTags.TEA_LEAVES)
			.addTag(DelightfulItemTags.TEA_LEAVES_GREEN)
			.add(TagEntry.optionalTag(Modid.FR.rl("tea_leaves")));
		this.tag(DelightfulItemTags.RAW_RABBIT).add(Items.RABBIT);
		this.tag(DelightfulItemTags.COOKED_RABBIT).add(Items.COOKED_RABBIT);
		this.tag(DelightfulItemTags.RAW_FISHES_STURGEON).add(TagEntry.optionalElement(Modid.TIDE.rl("sturgeon")));
		this.tag(DelightfulItemTags.RAW_SQUID)
			.add(TagEntry.optionalElement(Modid.MD.rl("squid")))
			.add(TagEntry.optionalElement(Modid.MD.rl("glow_squid")))
			.add(TagEntry.optionalElement(Modid.CD.rl("squid")))
			.add(TagEntry.optionalElement(Modid.CD.rl("glow_squid")));
		this.tag(DelightfulItemTags.RAW_FISHES_SQUID_TENTACLES)
			.add(TagEntry.optionalElement(Modid.MD.rl("tentacles")))
			.add(TagEntry.optionalElement(Modid.CD.rl("raw_calamari")))
			.add(TagEntry.optionalElement(Modid.OD.rl("tentacles")));
		this.tag(DelightfulItemTags.RAW_FISHES_SQUID)
			.addTag(DelightfulItemTags.RAW_FISHES_SQUID_TENTACLES)
			.addTag(DelightfulItemTags.RAW_SQUID);
		this.tag(Util.it("c", "foods/raw_fish"))
			.addTag(DelightfulItemTags.RAW_FISHES_STURGEON)
			.addTag(DelightfulItemTags.RAW_FISHES_SQUID)
			.add(TagEntry.optionalElement(Modid.SF.rl("goliath_grouper")))
			.add(TagEntry.optionalElement(Modid.SF.rl("vampire_payara")))
			.add(TagEntry.optionalElement(Modid.SF.rl("golden_snook")))
			.add(TagEntry.optionalElement(Modid.SF.rl("sabretoothed_tigerfish")))
			.add(TagEntry.optionalElement(Modid.SF.rl("chromatic_arapaima")))
			.add(TagEntry.optionalElement(Modid.SF.rl("cyclops_mahimahi")))
			.add(TagEntry.optionalElement(Modid.SF.rl("storm_tarpon")))
			.add(TagEntry.optionalElement(Modid.SF.rl("blazing_oarfish")))
			.add(TagEntry.optionalElement(Modid.SF.rl("crystalline_snakehead")))
			.add(TagEntry.optionalElement(Modid.SF.rl("demon_gar")))
			.add(TagEntry.optionalElement(Modid.UG.rl("raw_gwibling")))
			.add(TagEntry.optionalElement(Modid.DA.rl("raw_aerglow_fish")))
			.add(TagEntry.optionalElement(Modid.BM.rl("glowfish")))
			.add(TagEntry.optionalElement(Modid.CRIT.rl("koi_fish")))
			.add(TagEntry.optionalElement(Modid.SPWN.rl("tuna_chunk")))
			.add(TagEntry.optionalElement(Modid.SPWN.rl("angler_fish")))
			.add(TagEntry.optionalElement(Util.rl("bettas", "betta_fish")));
		this.tag(DelightfulItemTags.COOKED_FISHES_SQUID)
			.add(TagEntry.optionalElement(Modid.CD.rl("cooked_squid")))
			.add(TagEntry.optionalElement(Modid.CD.rl("cooked_calamari")));
		this.tag(Util.it("c", "foods/cooked_fish"))
			.addTag(DelightfulItemTags.COOKED_FISHES_SQUID)
			.add(TagEntry.optionalTag(Modid.TIDE.rl("cooked_fish")))
			.add(TagEntry.optionalElement(Modid.TIDE.rl("cooked_fish_slice")))
			.add(TagEntry.optionalElement(Modid.UG.rl("cooked_gwibling")))
			.add(TagEntry.optionalElement(Modid.DA.rl("cooked_aerglow_fish")))
			.add(TagEntry.optionalElement(Modid.BM.rl("cooked_glowfish")))
			.add(TagEntry.optionalElement(Modid.SPWN.rl("cooked_tuna_chunk")));
		this.tag(DelightfulItemTags.RAW_VENISON_COMPAT)
			.add(TagEntry.optionalElement(Modid.ENV.rl("venison")))
			.add(TagEntry.optionalElement(Modid.NA.rl("venison")))
			.add(TagEntry.optionalElement(Modid.TF.rl("raw_venison")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("raw_venison")))
			.add(TagEntry.optionalElement(Modid.BS.rl("venison")));
		this.tag(DelightfulItemTags.RAW_VENISON_CHOP_COMPAT)
			.add(TagEntry.optionalElement(Modid.AD.rl("venison_shanks")))
			.add(TagEntry.optionalElement(Modid.TFD.rl("raw_venison_rib")));
		this.tag(DelightfulItemTags.RAW_VENISON)
			.add(DelightfulItems.VENISON_CHOPS.get())
			.addTag(DelightfulItemTags.RAW_VENISON_CHOP_COMPAT)
			.addTag(DelightfulItemTags.RAW_VENISON_COMPAT);
		this.tag(DelightfulItemTags.COOKED_VENISON_COMPAT)
			.add(TagEntry.optionalElement(Modid.ENV.rl("cooked_venison")))
			.add(TagEntry.optionalElement(Modid.NA.rl("cooked_venison")))
			.add(TagEntry.optionalElement(Modid.TF.rl("cooked_venison")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("cooked_venison")))
			.add(TagEntry.optionalElement(Modid.BS.rl("cooked_venison")));
		this.tag(DelightfulItemTags.COOKED_VENISON_CHOP_COMPAT)
			.add(TagEntry.optionalElement(Modid.AD.rl("cooked_venison_shanks")))
			.add(TagEntry.optionalElement(Modid.TFD.rl("cooked_venison_rib")));
		this.tag(DelightfulItemTags.COOKED_VENISON)
			.add(DelightfulItems.COOKED_VENISON_CHOPS.get())
			.addTag(DelightfulItemTags.COOKED_VENISON_CHOP_COMPAT)
			.addTag(DelightfulItemTags.COOKED_VENISON_COMPAT);
		this.tag(DelightfulItemTags.RAW_GOAT)
			.add(DelightfulItems.RAW_GOAT.get())
			.add(TagEntry.optionalElement(Modid.FUNC.rl("chevon")))
			.add(TagEntry.optionalElement(Modid.EXC.rl("chevon_chop")));
		this.tag(DelightfulItemTags.COOKED_GOAT)
			.add(DelightfulItems.COOKED_GOAT.get())
			.add(TagEntry.optionalElement(Modid.FUNC.rl("cooked_chevon")))
			.add(TagEntry.optionalElement(Modid.EXC.rl("cooked_chevon_chop")));
		this.tag(DelightfulItemTags.RAW_DUCK).add(TagEntry.optionalElement(Modid.NA.rl("duck")));
		this.tag(DelightfulItemTags.COOKED_DUCK).add(TagEntry.optionalElement(Modid.NA.rl("cooked_duck")));
		this.tag(DelightfulItemTags.FOODS_MEAT_RAW)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/raw_meat")))
			.addTag(Util.it("c", "foods/raw_fish"))
			.addTag(Util.it("c", "foods/raw_chicken"))
			.addTag(Util.it("c", "foods/raw_beef"))
			.addTag(Util.it("c", "foods/raw_pork"))
			.addTag(Util.it("c", "foods/raw_mutton"))
			.addTag(DelightfulItemTags.RAW_RABBIT)
			.addTag(DelightfulItemTags.RAW_VENISON)
			.addTag(DelightfulItemTags.RAW_CRAB)
			.addTag(DelightfulItemTags.RAW_GOAT)
			.add(TagEntry.optionalTag(Modid.C.rl("raw_duck")))
			.add(TagEntry.optionalTag(Modid.C.rl("raw_turkey")))
			.add(TagEntry.optionalElement(Modid.NA.rl("bushmeat")))
			.add(TagEntry.optionalElement(Modid.AND.rl("wilden_meat")))
			.add(TagEntry.optionalElement(Modid.AND.rl("wilden_meat_slice")))
			.add(TagEntry.optionalElement(Modid.AND.rl("chimera_meat")))
			.add(TagEntry.optionalElement(Modid.AND.rl("chimera_meat_slice")))
			.add(TagEntry.optionalElement(Modid.CAD.rl("raw_donkey_meat")))
			.add(TagEntry.optionalElement(Modid.UG.rl("raw_dweller_meat")))
			.add(TagEntry.optionalElement(Modid.UG.rl("raw_gloomper_leg")))
			.add(TagEntry.optionalElement(Modid.EP.rl("behemoth_meat")))
			.add(TagEntry.optionalElement(Modid.FUNC.rl("frog_leg")))
			.add(TagEntry.optionalElement(Util.rl("frog_legs", "frog_legs")));
		this.tag(DelightfulItemTags.FOODS_MEAT_COOKED)
			.add(TagEntry.optionalTag(Modid.C.rl("foods/cooked_meat")))
			.addTag(Util.it("c", "foods/cooked_fish"))
			.addTag(Util.it("c", "foods/cooked_chicken"))
			.addTag(Util.it("c", "foods/cooked_beef"))
			.addTag(Util.it("c", "foods/cooked_pork"))
			.addTag(Util.it("c", "foods/cooked_mutton"))
			.addTag(DelightfulItemTags.COOKED_RABBIT)
			.addTag(DelightfulItemTags.COOKED_VENISON)
			.addTag(DelightfulItemTags.COOKED_CRAB)
			.addTag(DelightfulItemTags.COOKED_GOAT)
			.add(TagEntry.optionalTag(Modid.C.rl("cooked_duck")))
			.add(TagEntry.optionalTag(Modid.C.rl("cooked_turkey")))
			.add(TagEntry.optionalElement(Modid.NA.rl("cooked_bushmeat")))
			.add(TagEntry.optionalElement(Modid.AND.rl("grilled_wilden_meat")))
			.add(TagEntry.optionalElement(Modid.AND.rl("grilled_wilden_meat_slice")))
			.add(TagEntry.optionalElement(Modid.AND.rl("grilled_chimera_meat")))
			.add(TagEntry.optionalElement(Modid.AND.rl("grilled_chimera_meat_slice")))
			.add(TagEntry.optionalElement(Modid.CAD.rl("cooked_donkey_meat")))
			.add(TagEntry.optionalElement(Modid.UG.rl("dweller_steak")))
			.add(TagEntry.optionalElement(Modid.UG.rl("gloomper_leg")))
			.add(TagEntry.optionalElement(Modid.EP.rl("behemoth_steak")))
			.add(TagEntry.optionalElement(Modid.FUNC.rl("cooked_frog_leg")))
			.add(TagEntry.optionalElement(Util.rl("frog_legs", "cooked_frog_legs")));
		this.tag(DelightfulItemTags.FOODS_MEAT)
			.addTag(DelightfulItemTags.FOODS_MEAT_RAW)
			.addTag(DelightfulItemTags.FOODS_MEAT_COOKED)
			.addTag(DelightfulItemTags.COOKED_CRAB_MEAT);
		this.tag(DelightfulItemTags.CATTAIL)
			.add(TagEntry.optionalElement(Modid.BOP.rl("cattail")))
			.add(TagEntry.optionalElement(Util.rl("sprout", "cattail")))
			.add(TagEntry.optionalElement(Modid.BM.rl("cattail")));
		this.tag(DelightfulItemTags.GEMS_ROSE_QUARTZ)
			.add(TagEntry.optionalElement(Modid.BOP.rl("rose_quartz_chunk")))
			.add(TagEntry.optionalElement(Modid.CRE.rl("rose_quartz")));
		this.tag(DelightfulItemTags.GEMS_ZANITE).add(TagEntry.optionalElement(Modid.AE.rl("zanite_gemstone")));
		this.tag(DelightfulItemTags.CHOCOLATE)
			.add(TagEntry.optionalTag(Modid.C.rl("chocolates")))
			.add(TagEntry.optionalTag(Modid.C.rl("bars/chocolate")))
			.add(TagEntry.optionalTag(Modid.C.rl("chocolatebar")))
			.add(TagEntry.optionalTag(Modid.SUP.rl("chocolate_bars")))
			.add(TagEntry.optionalElement(Modid.N.rl("chocolate_bar")))
			.add(TagEntry.optionalElement(Modid.CRE.rl("bar_of_chocolate")))
			.add(TagEntry.optionalElement(Modid.HH.rl("chocolate_bar")));
		this.tag(DelightfulItemTags.CARAMEL).add(TagEntry.optionalElement(Modid.HH.rl("caramel")));
		this.tag(DelightfulItemTags.SEEDS_SALMONBERRY).add(DelightfulItems.SALMONBERRY_PIPS.get());
		this.tag(DelightfulItemTags.SEEDS_CANTALOUPE).add(DelightfulItems.CANTALOUPE_SEEDS.get());
		this.tag(Util.it("c", "seeds"))
			.addTag(DelightfulItemTags.SEEDS_SALMONBERRY)
			.addTag(DelightfulItemTags.SEEDS_CANTALOUPE)
			.add(TagEntry.optionalElement(Modid.FR.rl("tea_seeds")));
		this.tag(DelightfulItemTags.TORTILLA).add(TagEntry.optionalElement(Modid.CD.rl("tortilla")));
		this.tag(Tags.Items.SEEDS)
			.add(TagEntry.optionalElement(Modid.VD.rl("oat_seeds")))
			.add(TagEntry.optionalElement(Modid.VD.rl("ghost_pepper_seeds")))
			.add(TagEntry.optionalElement(Modid.VD.rl("cucumber_seeds")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("lemon_seeds")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("hamimelon_seeds")));
		this.tag(DelightfulItemTags.BONES)
			.add(TagEntry.optionalElement(Modid.DD.rl("sculk_bone")))
			.add(TagEntry.optionalElement(Modid.TIDE.rl("fish_bone")))
			.add(TagEntry.optionalElement(Modid.NDU.rl("bonefish")))
			.add(TagEntry.optionalElement(Modid.UA.rl("thrasher_tooth")))
			.add(TagEntry.optionalElement(Modid.SM.rl("piranha_tooth")))
			.add(TagEntry.optionalElement(Util.rl("alexscaves", "heavy_bone")));
		this.tag(DelightfulItemTags.SYRUP_BOTTLE)
			.add(TagEntry.optionalTag(Modid.RUST.rl("syrup")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("syrup_bottle")))
			.add(TagEntry.optionalElement(Modid.HH.rl("syrup_bottle")))
			.add(TagEntry.optionalElement(Modid.TH.rl("syrup_bottle")))
			.add(TagEntry.optionalElement(Modid.FORA.rl("birch_syrup_bottle")));
		this.tag(DelightfulItemTags.SYRUP)
			.addTag(DelightfulItemTags.SYRUP_BOTTLE)
			.add(TagEntry.optionalElement(Modid.TH.rl("syrup_bucket")));
		this.tag(DelightfulItemTags.COOKIES_SOURCE_BERRY)
			.add(DelightfulItems.SOURCE_BERRY_COOKIE.get())
			.add(TagEntry.optionalElement(Modid.AND.rl("source_berry_cookie")));
		this.tag(DelightfulItemTags.COOKIES)
			.addTag(DelightfulItemTags.COOKIES_SOURCE_BERRY)
			.add(Items.COOKIE)
			.add(ModItems.HONEY_COOKIE.get())
			.add(ModItems.SWEET_BERRY_COOKIE.get())
			.add(DelightfulItems.GLOW_JAM_COOKIE.get())
			.add(TagEntry.optionalElement(Modid.FR.rl("green_tea_cookie")))
			.add(TagEntry.optionalElement(Modid.AD.rl("mulberry_cookie")))
			.add(TagEntry.optionalElement(Modid.AD.rl("maple_cookie")))
			.add(TagEntry.optionalElement(Modid.AD.rl("cherry_cookie")))
			.add(TagEntry.optionalElement(Modid.MD.rl("bat_cookie")))
			.add(TagEntry.optionalElement(Modid.VD.rl("oatmeal_cookie")))
			.add(TagEntry.optionalElement(Modid.HH.rl("peanut_butter_cookie")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("persimmon_cookie")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("lemon_cookie")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("cranberry_cookie")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("bayberry_cookie")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_flesh")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_spidereye")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_slimeapple")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_slime")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_cobweb")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_ghast_tear")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_soul_berry")))
			.add(TagEntry.optionalElement(Modid.FRIGHT.rl("cookie_wither_berry")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("ether_bulb_cookie")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("nightshade_berry_cookie")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("chorus_cookie")))
			.add(TagEntry.optionalElement(Modid.END.rl("chorus_cookie")))
			.add(TagEntry.optionalElement(Modid.ENDR.rl("uncanny_cookie")))
			.add(TagEntry.optionalElement(Modid.SEED.rl("rose_cookie")))
			.add(TagEntry.optionalElement(Modid.SS.rl("gingerbread_cookie")))
			.add(TagEntry.optionalElement(Modid.WS.rl("gingerbread_cookie")))
			.add(TagEntry.optionalElement(Modid.FORA.rl("acorn_cookie")))
			.add(TagEntry.optionalElement(Modid.FORA.rl("rose_cookie")))
			.add(TagEntry.optionalElement(Util.rl("sunflowerdelight", "shortbread_cookie")))
			.add(TagEntry.optionalElement(Util.rl("vampiresdelight", "orchid_cookie")))
			.add(TagEntry.optionalElement(Util.rl("ramadandelight", "date_stuffed_cookie")));
		this.tag(DelightfulItemTags.ICE_CUBES)
			.add(TagEntry.optionalElement(Modid.WS.rl("icicles")))
			.add(TagEntry.optionalElement(Modid.FORA.rl("crushed_ice")));
		this.tag(DelightfulItemTags.ROPES)
			.add(ModItems.ROPE.get())
			.add(TagEntry.optionalElement(Modid.SUP.rl("rope")))
			.add(TagEntry.optionalElement(Modid.AA.rl("rope")));
		this.tag(DelightfulItemTags.FEATHERS).add(TagEntry.optionalElement(Modid.ECO.rl("penguin_feather")));
		this.tag(DelightfulItemTags.SNAIL_SHELLS)
			.add(TagEntry.optionalElement(Modid.NA.rl("snail_shell")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("snail_shell_piece")));
		this.tag(DelightfulItemTags.MARSHMALLOW)
			.add(TagEntry.optionalElement(Util.rl("create_confectionery", "marshmallow")));
		this.tag(DelightfulItemTags.JUICES_MELON)
			.add(ModItems.MELON_JUICE.get())
			.add(TagEntry.optionalElement(Modid.FR.rl("strong_melon_juice")));
		this.tag(DelightfulItemTags.JUICES_PRICKLY_PEAR)
			.add(DelightfulItems.PRICKLY_PEAR_JUICE.get())
			.add(DelightfulItems.LONG_PRICKLY_PEAR_JUICE.get())
			.add(TagEntry.optionalElement(Modid.SOB.rl("cactus_juice")));
		this.tag(DelightfulItemTags.JUICES_ORANGE).add(TagEntry.optionalElement(Modid.SOB.rl("orange_juice")));
		this.tag(Modid.C.it("juices/orange_juice")).addTag(DelightfulItemTags.JUICES_ORANGE);
		this.tag(DelightfulItemTags.JUICES_LEMON).add(TagEntry.optionalElement(Modid.FRD.rl("lemon_juice")));
		this.tag(Modid.C.it("juices/lemon_juice")).addTag(DelightfulItemTags.JUICES_LEMON);
		this.tag(DelightfulItemTags.JUICES_CITRUS)
			.addTag(DelightfulItemTags.JUICES_ORANGE)
			.addTag(DelightfulItemTags.JUICES_LEMON)
			.add(TagEntry.optionalTag(Modid.C.rl("juices/lime")))
			.add(TagEntry.optionalTag(Modid.C.rl("juices/lime_juice")));
		this.tag(Modid.C.it("juices/citrus_juice")).addTag(DelightfulItemTags.JUICES_CITRUS);
		this.tag(DelightfulItemTags.JUICES)
			.addTag(DelightfulItemTags.JUICES_MELON)
			.addTag(DelightfulItemTags.JUICES_PRICKLY_PEAR)
			.addTag(DelightfulItemTags.JUICES_CITRUS)
			.add(TagEntry.optionalElement(Modid.FRD.rl("hamimelon_juice")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("pear_juice")))
			.add(TagEntry.optionalElement(Modid.FRD.rl("kiwi_juice")))
			.add(TagEntry.optionalElement(Modid.HH.rl("blueberry_juice")))
			.add(TagEntry.optionalElement(Modid.HH.rl("cherry_juice")))
			.add(TagEntry.optionalElement(Modid.HH.rl("raspberry_juice")))
			.add(TagEntry.optionalElement(Modid.HH.rl("red_grape_juice")))
			.add(TagEntry.optionalElement(Modid.HH.rl("green_grape_juice")))
			.add(TagEntry.optionalElement(Modid.VEG.rl("carrot_juice")))
			.add(TagEntry.optionalElement(Modid.VEG.rl("dandelion_juice")))
			.add(TagEntry.optionalElement(Modid.VEG.rl("turnip_water")))
			.add(TagEntry.optionalElement(Modid.WSD.rl("wild_berry_juice")))
			.add(TagEntry.optionalElement(Modid.AD.rl("pickerelweed_juice")));
		this.tag(DelightfulItemTags.DRINKS_TEQUILA)
			.add(TagEntry.optionalElement(Modid.CTD.rl("tequila")))
			.add(TagEntry.optionalElement(Modid.SOB.rl("tequila")))
			.add(TagEntry.optionalElement(Modid.DOLT.rl("tequila")));
		this.tag(ModTags.Items.DRINKS)
			.addTag(DelightfulItemTags.DRINKS_TEQUILA)
			.addTag(DelightfulItemTags.JUICES)
			.add(DelightfulItems.ENDER_NECTAR.get())
			.add(DelightfulItems.MATCHA_LATTE.get())
			.add(DelightfulItems.BERRY_MATCHA_LATTE.get())
			.add(DelightfulItems.AZALEA_TEA.get())
			.add(DelightfulItems.LAVENDER_TEA.get())
			.addOptionalTag(BrewinChewinCompat.FERMENTED_DRINKS)
			.add(TagEntry.optionalElement(Modid.FR.rl("green_tea")))
			.add(TagEntry.optionalElement(Modid.FR.rl("yellow_tea")))
			.add(TagEntry.optionalElement(Modid.FR.rl("black_tea")))
			.add(TagEntry.optionalElement(Modid.FR.rl("rose_hip_tea")))
			.add(TagEntry.optionalElement(Modid.FR.rl("dandelion_tea")))
			.add(TagEntry.optionalElement(Modid.FR.rl("purulent_tea")))
			.add(TagEntry.optionalElement(Modid.FR.rl("gamblers_tea")))
			.add(TagEntry.optionalElement(Modid.WS.rl("lavender_tea")))
			.add(TagEntry.optionalElement(Modid.WS.rl("ginger_tea")))
			.add(TagEntry.optionalElement(Modid.SS.rl("eggnog")));
		this.tag(DelightfulItemTags.DRINKS).addTag(ModTags.Items.DRINKS);

		// Collector's Reap
		this.tag(Modid.CR.it("gummies"))
			.add(DelightfulItems.SALMONBERRY_GUMMY.get())
			.add(DelightfulItems.MATCHA_GUMMY.get())
			.add(DelightfulItems.CANTALOUPE_GUMMY.get())
			.add(DelightfulItems.SOURCE_BERRY_GUMMY.get())
			.add(TagEntry.optionalElement(Modid.EXQ.rl("chorus_gummy")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("ether_bulb_gummy")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("nightshade_berry_gummy")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("warzipan_gummy")));

		// Brewin and Chewin
		this.tag(BrewinChewinCompat.FERMENTED_DRINKS)
			.addTag(DelightfulItemTags.AGED_ROES)
			.add(DelightfulItems.ENDER_NECTAR.get());
		this.tag(BrewinChewinCompat.PIZZA_TOPPINGS).addTag(DelightfulItemTags.PATTIES);

		// Nether's Delight
		this.tag(Modid.ND.it("meal_item"))
			.add(DelightfulItems.STUFFED_CANTALOUPE.get())
			.add(TagEntry.optionalElement(Modid.MD.rl("bowl_of_stuffed_squid")));

		// My Nether's Delight
		this.tag(Modid.MND.it("curry_meats"))
			.addTag(DelightfulItemTags.RAW_VENISON)
			.addTag(DelightfulItemTags.RAW_GOAT);

		// Cosmopolitan
		this.tag(Modid.COS.it("tracer_sources"))
			.add(TagEntry.optionalElement(Modid.BG.rl("glowgurt")));

		// Salt
		this.tag(Modid.S.it("can_be_salted"))
			.addTag(Util.it("c", "foods/cooked_egg"))
			.addTag(DelightfulItemTags.CHEESE)
			.addTag(DelightfulItemTags.COOKED_CRAB)
			.addTag(DelightfulItemTags.COOKED_GOAT)
			.addTag(DelightfulItemTags.COOKED_NUTS)
			.add(DelightfulItems.SINIGANG.get())
			.add(DelightfulItems.SINIGANG_CUP.get())
			.add(DelightfulItems.VENISON_STEW.get())
			.add(DelightfulItems.VENISON_STEW_CUP.get())
			.add(DelightfulItems.CACTUS_SOUP.get())
			.add(DelightfulItems.CACTUS_SOUP_CUP.get())
			.add(DelightfulItems.CACTUS_CHILI.get())
			.add(DelightfulItems.COCONUT_CURRY.get())
			.add(DelightfulItems.CACTUS_STEAK.get())
			.add(DelightfulItems.CHUNKWICH.get())
			.add(DelightfulItems.CRAB_RANGOON.get())
			.add(DelightfulItems.STUFFED_CANTALOUPE.get());

		// Supplementaries
		this.tag(Modid.SUP.it("cookies"))
			.addTag(DelightfulItemTags.COOKIES)
			.add(TagEntry.optionalElement(Modid.CD.rl("tortilla_chips")))
			.add(TagEntry.optionalElement(Modid.CORN.rl("tortilla_chip")));
		this.tag(Modid.SUP.it("pancake_syrup")).addTag(DelightfulItemTags.SYRUP_BOTTLE);

		// Forbidden and Arcanus
		this.addSelf(DelightfulItemTags.DRACO_ARCANUS_STAFF);
		this.addSelf(DelightfulItemTags.DRAGON_SCALE);

		// Deeper and Darker
		this.addSelf(DelightfulItemTags.REINFORCED_ECHO_SHARD);
		this.addSelf(DelightfulItemTags.RESONARIUM);
		this.addSelf(DelightfulItemTags.RESONARIUM_PLATE);

		// Seeds
		this.addSelf(DelightfulItemTags.SHARP_LEAF);

		// Nether's Exoticism
		this.addSelf(DelightfulItemTags.KIWANO_PEEL);
		this.tag(DelightfulItemTags.FRUITS_CITRON).add(TagEntry.optionalElement(Modid.NE.rl("bouddha_s_hand")));
		this.tag(DelightfulItemTags.FRUITS_JABUTICABA).add(TagEntry.optionalElement(Modid.NE.rl("jaboticaba")));
		this.tag(DelightfulItemTags.FRUITS_PITAYA).add(TagEntry.optionalElement(Modid.NE.rl("pitaya")));
		this.tag(DelightfulItemTags.FRUITS_RAMBUTAN).add(TagEntry.optionalElement(Modid.NE.rl("ramboutan")));
		this.tag(DelightfulItemTags.FRUITS_KIWANO).add(TagEntry.optionalElement(Modid.NE.rl("kiwano")));

		// Create
		this.tag(CompatibilityTags.CREATE_UPRIGHT_ON_BELT)
			.addTag(DelightfulItemTags.DRINKS)
			.addTag(DelightfulItemTags.JUICES)
			.addTag(DelightfulItemTags.JAMS)
			.addTag(DelightfulItemTags.NUT_BUTTER)
			.addTag(DelightfulItemTags.AGED_ROES)
			.add(DelightfulItems.ANIMAL_OIL_BOTTLE.get())
			.add(DelightfulItems.SALMONBERRY_PIE.get())
			.add(DelightfulItems.BAKLAVA.get());
		this.addSelf(DelightfulItemTags.POLISHED_ROSE_QUARTZ);
		this.addSelf(DelightfulItemTags.ZINC_HANDLE);
		this.addSelf(DelightfulItemTags.HEAP_EXPERIENCE);

		// Serene Seasons
		this.tag(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS)
			.addTag(DelightfulItemTags.SEEDS_SALMONBERRY)
			.addTag(DelightfulItemTags.SEEDS_CANTALOUPE);

		// Spirit
		this.tag(DelightfulItemTags.SOUL_STEEL_INGOT).add(TagEntry.optionalElement(Modid.SP.rl("soul_steel_ingot")));
		this.tag(DelightfulItemTags.SOUL_STEEL_MAINHAND).add(Knives.SOUL_STEEL.get());

		// Unusual End
		this.tag(DelightfulItemTags.INGOTS_PEARLESCENT).add(TagEntry.optionalElement(Util.rl("unusualend", "pearlescent_ingot")));

		// Botania
		this.addSelf(DelightfulItemTags.LIVINGWOOD_TWIG);
		this.addSelf(DelightfulItemTags.DREAMWOOD_TWIG);
		this.tag(DelightfulItemTags.MANA_ITEMS)
			.add(Knives.MANASTEEL.get())
			.add(Knives.ELEMENTIUM.get())
			.add(Knives.TERRA.get());
		this.tag(DelightfulItemTags.ingot("alfsteel")).add(TagEntry.optionalElement(Modid.MB.rl("alfsteel_ingot")));

		// Additional Additions
		this.tag(DelightfulItemTags.ROSE_GOLD_INGOT).add(TagEntry.optionalElement(Modid.AA.rl("rose_gold_ingot")));
		this.addSelf(DelightfulItemTags.GOLD_RING);
		this.addSelf(Modid.AA.it("gilded_netherite_upgrade"));

		// Enderite
		this.addSelf(Modid.LE.it("enderite_upgrade_smithing_template"));

		// Nourished Nether
		this.tag(DelightfulItemTags.ingot("necronium")).add(TagEntry.optionalElement(Util.rl("nourished_nether", "necronium_ingot")));
		this.tag(Util.it("nourished_nether", "necronium_tools")).add(Knives.NECRONIUM.get());

		// Undergarden
		this.tag(Modid.UG.it("cloggrum_items")).add(Knives.CLOGGRUM.get());
		this.tag(Modid.UG.it("froststeel_items")).add(Knives.FROSTSTEEL.get());
		this.tag(Modid.UG.it("utherium_items")).add(Knives.UTHERIUM.get());
		this.addSelf(Modid.UG.it("forgotten_upgrade_smithing_template"));

		// Aether
		this.addSelf(DelightfulItemTags.ENCHANTED_GRAVITITE);
		this.addSelf(DelightfulItemTags.HOLYSTONE);

		// Aether Redux
		this.tag(Modid.AER.it("veridium_advancement_infusable")).add(Knives.VERIDIUM.get());
		this.tag(Modid.AER.it("infused_veridium_items")).add(Knives.INFUSED_VERIDIUM.get());
		this.tag(DelightfulItemTags.INGOTS_VERIDIUM).add(TagEntry.optionalElement(Modid.AER.rl("veridium_ingot")));
		this.tag(DelightfulItemTags.INGOTS_GRAVITITE).add(TagEntry.optionalElement(Modid.AER.rl("gravitite_ingot")));

		// Deep Aether
		this.tag(DelightfulItemTags.GEMS_SKYJADE).add(TagEntry.optionalElement(Modid.DA.rl("skyjade")));
		this.tag(DelightfulItemTags.SKYJADE_REPAIRING).addTag(DelightfulItemTags.GEMS_SKYJADE);
		this.tag(DelightfulItemTags.INGOTS_STRATUS).add(TagEntry.optionalElement(Modid.DA.rl("stratus_ingot")));
		this.tag(DelightfulItemTags.STRATUS_REPAIRING).addTag(DelightfulItemTags.INGOTS_STRATUS);
		this.addSelf(DelightfulItemTags.STRATUS_UPGRADE);

		// Ancient Aether
		this.addSelf(Modid.AAE.it("valkyrum"));

		// Aether: Lost Content Addon
		this.tag(Util.it("lost_aether_content", "phoenix_tools")).add(Knives.PHOENIX.get());

		// AE2
		this.addSelf(DelightfulItemTags.FLUIX_BLOCK);
		this.addSelf(Modid.AE2.it("fluix_upgrade_smithing_template"));
		this.tag(Modid.D.it("quartz_knife"))
			.add(Knives.NETHER_QUARTZ.get())
			.add(Knives.CERTUS_QUARTZ.get());

		// Neapolitan
		this.tag(Modid.N.it("ice_cream"))
			.add(DelightfulItems.MATCHA_ICE_CREAM.get())
			.add(DelightfulItems.SALMONBERRY_ICE_CREAM.get())
			.add(DelightfulItems.SOURCE_BERRY_ICE_CREAM.get());

		// Ars Nouveau
		this.tag(Modid.AN.it("magic_food"))
			.addTag(DelightfulItemTags.COOKIES_SOURCE_BERRY)
			.add(DelightfulItems.SOURCE_BERRY_PIE_SLICE.get())
			.add(DelightfulItems.SOURCE_BERRY_GUMMY.get())
			.add(DelightfulItems.SOURCE_BERRY_ICE_CREAM.get())
			.add(DelightfulItems.SOURCE_BERRY_MILKSHAKE.get())
			.add(TagEntry.optionalElement(Modid.COS.rl("source_berry_ice_cream")))
			.add(TagEntry.optionalElement(Modid.COS.rl("source_berry_milkshake")));

		// Sully's Mod
		this.tag(Modid.SM.it("tortoise_food"))
			.addTag(Util.it("c", "foods/berry"))
			.addTag(DelightfulItemTags.CROPS_CACTUS)
			.addTag(DelightfulItemTags.FRUITS_CANTALOUPE)
			.add(Items.BAMBOO)
			.add(ModItems.PUMPKIN_SLICE.get())
			.add(TagEntry.optionalElement(Modid.FRD.rl("hamimelon_slice")))
			.add(TagEntry.optionalElement(Modid.UGD.rl("gloomgourd_slice")));

		// Let Fish Love
		this.tag(DelightfulItemTags.FISH_FOOD_SALMON).add(DelightfulItems.SALMONBERRIES.get());
		this.tag(DelightfulItemTags.FISH_FOOD_STURGEON)
			.add(TagEntry.optionalElement(Modid.TIDE.rl("incandescent_larva")))
			.add(TagEntry.optionalElement(Modid.CR.rl("tiger_prawn")));

		// Diet
		this.tag(DelightfulItemTags.SPECIAL_FOOD)
			.addTag(ModTags.Items.PIES)
			.add(DelightfulItems.BAKLAVA.get());
	}

	@Override
	public @NotNull String getName() {
		return Delightful.MODID;
	}

	private void addSelf(TagKey<Item> item) {
		this.tag(item).add(TagEntry.optionalElement(item.location()));
	}
}
