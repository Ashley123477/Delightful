package net.brnbrd.delightful.data.tags;

import net.brnbrd.delightful.Delightful;
import net.minecraft.core.registries.Registries;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

public class DelightfulItemTags {
	// Delightful
	public static final TagKey<Item> ROASTED_MARSHMALLOWS = d("roasted_marshmallows");
	public static final TagKey<Item> HOT_SPICES = d("hot_spices");
	public static final TagKey<Item> PATTIES = d("patties");
	public static final TagKey<Item> VEGETARIAN_PATTIES = d("patties/vegetarian");
	public static final TagKey<Item> AGED_ROES = d("aged_roes");
	public static final TagKey<Item> FIRE_KNIVES = d("fire_knives");
	public static final TagKey<Item> ROTTEN = d("rotten");
	public static final TagKey<Item> SPITE = d("spite");
	public static final TagKey<Item> RAW_VENISON_COMPAT = d("raw_venison_compat");
	public static final TagKey<Item> RAW_VENISON_CHOP_COMPAT = d("raw_venison_chop_compat");
	public static final TagKey<Item> COOKED_VENISON_COMPAT = d("cooked_venison_compat");
	public static final TagKey<Item> COOKED_VENISON_CHOP_COMPAT = d("cooked_venison_chop_compat");
	public static final TagKey<Item> COMPAT_PIES = d("compat_pies");

	// Minecraft
	public static final TagKey<Item> FLOWERS_AZALEA = Modid.MC.it("flowers/azalea");
	public static final TagKey<Item> FLOWERS_LAVENDER = Modid.MC.it("flowers/lavender");

	// Farmers Delight
	public static final TagKey<Item> STONE_CABINETS = Modid.FD.it("cabinets/stone");

	// Fruits
	public static final TagKey<Item> FRUITS = common("foods/fruit");
	public static final TagKey<Item> FRUITS_CITRUS = common("foods/fruit/citrus");
	public static final TagKey<Item> FRUITS_LIME = common("foods/fruit/lime");
	public static final TagKey<Item> FRUITS_POMEGRANATE = common("foods/fruit/pomegranate");
	public static final TagKey<Item> FRUITS_LUCUMA = common("foods/fruit/lucuma");
	public static final TagKey<Item> FRUITS_APPLE = common("foods/fruit/apple");
	public static final TagKey<Item> FRUITS_KIWI = common("foods/fruit/kiwi");
	public static final TagKey<Item> FRUITS_DRAGON_FRUIT = common("foods/fruit/dragon_fruit");
	public static final TagKey<Item> FRUITS_MELON = common("foods/fruit/melon");
	public static final TagKey<Item> FRUITS_CANTALOUPE = common("foods/fruit/cantaloupe");
	public static final TagKey<Item> FRUITS_CHORUS = common("foods/fruit/chorus");
	public static final TagKey<Item> FRUITS_SWEET_BERRIES = common("foods/fruit/sweet_berries");
	public static final TagKey<Item> FRUITS_GLOW_BERRIES = common("foods/fruit/glow_berries");
	public static final TagKey<Item> FRUITS_SALMONBERRIES = common("foods/fruit/salmonberries");
	public static final TagKey<Item> FRUITS_TORCHBERRIES = common("foods/fruit/torchberries");
	public static final TagKey<Item> FRUITS_SOURCEBERRY = common("foods/fruit/sourceberry");
	public static final TagKey<Item> FRUITS_ELDERBERRY = common("foods/fruit/elderberry");
	public static final TagKey<Item> FRUITS_GEARO_BERRY = common("foods/fruit/gearo_berry");
	public static final TagKey<Item> FRUITS_REDCURRANT = common("foods/fruit/redcurrant");
	public static final TagKey<Item> FRUITS_CURRANT = common("foods/fruit/currant");
	public static final TagKey<Item> FRUITS_WHITECURRANT = common("foods/fruit/whitecurrant");
	public static final TagKey<Item> FRUITS_BLUEBERRIES = common("foods/fruit/blueberries");
	public static final TagKey<Item> FRUITS_RASPBERRIES = common("foods/fruit/raspberries");
	public static final TagKey<Item> FRUITS_BLACKBERRIES = common("foods/fruit/blackberries");
	public static final TagKey<Item> FRUITS_CRANBERRIES = common("foods/fruit/cranberries");
	public static final TagKey<Item> FRUITS_WILD_BERRIES = common("foods/fruit/wild_berries");
	public static final TagKey<Item> FRUITS_GREEN_APPLE = common("foods/fruit/green_apple");
	public static final TagKey<Item> FRUITS_YUCCA = common("foods/fruit/yucca");
	public static final TagKey<Item> FRUITS_BAOBAB = common("foods/fruit/baobab");
	public static final TagKey<Item> FRUITS_ORANGE = common("foods/fruit/orange");
	public static final TagKey<Item> FRUITS_BLOOD_ORANGE = common("foods/fruit/blood_orange");
	public static final TagKey<Item> FRUITS_MANDARIN = common("foods/fruit/mandarin");
	public static final TagKey<Item> FRUITS_PLUM = common("foods/fruit/plum");
	public static final TagKey<Item> FRUITS_CHERRY = common("foods/fruit/cherry");
	public static final TagKey<Item> FRUITS_CITRON = common("foods/fruit/citron");
	public static final TagKey<Item> FRUITS_PITAYA = common("foods/fruit/pitaya");
	public static final TagKey<Item> FRUITS_RAMBUTAN = common("foods/fruit/rambutan");
	public static final TagKey<Item> FRUITS_JABUTICABA = common("foods/fruit/jabuticaba");
	public static final TagKey<Item> FRUITS_KIWANO = common("foods/fruit/kiwano");
	public static final TagKey<Item> FRUITS_PRICKLY_PEAR = common("foods/fruit/prickly_pear");

