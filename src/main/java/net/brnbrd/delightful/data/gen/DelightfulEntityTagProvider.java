package net.brnbrd.delightful.data.gen;

import java.util.concurrent.CompletableFuture;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulEntityTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.TagEntry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.tag.ModTags;

public class DelightfulEntityTagProvider extends EntityTypeTagsProvider {
	public DelightfulEntityTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider, Delightful.MODID);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		// Farmer's Delight
		this.tag(ModTags.EntityTypes.HORSE_FEED_TEMPTED)
			.add(TagEntry.optionalElement(Modid.ENV.rl("zebra")))
			.add(TagEntry.optionalElement(Modid.NA.rl("zebra")));
		this.tag(ModTags.EntityTypes.HORSE_FEED_USERS)
			.add(TagEntry.optionalElement(Modid.ENV.rl("zebra")))
			.add(TagEntry.optionalElement(Modid.NA.rl("zebra")));

		// Delightful
		this.tag(DelightfulEntityTags.FATTY_ANIMALS)
			.add(EntityType.COD)
			.add(EntityType.SALMON)
			.add(EntityType.TROPICAL_FISH)
			.add(EntityType.PUFFERFISH)
			.add(EntityType.TURTLE)
			.add(EntityType.GUARDIAN)
			.add(EntityType.ELDER_GUARDIAN)
			.add(EntityType.SQUID)
			.add(EntityType.GLOW_SQUID)
			.add(EntityType.DOLPHIN)
			.add(EntityType.OCELOT)
			.add(EntityType.CAT)
			.add(EntityType.HORSE)
			.add(EntityType.DONKEY)
			.add(EntityType.MULE)
			.add(EntityType.LLAMA)
			.add(EntityType.TRADER_LLAMA)
			.add(EntityType.PIG)
			.add(EntityType.PIGLIN)
			.add(EntityType.PIGLIN_BRUTE)
			.add(EntityType.HOGLIN)
			.add(EntityType.COW)
			.add(EntityType.MOOSHROOM)
			.add(EntityType.SHEEP)
			.add(EntityType.GOAT)
			.add(EntityType.PANDA)
			.add(EntityType.POLAR_BEAR)
			.add(EntityType.WOLF)
			.add(EntityType.FOX)
			.add(EntityType.CAMEL)
			.add(EntityType.RABBIT)
			.add(EntityType.FROG)
			.add(EntityType.SNIFFER)
			.add(TagEntry.optionalElement(Modid.Q.rl("crab")))
			.add(TagEntry.optionalElement(Modid.Q.rl("foxhound")))
			.add(TagEntry.optionalElement(Modid.Q.rl("shiba")))
			.add(TagEntry.optionalElement(Modid.N.rl("chimpanzee")))
			.add(TagEntry.optionalElement(Modid.BB.rl("moobloom")))
			.add(TagEntry.optionalElement(Modid.BB.rl("grizzly_bear")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("deer")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("duck")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("koi")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("reindeer")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("slabfish")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("tapir")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("yak")))
			.add(TagEntry.optionalElement(Modid.ENV.rl("zebra")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("turkey")))
			.add(TagEntry.optionalElement(Modid.UA.rl("thrasher")))
			.add(TagEntry.optionalElement(Modid.UA.rl("great_thrasher")))
			.add(TagEntry.optionalElement(Modid.UA.rl("goose")))
			.add(TagEntry.optionalElement(Modid.UA.rl("lionfish")))
			.add(TagEntry.optionalElement(Modid.UA.rl("perch")))
			.add(TagEntry.optionalElement(Modid.UA.rl("pike")))
			.add(TagEntry.optionalElement(Modid.CR.rl("chieftain_crab")))
			.add(TagEntry.optionalElement(Modid.CR.rl("platinum_bass")))
			.add(TagEntry.optionalElement(Modid.NA.rl("alligator")))
			.add(TagEntry.optionalElement(Modid.NA.rl("bass")))
			.add(TagEntry.optionalElement(Modid.NA.rl("bear")))
			.add(TagEntry.optionalElement(Modid.NA.rl("boar")))
			.add(TagEntry.optionalElement(Modid.NA.rl("catfish")))
			.add(TagEntry.optionalElement(Modid.NA.rl("deer")))
			.add(TagEntry.optionalElement(Modid.NA.rl("duck")))
			.add(TagEntry.optionalElement(Modid.NA.rl("elephant")))
			.add(TagEntry.optionalElement(Modid.NA.rl("giraffe")))
			.add(TagEntry.optionalElement(Modid.NA.rl("hippo")))
			.add(TagEntry.optionalElement(Modid.NA.rl("lion")))
			.add(TagEntry.optionalElement(Modid.NA.rl("rhino")))
			.add(TagEntry.optionalElement(Modid.NA.rl("snake")))
			.add(TagEntry.optionalElement(Modid.NA.rl("rattlesnake")))
			.add(TagEntry.optionalElement(Modid.NA.rl("coral_snake")))
			.add(TagEntry.optionalElement(Modid.NA.rl("tortoise")))
			.add(TagEntry.optionalElement(Modid.NA.rl("zebra")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("penguin")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("squirrel")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("coconut_crab")))
			.add(TagEntry.optionalElement(Modid.AN.rl("starbuncle")))
			.add(TagEntry.optionalElement(Modid.FU.rl("chilloo")))
			.add(TagEntry.optionalElement(Modid.FU.rl("penguin")))
			.add(TagEntry.optionalElement(Modid.FU.rl("reindeer")))
			.add(TagEntry.optionalElement(Modid.SM.rl("lanternfish")))
			.add(TagEntry.optionalElement(Modid.SM.rl("piranha")))
			.add(TagEntry.optionalElement(Modid.SM.rl("tortoise")))
			.add(TagEntry.optionalElement(Modid.HAB.rl("pooka")))
			.add(TagEntry.optionalElement(Modid.GO.rl("geep")))
			.add(TagEntry.optionalElement(Modid.BM.rl("glowfish")))
			.add(TagEntry.optionalElement(Modid.BM.rl("helmit_crab")))
			.add(TagEntry.optionalElement(Modid.BM.rl("toad")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("deer")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("dumbo_octopus")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("fennec_fox")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("grizzly_bear")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("manatee")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("red_deer")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("seal")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("white_tailed_deer")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("rhino")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("river_turtle")))
			.add(TagEntry.optionalElement(Modid.GOOD.rl("tortoise")))
			.add(TagEntry.optionalElement(Modid.CRIT.rl("dumbo_octopus")))
			.add(TagEntry.optionalElement(Modid.CRIT.rl("ferret")))
			.add(TagEntry.optionalElement(Modid.CRIT.rl("koi_fish")))
			.add(TagEntry.optionalElement(Modid.CRIT.rl("otter")))
			.add(TagEntry.optionalElement(Modid.CRIT.rl("red_panda")))
			.add(TagEntry.optionalElement(Modid.HED.rl("hedgehog")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "ancientscale")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "battlegill")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "devilfish")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "islehopper")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "plentifin")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "pondie")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "splashtail")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "stormfish")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "wildsplash")))
			.add(TagEntry.optionalElement(Util.rl("fishofthieves", "wrecker")))
			.add(TagEntry.optionalElement(Util.rl("friendsandfoes", "moobloom")))
			.add(TagEntry.optionalElement(Util.rl("duckling", "duck")))
			.add(TagEntry.optionalElement(Util.rl("duckling", "quackling")))
			.add(TagEntry.optionalElement(Util.rl("aqcaracal", "caracal")))
			.add(TagEntry.optionalElement(Util.rl("cold_sweat", "chameleon")))
			.add(TagEntry.optionalElement(Util.rl("babyfat", "ranchu")))
			.add(TagEntry.optionalElement(Util.rl("bettas", "betta_fish")))
			.add(TagEntry.optionalElement(Util.rl("farmlife", "domestic_tribull")))
			.add(TagEntry.optionalElement(Util.rl("rats", "rat")))
			.add(TagEntry.optionalElement(Util.rl("snowpig", "snow_pig")))
			.add(TagEntry.optionalElement(Util.rl("sprout", "elephant")))
			.add(TagEntry.optionalElement(Util.rl("wandering_trapper", "trapper_dog")));
		this.tag(DelightfulEntityTags.DROPS_CRAB_LEGS).add(TagEntry.optionalElement(Modid.ECO.rl("coconut_crab")));
		this.tag(DelightfulEntityTags.DROPS_HAM).add(TagEntry.optionalElement(Modid.NA.rl("boar")));

		// Let Fish Love
		this.tag(DelightfulEntityTags.BREEDABLE_FISH)
			.replace(false)
			.add(TagEntry.optionalElement(Modid.TIDE.rl("sturgeon")));
	}
}
