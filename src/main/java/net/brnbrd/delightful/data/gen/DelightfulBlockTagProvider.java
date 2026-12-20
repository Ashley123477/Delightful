package net.brnbrd.delightful.data.gen;

import java.util.concurrent.CompletableFuture;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.compat.BWGCompat;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.TagEntry;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.CompatibilityTags;
import vectorwing.farmersdelight.common.tag.ModTags;

public class DelightfulBlockTagProvider extends BlockTagsProvider {
	public DelightfulBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, Delightful.MODID);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		// Farmer's Delight
		this.tag(ModTags.Blocks.WILD_CROPS).add(DelightfulBlocks.WILD_SALMONBERRIES.get());
		this.tag(DelightfulBlockTags.STONE_CABINETS)
			.add(DelightfulBlocks.BASALT_CABINET.get())
			.add(DelightfulBlocks.QUARTZ_CABINET.get());
		this.tag(ModTags.Blocks.CABINETS).addTag(DelightfulBlockTags.STONE_CABINETS);

		// Delightful
		this.tag(DelightfulBlockTags.DROPS_STRAW)
			.add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.prairie_grass)))
			.add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.tall_prairie_grass)))
			.add(TagEntry.optionalElement(Modid.BWG.rl(BWGCompat.beach_grass)))
			.add(TagEntry.optionalElement(Util.rl("sprout", "sprouts")));
		this.tag(DelightfulBlockTags.DROPS_ACORN)
			.add(Blocks.OAK_LEAVES)
			.add(Blocks.DARK_OAK_LEAVES)
			.add(TagEntry.optionalElement(Modid.MC.rl("pale_oak_leaves")))
			.add(TagEntry.optionalElement(Modid.BOP.rl("flowering_oak_leaves")))
			.add(TagEntry.optionalElement(Util.rl("blossom", "flowering_oak_leaves")));
		this.tag(DelightfulBlockTags.ADD_ACORN).add(TagEntry.optionalElement(Util.rl("natural_decoration", "oak_acorn")));
		this.tag(DelightfulBlockTags.DROPS_GREEN_TEA_LEAF).addTag(BlockTags.LEAVES);
		this.tag(DelightfulBlockTags.CANTALOUPE_SPAWNS)
			.addTag(BlockTags.SAND)
			.addTag(Tags.Blocks.SANDSTONE_BLOCKS);

		// Forge
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_SALMONBERRIES).add(DelightfulBlocks.SALMONBERRY_SACK.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_ACORN).add(DelightfulBlocks.ACORN_SACK.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_BLUEBERRIES).add(DelightfulBlocks.BLUEBERRY_SACK.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_MENDOSTEEN).add(DelightfulBlocks.MENDOSTEEN_CRATE.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_BASTION_FRUIT).add(DelightfulBlocks.BASTION_FRUIT_CRATE.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_FROSTAYA).add(DelightfulBlocks.FROSTAYA_CRATE.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_BOMBEGRANATE).add(DelightfulBlocks.BOMBEGRANATE_CRATE.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_GREEN_APPLE).add(DelightfulBlocks.GREEN_APPLE_CRATE.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_YUCCA_FRUIT).add(DelightfulBlocks.YUCCA_FRUIT_CRATE.get());
		this.tag(DelightfulBlockTags.STORAGE_BLOCKS_BAOBAB_FRUIT).add(DelightfulBlocks.BAOBAB_FRUIT_CRATE.get());
		this.tag(Tags.Blocks.STORAGE_BLOCKS)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_SALMONBERRIES)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_ACORN)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_BLUEBERRIES)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_MENDOSTEEN)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_BASTION_FRUIT)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_FROSTAYA)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_BOMBEGRANATE)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_GREEN_APPLE)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_YUCCA_FRUIT)
			.addTag(DelightfulBlockTags.STORAGE_BLOCKS_BAOBAB_FRUIT);
		this.tag(ModTags.Blocks.MINEABLE_WITH_KNIFE)
			.add(DelightfulBlocks.SLICED_PUMPKIN.get())
			.add(DelightfulBlocks.SLICED_MELON.get())
			.add(DelightfulBlocks.MINI_MELON.get())
			.add(DelightfulBlocks.SLICED_MINI_MELON.get())
			.add(DelightfulBlocks.CANTALOUPE.get())
			.add(DelightfulBlocks.SLICED_CANTALOUPE.get())
			.add(DelightfulBlocks.SLICED_GLOOMGOURD.get())
			.add(DelightfulBlocks.BAKLAVA.get())
			.add(DelightfulBlocks.SALMONBERRY_PIE.get())
			.add(DelightfulBlocks.BLUEBERRY_PIE.get())
			.add(DelightfulBlocks.GREEN_APPLE_PIE.get())
			.add(DelightfulBlocks.SOURCE_BERRY_PIE.get())
			.add(DelightfulBlocks.GLOOMGOURD_PIE.get())
			.add(DelightfulBlocks.CHORUS_PIE.get())
			.add(DelightfulBlocks.MULBERRY_PIE.get())
			.add(DelightfulBlocks.PASSION_FRUIT_TART.get())
			.add(DelightfulBlocks.MUTTON_PIE.get())
			.add(TagEntry.optionalElement(Modid.UG.rl("gloomgourd")))
			.add(TagEntry.optionalElement(Modid.UG.rl("carved_gloomgourd")))
			.add(TagEntry.optionalElement(Modid.SEAS.rl("pumpkin_cake")))
			.add(TagEntry.optionalElement(Modid.SEAS.rl("sweet_berry_cake")))
			.add(TagEntry.optionalElement(Modid.SEAS.rl("beetroot_cake")))
			.add(TagEntry.optionalElement(Modid.PEC.rl("aloe_cake")))
			.add(TagEntry.optionalElement(Modid.PEC.rl("yucca_cake")))
			.add(TagEntry.optionalElement(Modid.PEC.rl("passion_fruit_cake")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("chorus_cake")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("ether_bulb_cake")))
			.add(TagEntry.optionalElement(Modid.EXQ.rl("nightshade_berry_cake")));

		// Minecraft
		this.tag(BlockTags.SWORD_EFFICIENT)
			.add(DelightfulBlocks.MINI_MELON.get())
			.add(DelightfulBlocks.SLICED_MINI_MELON.get())
			.add(DelightfulBlocks.CANTALOUPE.get())
			.add(DelightfulBlocks.SLICED_CANTALOUPE.get())
			.add(DelightfulBlocks.SLICED_MELON.get())
			.add(DelightfulBlocks.SLICED_PUMPKIN.get());
		this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
			.add(DelightfulBlocks.BASALT_CABINET.get())
			.add(DelightfulBlocks.QUARTZ_CABINET.get());
		this.tag(BlockTags.MINEABLE_WITH_AXE)
			.add(DelightfulBlocks.MINI_MELON.get())
			.add(DelightfulBlocks.SLICED_MINI_MELON.get())
			.add(DelightfulBlocks.CANTALOUPE.get())
			.add(DelightfulBlocks.SLICED_CANTALOUPE.get())
			.add(DelightfulBlocks.STUFFED_CANTALOUPE_BLOCK.get())
			.add(DelightfulBlocks.SLICED_MELON.get())
			.add(DelightfulBlocks.SLICED_PUMPKIN.get())
			.add(DelightfulBlocks.SLICED_GLOOMGOURD.get())
			.add(DelightfulBlocks.MENDOSTEEN_CRATE.get())
			.add(DelightfulBlocks.BASTION_FRUIT_CRATE.get())
			.add(DelightfulBlocks.FROSTAYA_CRATE.get())
			.add(DelightfulBlocks.BOMBEGRANATE_CRATE.get())
			.add(DelightfulBlocks.GREEN_APPLE_CRATE.get())
			.add(DelightfulBlocks.YUCCA_FRUIT_CRATE.get())
			.add(DelightfulBlocks.BAOBAB_FRUIT_CRATE.get())
			.add(TagEntry.optionalElement(Modid.CD.rl("avocado_crate")))
			.add(TagEntry.optionalElement(Modid.CD.rl("cucumber_crate")))
			.add(TagEntry.optionalElement(Modid.CD.rl("pickle_crate")))
			.add(TagEntry.optionalElement(Modid.CD.rl("corn_cob_crate")))
			.add(TagEntry.optionalElement(Modid.CD.rl("eggplant_crate")))
			.add(TagEntry.optionalElement(Modid.CD.rl("white_eggplant_crate")))
			.add(TagEntry.optionalElement(Modid.MND.rl("powdery_cabinet")))
			.add(TagEntry.optionalElement(Util.rl("fruittrees", "citrus_cabinet")))
			.add(TagEntry.optionalElement(Util.rl("fruittrees", "cherry_cabinet")));
		this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
			.add(DelightfulBlocks.MATCHA_ICE_CREAM_BLOCK.get())
			.add(DelightfulBlocks.SALMONBERRY_ICE_CREAM_BLOCK.get())
			.add(DelightfulBlocks.SOURCE_BERRY_ICE_CREAM_BLOCK.get())
			.add(DelightfulBlocks.STURGEON_ROE.get());
		this.tag(BlockTags.MINEABLE_WITH_HOE)
			.add(DelightfulBlocks.ACORN_SACK.get())
			.add(DelightfulBlocks.SALMONBERRY_SACK.get())
			.add(DelightfulBlocks.BLUEBERRY_SACK.get())
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILES.get())
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_STAIRS.get())
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_SLAB.get())
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_WALL.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILES.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_STAIRS.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_SLAB.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_WALL.get())
			.add(TagEntry.optionalElement(Modid.AN.rl("sourceberry_sack")));
		this.tag(BlockTags.STAIRS)
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_STAIRS.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_STAIRS.get());
		this.tag(BlockTags.SLABS)
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_SLAB.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_SLAB.get());
		this.tag(BlockTags.WALLS)
			.add(DelightfulBlocks.GLOW_JAM_COOKIE_TILE_WALL.get())
			.add(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_WALL.get());
		this.tag(BlockTags.SMALL_FLOWERS)
			.add(DelightfulBlocks.WILD_SALMONBERRIES.get())
			.add(TagEntry.optionalElement(Modid.CD.rl("wild_cucumbers")))
			.add(TagEntry.optionalElement(Modid.CD.rl("wild_corn")))
			.add(TagEntry.optionalElement(Modid.CD.rl("wild_eggplants")));
		this.tag(BlockTags.CAULDRONS)
			.add(DelightfulBlocks.SALMONBERRY_MILKSHAKE_CAULDRON.get())
			.add(DelightfulBlocks.MATCHA_MILKSHAKE_CAULDRON.get());

		// Serene Seasons
		this.tag(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS_BLOCK)
			.add(DelightfulBlocks.SALMONBERRY_BUSH.get())
			.add(DelightfulBlocks.CANTALOUPE_PLANT.get());

		// Let Fish Love
		this.tag(DelightfulBlockTags.FISH_ROE_STURGEON).add(DelightfulBlocks.STURGEON_ROE.get());
	}
}