	// Crops
	public static final TagKey<Item> CROPS_ACORN = common("crops/acorn");
	public static final TagKey<Item> CROPS_CACTUS = common("crops/cactus");
	public static final TagKey<Item> CROPS_CORN = common("crops/corn");
	public static final TagKey<Item> CROPS_GINGER = common("crops/ginger");

	// Salad Ingredients
	public static final TagKey<Item> SALAD_INGREDIENTS_CLOVER = common("salad_ingredients/clover");

	// Vegetables
	public static final TagKey<Item> VEGETABLES_SPICY = common("vegetables/spicy");
	public static final TagKey<Item> VEGETABLES_CUCUMBER = common("vegetables/cucumber");

	// Forge
	public static final TagKey<Item> STORAGE_BLOCKS_SALMONBERRIES = common("storage_blocks/salmonberries");
	public static final TagKey<Item> STORAGE_BLOCKS_ACORN = common("storage_blocks/acorn");
	public static final TagKey<Item> STORAGE_BLOCKS_BLUEBERRIES = common("storage_blocks/blueberries");
	public static final TagKey<Item> STORAGE_BLOCKS_MENDOSTEEN = common("storage_blocks/mendosteen");
	public static final TagKey<Item> STORAGE_BLOCKS_BASTION_FRUIT = common("storage_blocks/bastion_fruit");
	public static final TagKey<Item> STORAGE_BLOCKS_FROSTAYA = common("storage_blocks/frostaya");
	public static final TagKey<Item> STORAGE_BLOCKS_BOMBEGRANATE = common("storage_blocks/bombegranate");
	public static final TagKey<Item> STORAGE_BLOCKS_GREEN_APPLE = common("storage_blocks/green_apple");
	public static final TagKey<Item> STORAGE_BLOCKS_YUCCA_FRUIT = common("storage_blocks/yucca_fruit");
	public static final TagKey<Item> STORAGE_BLOCKS_BAOBAB_FRUIT = common("storage_blocks/baobab_fruit");
	public static final TagKey<Item> TOOLS_WRENCH = common("tools/wrench");
	public static final TagKey<Item> WRENCHES = common("wrenches");
	public static final TagKey<Item> ROE = common("roe");
	public static final TagKey<Item> JUICES = common("juices");
	public static final TagKey<Item> JUICES_MELON = common("juices/melon");
	public static final TagKey<Item> JUICES_PRICKLY_PEAR = common("juices/prickly_pear");
	public static final TagKey<Item> JUICES_CITRUS = common("juices/citrus");
	public static final TagKey<Item> JUICES_ORANGE = common("juices/orange");
	public static final TagKey<Item> JUICES_LEMON = common("juices/lemon");
	public static final TagKey<Item> WATER = common("water");
	public static final TagKey<Item> CHEESE = common("foods/cheese");
	public static final TagKey<Item> CHEESE_MILD = common("cheese/mild");
	public static final TagKey<Item> CHEESE_MILD_CREAM = common("cheese/mild/cream");
	public static final TagKey<Item> CHEESE_SPICY = common("cheese/spicy");
	public static final TagKey<Item> CHEESE_SWEET = common("cheese/sweet");
	public static final TagKey<Item> CHOCOLATE = common("chocolate");
	public static final TagKey<Item> CARAMEL = common("caramel");
	public static final TagKey<Item> PUMPKINS = common("pumpkins");
	public static final TagKey<Item> PUMPKINS_PUMPKIN_BLOCKS = common("pumpkins/pumpkin_blocks");
	public static final TagKey<Item> RAW_CRAB = common("raw_crab");
	public static final TagKey<Item> COOKED_CRAB = common("cooked_crab");
	public static final TagKey<Item> COOKED_CRAB_MEAT = common("cooked_crab_meat");
	public static final TagKey<Item> RAW_CRAB_MEAT = common("raw_crab_meat");
	public static final TagKey<Item> CRAB_CLAW = common("crab_claw");
	public static final TagKey<Item> CRAB_CLAW_COOKED = common("crab_claw/cooked");
	public static final TagKey<Item> COCONUT = common("coconut");
	public static final TagKey<Item> NUTS = common("nuts");
	public static final TagKey<Item> NUTS_WALNUT = common("nuts/walnut");
	public static final TagKey<Item> NUTS_PEANUT = common("nuts/peanut");
	public static final TagKey<Item> NUTS_ACORN = common("nuts/acorn");
	public static final TagKey<Item> COOKED_NUTS = common("cooked_nuts");
	public static final TagKey<Item> TEA_LEAVES = common("tea_leaves");
	public static final TagKey<Item> TEA_LEAVES_GREEN = common("tea_leaves/green");
	public static final TagKey<Item> JAMS = common("jams");
	public static final TagKey<Item> JAMS_GLOW = common("jams/glow");
	public static final TagKey<Item> PEANUT_BUTTER = common("peanut_butter");
	public static final TagKey<Item> NUT_BUTTER = common("nut_butter");
	public static final TagKey<Item> RAW_RABBIT = common("raw_rabbit");
	public static final TagKey<Item> COOKED_RABBIT = common("cooked_rabbit");
	public static final TagKey<Item> RAW_SQUID = common("raw_squid");
	public static final TagKey<Item> RAW_FISHES_STURGEON = common("raw_fishes/sturgeon");
	public static final TagKey<Item> RAW_FISHES_SQUID = common("raw_fishes/squid");
	public static final TagKey<Item> RAW_FISHES_SQUID_TENTACLES = common("raw_fishes/squid/tentacles");
	public static final TagKey<Item> COOKED_FISHES_SQUID = common("cooked_fishes/squid");
	public static final TagKey<Item> RAW_VENISON = common("raw_venison");
	public static final TagKey<Item> COOKED_VENISON = common("cooked_venison");
	public static final TagKey<Item> RAW_GOAT = common("raw_goat");
	public static final TagKey<Item> COOKED_GOAT = common("cooked_goat");
	public static final TagKey<Item> RAW_DUCK = common("raw_duck");
	public static final TagKey<Item> COOKED_DUCK = common("cooked_duck");
	public static final TagKey<Item> FOODS_MEAT = common("foods/meat");
	public static final TagKey<Item> FOODS_MEAT_RAW = common("foods/meat/raw");
	public static final TagKey<Item> FOODS_MEAT_COOKED = common("foods/meat/cooked");
	public static final TagKey<Item> CATTAIL = common("cattail");
	public static final TagKey<Item> ICE_CUBES = common("ice_cubes");
	public static final TagKey<Item> TORTILLA = common("tortilla");
	public static final TagKey<Item> SYRUP = common("syrup");
	public static final TagKey<Item> SYRUP_BOTTLE = common("syrup/syrup_bottle");
	public static final TagKey<Item> CLOVER = common("clover");
	public static final TagKey<Item> CACTI = common("cacti");
	public static final TagKey<Item> MATCHA = common("matcha");
	public static final TagKey<Item> GEMS_ROSE_QUARTZ = common("gems/rose_quartz");
	public static final TagKey<Item> GEMS_ZANITE = common("gems/zanite");
	public static final TagKey<Item> SEEDS_SALMONBERRY = common("seeds/salmonberry");
	public static final TagKey<Item> SEEDS_CANTALOUPE = common("seeds/cantaloupe");
	public static final TagKey<Item> BONES = common("bones");
	public static final TagKey<Item> SALT = common("salt");
	public static final TagKey<Item> DUSTS_SALT = common("dusts/salt");
	public static final TagKey<Item> DUSTS_WOOD = common("dusts/wood");
	public static final TagKey<Item> DUSTS_ENDER_PEARL = common("dusts/ender_pearl");
	public static final TagKey<Item> FLOUR = common("flour");
	public static final TagKey<Item> DUSTS_FLOUR = common("dusts/flour");
	public static final TagKey<Item> DUSTS_FLOUR_WHEAT = common("dusts/flour/wheat");
	public static final TagKey<Item> DUSTS_FLOUR_NUT = common("dusts/flour/nut");
	public static final TagKey<Item> DOUGH_CORN = common("foods/dough/corn");
	public static final TagKey<Item> DOUGH_NUT = common("foods/dough/nut");
	public static final TagKey<Item> CORNBREAD = common("cornbread");
	public static final TagKey<Item> BURGER_BUN = common("burger_bun");
	public static final TagKey<Item> BATTER = common("batter");
	public static final TagKey<Item> PANCAKES = common("pancakes");
	public static final TagKey<Item> COOKIES = common("cookies");
	public static final TagKey<Item> COOKIES_SOURCE_BERRY = common("cookies/source_berry");
	public static final TagKey<Item> ROPES = common("ropes");
	public static final TagKey<Item> FEATHERS = common("feathers");
	public static final TagKey<Item> SNAIL_SHELLS = common("snail_shells");
	public static final TagKey<Item> MARSHMALLOW = common("marshmallow");
	public static final TagKey<Item> DRINKS = common("drinks");
	public static final TagKey<Item> DRINKS_TEQUILA = common("drinks/tequila");

