package net.brnbrd.delightful.data.tags;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.FarmersDelight;

public class DelightfulBlockTags {
	// Delightful
	public static final TagKey<Block> DROPS_STRAW = bind(Delightful.MODID, "drops_straw");
	public static final TagKey<Block> DROPS_ACORN = bind(Delightful.MODID, "drops_acorn");
	public static final TagKey<Block> ADD_ACORN = bind(Delightful.MODID, "add_acorn");
	public static final TagKey<Block> DROPS_GREEN_TEA_LEAF = bind(Delightful.MODID, "drops_green_tea_leaf");
	public static final TagKey<Block> CANTALOUPE_SPAWNS = bind(Delightful.MODID, "cantaloupe_spawns");

	// Forge
	public static final TagKey<Block> STORAGE_BLOCKS_SALMONBERRIES = common("storage_blocks/salmonberries");
	public static final TagKey<Block> STORAGE_BLOCKS_ACORN = common("storage_blocks/acorn");
	public static final TagKey<Block> STORAGE_BLOCKS_BLUEBERRIES = common("storage_blocks/blueberries");
	public static final TagKey<Block> STORAGE_BLOCKS_MENDOSTEEN = common("storage_blocks/mendosteen");
	public static final TagKey<Block> STORAGE_BLOCKS_BASTION_FRUIT = common("storage_blocks/bastion_fruit");
	public static final TagKey<Block> STORAGE_BLOCKS_FROSTAYA = common("storage_blocks/frostaya");
	public static final TagKey<Block> STORAGE_BLOCKS_BOMBEGRANATE = common("storage_blocks/bombegranate");
	public static final TagKey<Block> STORAGE_BLOCKS_GREEN_APPLE = common("storage_blocks/green_apple");
	public static final TagKey<Block> STORAGE_BLOCKS_YUCCA_FRUIT = common("storage_blocks/yucca_fruit");
	public static final TagKey<Block> STORAGE_BLOCKS_BAOBAB_FRUIT = common("storage_blocks/baobab_fruit");

	// Farmer's Delight
	public static final TagKey<Block> STONE_CABINETS = bind(FarmersDelight.MODID, "cabinets/stone");

	// Let Fish Love
	public static final TagKey<Block> FISH_ROE_STURGEON = bind(Modid.LFL.get(),
		"fish_roe/" + Modid.TIDE.get() + "/sturgeon");

	private static TagKey<Block> bind(@NotNull String modid, @NotNull String name) {
		return BlockTags.create(Util.rl(modid, name));
	}

	private static TagKey<Block> common(@NotNull String name) {
		return bind(Modid.C.get(), name);
	}
}
