package net.brnbrd.delightful.common.item.knife;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.compat.DummyKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.ElectrumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.SilverKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.additionaladditions.GildedNetheriteKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.additionaladditions.RoseGoldKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.ae2.FluixKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.aether.GravititeKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.aether.HolystoneKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.aether.SkyrootKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.aether.ZaniteKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.aether.ancient_aether.ValkyrumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.allthemodium.AllthemodiumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.create_sa.BlazingKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.create_sa.ExperienceKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.create_sa.GildedQuartzKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.deeperdarker.ResonariumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.deeperdarker.WardenKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.forbidden_arcanus.DracoArcanusKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.lolenderite.EnderiteKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.lolenderite.ObsdianInfusedEnderiteKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.lost_aether_content.PhoenixKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.nethers_exoticism.KiwanoKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.nourished_nether.NecroniumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.oresabovediamonds.BlackOpalKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.oresabovediamonds.LargeAmethystKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.oresabovediamonds.NetheriteOpalKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.rootsclassic.LivingKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.seeds.LeafKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.twilightforest.FieryKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.twilightforest.IronwoodKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.twilightforest.KnightmetalKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.twilightforest.SteeleafKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.undergarden.CloggrumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.undergarden.ForgottenKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.undergarden.FroststeelKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.undergarden.UtheriumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.unusualend.PearlescentKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.botania.BotaniaCompat;
// import net.brnbrd.delightful.compat.aether.DeepAetherCompat; // TODO 26.1
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;

public class Knives extends DelightfulItems {
	// Knives
	public static final DeferredHolder<Item, Item> BONE = registerKnife("bone", Tags.Items.BONES);
	public static final DeferredHolder<Item, Item> LAPIS_LAZULI = registerKnife("lapis_lazuli", Tags.Items.GEMS_LAPIS);
	public static final DeferredHolder<Item, Item> EMERALD = registerGemKnife("emerald");
	public static final DeferredHolder<Item, Item> COPPER = registerIngotKnife("copper");
	public static final DeferredHolder<Item, Item> AMETHYST = registerItem("amethyst_knife", () -> new AmethystKnifeItem(props()));
	public static final DeferredHolder<Item, Item> NETHER_QUARTZ = registerItem("nether_quartz_knife", () -> new NetherQuartzKnifeItem(props()));

	public static final DeferredHolder<Item, Item> TIN = registerIngotKnife("tin");
	public static final DeferredHolder<Item, Item> STEEL = registerIngotKnife("steel");
	public static final DeferredHolder<Item, Item> ALUMINUM = registerIngotKnife("aluminum");
	public static final DeferredHolder<Item, Item> BRASS = registerIngotKnife("brass");
	public static final DeferredHolder<Item, Item> BRONZE = registerIngotKnife("bronze");
	public static final DeferredHolder<Item, Item> CONSTANTAN = registerIngotKnife("constantan");
	public static final DeferredHolder<Item, Item> INVAR = registerIngotKnife("invar");
	public static final DeferredHolder<Item, Item> LEAD = registerIngotKnife("lead");
	public static final DeferredHolder<Item, Item> NICKEL = registerIngotKnife("nickel");
	public static final DeferredHolder<Item, Item> ZINC = registerIngotKnife("zinc");