	// Create
	public static final TagKey<Item> POLISHED_ROSE_QUARTZ = Modid.CRE.it("polished_rose_quartz");

	// Forbidden and Arcanus
	public static final TagKey<Item> DRAGON_SCALE = Modid.FA.it("dragon_scale");
	public static final TagKey<Item> DRACO_ARCANUS_STAFF = Modid.FA.it("draco_arcanus_staff");

	// Allthemodium
	public static final TagKey<Item> PLATES_ALLTHEMODIUM = common("plates/allthemodium");
	public static final TagKey<Item> RODS_ALLTHEMODIUM = common("rods/allthemodium");

	// Deeper and Darker
	public static final TagKey<Item> REINFORCED_ECHO_SHARD = Modid.DD.it("reinforced_echo_shard");
	public static final TagKey<Item> RESONARIUM = Modid.DD.it("resonarium");
	public static final TagKey<Item> RESONARIUM_PLATE = Modid.DD.it("resonarium_plate");

	// MCreator mods
	public static final TagKey<Item> HEAP_EXPERIENCE = Modid.CSA.it("heap_of_experience");
	public static final TagKey<Item> ZINC_HANDLE = Modid.CSA.it("zinc_handle");
	public static final TagKey<Item> SHARP_LEAF = Modid.SE.it("sharp_leaf");
	public static final TagKey<Item> KIWANO_PEEL = Modid.NE.it("kiwano_peel");

	// Unusual End
	public static final TagKey<Item> INGOTS_PEARLESCENT = ingot("pearlescent");

	// AE2
	public static final TagKey<Item> CERTUS_QUARTZ = gem("certus_quartz");
	public static final TagKey<Item> FLUIX_BLOCK = Modid.AE2.it("fluix_block");

	// Spirit
	public static final TagKey<Item> SOUL_STEEL_INGOT = ingot("soul_steel");
	public static final TagKey<Item> SOUL_STEEL_MAINHAND = Modid.SP.it("soul_steel_mainhand");

	// Botania
	public static final TagKey<Item> LIVINGWOOD_TWIG = Modid.BTA.it("livingwood_twig");
	public static final TagKey<Item> DREAMWOOD_TWIG = Modid.BTA.it("dreamwood_twig");
	public static final TagKey<Item> MANA_ITEMS = Modid.BTA.it("mana_using_items");

	// Additional Additions
	public static final TagKey<Item> ROSE_GOLD_INGOT = common("ingots/rose_gold");
	public static final TagKey<Item> GOLD_RING = Modid.AA.it("gold_ring");

	// Aether
	public static final TagKey<Item> HOLYSTONE = Modid.AE.it("holystone");
	public static final TagKey<Item> SKYROOT_STICK = Modid.AE.it("skyroot_stick");
	public static final TagKey<Item> SKYROOT_TOOL_CRAFTING = Modid.AE.it("skyroot_tool_crafting");
	public static final TagKey<Item> ENCHANTED_GRAVITITE = Modid.AE.it("enchanted_gravitite");