	public static final DeferredHolder<Item, Item> MYTHRIL = registerIngotKnife("mythril", Modid.SO);
	public static final DeferredHolder<Item, Item> ADAMANTIUM = registerIngotKnife("adamantium", Modid.SO);
	public static final DeferredHolder<Item, Item> ONYX = registerGemKnife("onyx", Modid.SO);
	public static final DeferredHolder<Item, Item> THYRIUM = registerIngotKnife("thyrium", Modid.FUS);
	public static final DeferredHolder<Item, Item> SINISITE = registerIngotKnife("sinisite", Modid.FUS);
	public static final DeferredHolder<Item, Item> PEARLESCENT = registerItem("pearlescent_knife", () -> new PearlescentKnifeItem(props()));
	public static final DeferredHolder<Item, Item> ALLTHEMODIUM = registerItem("allthemodium_knife", () -> new AllthemodiumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> SILVER = registerItem("silver_knife", () -> new SilverKnifeItem(props()));
	public static final DeferredHolder<Item, Item> ELECTRUM = registerItem("electrum_knife", () -> new ElectrumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> ENDERITE = registerItem("enderite_knife", () -> new EnderiteKnifeItem(props()));
	public static final DeferredHolder<Item, Item> DRACO_ARCANUS = registerItem("draco_arcanus_knife", () -> new DracoArcanusKnifeItem(props()));
	public static final DeferredHolder<Item, Item> OSMIUM = registerIngotKnife("osmium", Modid.MEKT);
	public static final DeferredHolder<Item, Item> REFINED_GLOWSTONE = registerIngotKnife("refined_glowstone", Modid.MEKT);
	public static final DeferredHolder<Item, Item> REFINED_OBSIDIAN = registerIngotKnife("refined_obsidian", Modid.MEKT);
	public static final DeferredHolder<Item, Item> OBSIDIAN_INFUSED_ENDERITE = registerItem("obsidian_infused_enderite_knife", () -> new ObsdianInfusedEnderiteKnifeItem(props()));
	public static final DeferredHolder<Item, Item> BLACK_OPAL = registerItem("black_opal_knife", () -> new BlackOpalKnifeItem(props()));
	public static final DeferredHolder<Item, Item> NETHERITE_OPAL = registerItem("netherite_opal_knife", () -> new NetheriteOpalKnifeItem(props()));
	public static final DeferredHolder<Item, Item> LARGE_AMETHYST = registerItem("large_amethyst_knife", () -> new LargeAmethystKnifeItem(props()));
	public static final DeferredHolder<Item, Item> FIERY = registerItem("fiery_knife", () -> new FieryKnifeItem(props()));
	public static final DeferredHolder<Item, Item> IRONWOOD = registerItem("ironwood_knife", () -> new IronwoodKnifeItem(props()));
	public static final DeferredHolder<Item, Item> KNIGHTMETAL = registerItem("knightmetal_knife", () -> new KnightmetalKnifeItem(props()));
	public static final DeferredHolder<Item, Item> STEELEAF = registerItem("steeleaf_knife", () -> new SteeleafKnifeItem(props()));
	public static final DeferredHolder<Item, Item> LIVING = registerItem("living_knife", () -> new LivingKnifeItem(props()));
	public static final DeferredHolder<Item, Item> WARDEN = registerItem("warden_knife", () -> new WardenKnifeItem(props()));
	public static final DeferredHolder<Item, Item> RESONARIUM = registerItem("resonarium_knife", () -> new ResonariumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> EXPERIENCE = registerItem("experience_knife", () -> new ExperienceKnifeItem(props()));
	public static final DeferredHolder<Item, Item> GILDED_QUARTZ = registerItem("gilded_quartz_knife", () -> new GildedQuartzKnifeItem(props()));
	public static final DeferredHolder<Item, Item> BLAZING = registerItem("blazing_knife", () -> new BlazingKnifeItem(props()));
	public static final DeferredHolder<Item, Item> LEAF = registerItem("leaf_knife", () -> new LeafKnifeItem(props()));
	public static final DeferredHolder<Item, Item> KIWANO = registerItem("kiwano_knife", () -> new KiwanoKnifeItem(props()));
	public static final DeferredHolder<Item, Item> SOUL_STEEL = registerItem("soul_steel_knife",
		() -> new DummyKnifeItem(DelightfulItemTags.ingot("soul_steel"), Util.ingredient(Tags.Items.RODS_WOODEN), Modid.SP));
	public static final DeferredHolder<Item, Item> ROSE_GOLD = registerItem("rose_gold_knife", () -> new RoseGoldKnifeItem(props()));
	public static final DeferredHolder<Item, Item> GILDED_NETHERITE = registerItem("gilded_netherite_knife", () -> new GildedNetheriteKnifeItem(props()));
	public static final DeferredHolder<Item, Item> NECRONIUM = registerItem("necronium_knife", () -> new NecroniumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> CLOGGRUM = registerItem("cloggrum_knife", () -> new CloggrumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> FROSTSTEEL = registerItem("froststeel_knife", () -> new FroststeelKnifeItem(props()));
	public static final DeferredHolder<Item, Item> UTHERIUM = registerItem("utherium_knife", () -> new UtheriumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> FORGOTTEN = registerItem("forgotten_knife", () -> new ForgottenKnifeItem(props()));
	public static final DeferredHolder<Item, Item> GRAVITITE = registerItem("gravitite_knife", () -> new GravititeKnifeItem(props()));
	public static final DeferredHolder<Item, Item> HOLYSTONE = registerItem("holystone_knife", () -> new HolystoneKnifeItem(props()));
	public static final DeferredHolder<Item, Item> SKYROOT = registerItem("skyroot_knife", () -> new SkyrootKnifeItem(props()));
	public static final DeferredHolder<Item, Item> ZANITE = registerItem("zanite_knife", () -> new ZaniteKnifeItem(props()));
	public static final DeferredHolder<Item, Item> PHOENIX = registerItem("phoenix_knife", () -> new PhoenixKnifeItem(props()));
	public static final DeferredHolder<Item, Item> MANASTEEL = registerItem("manasteel_knife",
		() -> Modid.BTA.loaded() && BotaniaCompat.available() ?
			BotaniaCompat.MANASTEEL.get() :
			new DummyKnifeItem(DelightfulItemTags.ingot("manasteel"), Util.ingredient(DelightfulItemTags.LIVINGWOOD_TWIG), Modid.BTA)
	);
	public static final DeferredHolder<Item, Item> ELEMENTIUM = registerItem("elementium_knife",
		() -> Modid.BTA.loaded() && BotaniaCompat.available() ?
			BotaniaCompat.ELEMENTIUM.get() :
			new DummyKnifeItem(DelightfulItemTags.ingot("elementium"), Util.ingredient(DelightfulItemTags.DREAMWOOD_TWIG), Modid.BTA)
	);
	public static final DeferredHolder<Item, Item> TERRA = registerItem("terra_knife",
		() -> Modid.BTA.loaded() && BotaniaCompat.available() ?
			BotaniaCompat.TERRA.get() :
			new DummyKnifeItem(DelightfulItemTags.ingot("terrasteel"), Util.ingredient(DelightfulItemTags.LIVINGWOOD_TWIG), Modid.BTA)
	);
	public static final DeferredHolder<Item, Item> ALF = registerItem("alf_knife",
		() -> new DummyKnifeItem(DelightfulItemTags.ingot("alfsteel"), Util.ingredient(DelightfulItemTags.DREAMWOOD_TWIG), Modid.MB));
	public static final DeferredHolder<Item, Item> VERIDIUM = registerItem("veridium_knife",
		() ->
			new DummyKnifeItem(
				DelightfulItemTags.INGOTS_VERIDIUM,
				Util.ingredient(DelightfulItemTags.SKYROOT_STICK),
				Modid.AE, Modid.AER
			)
	);
	public static final DeferredHolder<Item, Item> INFUSED_VERIDIUM = registerItem("infused_veridium_knife",
		() ->
			new DummyKnifeItem(
				DelightfulItemTags.INGOTS_VERIDIUM,
				Util.ingredient(DelightfulItemTags.SKYROOT_STICK),
				Modid.AE, Modid.AER
			)
	);
	public static final DeferredHolder<Item, Item> SKYJADE = registerItem("skyjade_knife",
		() -> // TODO 26.1: Modid.DA.loaded() ? DeepAetherCompat.SKYJADE.get() :
			new DummyKnifeItem(
				DelightfulItemTags.SKYJADE_REPAIRING,
				Util.ingredient(DelightfulItemTags.SKYROOT_STICK),
				Modid.AE, Modid.DA
			)
	);
	public static final DeferredHolder<Item, Item> STRATUS = registerItem("stratus_knife",
		() -> // TODO 26.1: Modid.DA.loaded() ? DeepAetherCompat.STRATUS.get() :
			new DummyKnifeItem(
				DelightfulItemTags.STRATUS_REPAIRING,
				Util.ingredient(DelightfulItemTags.SKYROOT_STICK),
				Modid.AE, Modid.DA
			)
	);
	public static final DeferredHolder<Item, Item> VALKYRUM = registerItem("valkyrum_knife", () -> new ValkyrumKnifeItem(props()));
	public static final DeferredHolder<Item, Item> CERTUS_QUARTZ = registerKnife("certus_quartz", DelightfulItemTags.CERTUS_QUARTZ, Modid.AE2);
	public static final DeferredHolder<Item, Item> FLUIX = registerItem("fluix_knife", () -> new FluixKnifeItem(props()));

	// Registers a knife, requiring modid
	public static DeferredHolder<Item, Item> registerKnife(String name, TagKey<Item> tag, Modid... modid) {
		return registerItem(name + "_knife", () -> new DKnifeItem(tag, DelightfulTiers.get(name), props(), modid));
	}

	// Registers a knife, requiring non-empty ingot tag
	public static DeferredHolder<Item, Item> registerIngotKnife(String name, Modid... modid) {
		return registerKnife(name, DelightfulItemTags.ingot(name), modid);
	}

	// Registers a knife, requiring non-empty gem tag
	public static DeferredHolder<Item, Item> registerGemKnife(String name, Modid... modid) {
		return registerKnife(name, DelightfulItemTags.gem(name), modid);
	}

	public static Item.Properties props() {
		return DelightfulItems.props();
	}

	public static void create() {
	}
}