	// Aether Redux
	public static final TagKey<Item> INGOTS_GRAVITITE = ingot("gravitite");
	public static final TagKey<Item> INGOTS_VERIDIUM = ingot("veridium");

	// Deep Aether
	public static final TagKey<Item> GEMS_SKYJADE = gem("skyjade");
	public static final TagKey<Item> INGOTS_STRATUS = ingot("stratus");
	public final static TagKey<Item> STRATUS_UPGRADE = Modid.DA.it("stratus_smithing_template");
	public final static TagKey<Item> SKYJADE_REPAIRING = Modid.DA.it("skyjade_repairing");
	public final static TagKey<Item> STRATUS_REPAIRING = Modid.DA.it("stratus_repairing");

	// Let Fish Love
	public static final TagKey<Item> FISH_FOOD_SALMON = Util.it(Modid.LFL.get(),
		"fish_food/minecraft/salmon");
	public static final TagKey<Item> FISH_FOOD_STURGEON = Util.it(Modid.LFL.get(),
		"fish_food/" + Modid.TIDE.get() + "/sturgeon");

	// Diet
	public static final TagKey<Item> SPECIAL_FOOD = Modid.DIET.it("special_food");

	public static TagKey<Item> common(@NotNull String name) {
		return Modid.C.it(name);
	}

	public static TagKey<Item> d(@NotNull String name) {
		return Modid.D.it(name);
	}

	// Empty, for knives that can't be repaired
	public static final TagKey<Item> NO_REPAIR = TagKey.create(Registries.ITEM, Util.rl(Delightful.MODID, "no_repair"));

	public static TagKey<Item> ingot(@NotNull String name) {
		return common("ingots/" + name);
	}

	public static Ingredient getIngot(@NotNull String name) {
		return Util.ingredient(ingot(name));
	}

	public static TagKey<Item> gem(@NotNull String name) {
		return common("gems/" + name);
	}

	public static Ingredient getGem(@NotNull String name) {
		return Util.ingredient(gem(name));
	}
}
