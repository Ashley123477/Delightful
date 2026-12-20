package net.brnbrd.delightful.common.block;

import java.util.function.Supplier;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.UnusualEndCompat;
import net.brnbrd.delightful.compat.undergarden.SlicedGloomgourdBlock;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.brnbrd.delightful.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;

public class DelightfulBlocks {
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, Delightful.MODID);

	public static final DeferredHolder<Block, Block> QUARTZ_CABINET = registerBlock("quartz_cabinet",
		() -> new DelightfulCabinetBlock(
			DelightfulItemTags.getGem("quartz"),
			DelightfulBlocks.copy(Blocks.QUARTZ_BLOCK)
				.requiresCorrectToolForDrops()
				.strength(0.8F)
		));
	public static final DeferredHolder<Block, Block> BASALT_CABINET = registerBlock("basalt_cabinet",
		() -> new DelightfulCabinetBlock(
			Ingredient.of(Items.BASALT),
			DelightfulBlocks.copy(Blocks.BASALT)
				.requiresCorrectToolForDrops()
				.strength(1.25F, 4.2F)
				.sound(SoundType.BASALT)
		));
	public static final DeferredHolder<Block, Block> WILD_SALMONBERRIES = registerBlock("wild_salmonberries",
		WildSalmonberriesBlock::new);
	public static final DeferredHolder<Block, Block> SALMONBERRY_BUSH = registerBlock("salmonberry_bush",
		() -> new SalmonberryBushBlock(
			DelightfulBlocks.copy(Blocks.SWEET_BERRY_BUSH)
				.randomTicks()
				.noCollision()
				.sound(SoundType.SWEET_BERRY_BUSH)
		));
	public static final DeferredHolder<Block, Block> MINI_MELON = registerBlock("mini_melon",
		() -> new MiniMelonBlock(DelightfulBlocks.copy(Blocks.MELON).noOcclusion()));
	public static final DeferredHolder<Block, Block> SLICED_MINI_MELON = registerBlock("sliced_mini_melon",
		() -> new SlicedMiniMelonBlock(DelightfulBlocks.copy(MINI_MELON.get()).noOcclusion(), () -> Items.MELON_SLICE, ModItems.MELON_JUICE));
	public static final DeferredHolder<Block, Block> SLICED_CANTALOUPE = registerBlock("sliced_cantaloupe",
		() -> new SlicedMiniMelonBlock(DelightfulBlocks.copy(SLICED_MINI_MELON.get()).noOcclusion(), DelightfulItems.CANTALOUPE_SLICE, null));
	public static final DeferredHolder<Block, Block> CANTALOUPE = registerBlock("cantaloupe",
		() -> new CantaloupeBlock(DelightfulBlocks.copy(MINI_MELON.get()).noOcclusion()));
	public static final DeferredHolder<Block, FeastBlock> STUFFED_CANTALOUPE_BLOCK = registerBlock("stuffed_cantaloupe_block",
		() -> new FeastBlock(
			DelightfulBlocks.copy(DelightfulBlocks.CANTALOUPE.get()),
			DelightfulItems.STUFFED_CANTALOUPE, false
		));
	public static final DeferredHolder<Block, Block> CANTALOUPE_PLANT = registerBlock("cantaloupe_plant",
		() -> new CantaloupePlantBlock(
			DelightfulBlocks.props()
				.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(SoundType.CROP)
				.pushReaction(PushReaction.DESTROY)
		));
	public static final DeferredHolder<Block, Block> SLICED_MELON = registerBlock("sliced_melon",
		() -> new SlicedMelonBlock(DelightfulBlocks.copy(Blocks.MELON), () -> Items.MELON_SLICE, ModItems.MELON_JUICE));
	public static final DeferredHolder<Block, Block> SLICED_PUMPKIN = registerBlock("sliced_pumpkin",
		() -> new SlicedGourdBlock(DelightfulBlocks.copy(Blocks.PUMPKIN), ModItems.PUMPKIN_SLICE));
	public static final DeferredHolder<Block, Block> SLICED_GLOOMGOURD = registerBlock("sliced_gloomgourd",
		Modid.UG.loaded() ?
		() -> new SlicedGloomgourdBlock(DelightfulBlocks.copy(Modid.UG.block("carved_gloomgourd", Blocks.PUMPKIN))) :
		() -> new SlicedGourdBlock(DelightfulBlocks.copy(Blocks.PUMPKIN), ModItems.PUMPKIN_SLICE)
	);
	public static final DeferredHolder<Block, Block> SALMONBERRY_SACK = registerBlock("salmonberry_sack",
		() -> new Block(SACK(MapColor.COLOR_ORANGE)));
	public static final DeferredHolder<Block, Block> SALMONBERRY_PIE = registerBlock("salmonberry_pie",
		() -> new PieBlock(DelightfulBlocks.copy(ModBlocks.APPLE_PIE.get()), DelightfulItems.SALMONBERRY_PIE_SLICE));
	public static final DeferredHolder<Block, Block> BAKLAVA = registerBlock("baklava",
		() -> new BaklavaBlock(DelightfulBlocks.copy(ModBlocks.APPLE_PIE.get()), DelightfulItems.BAKLAVA_SLICE));
	public static final DeferredHolder<Block, DPieBlock> SOURCE_BERRY_PIE = registerBlock("source_berry_pie",
		() -> new DPieBlock(
			Modid.AND.loaded() ?
			() -> Modid.AND.item("source_berry_pie_slice") :
			DelightfulItems.SOURCE_BERRY_PIE_SLICE,
			Modid.AN.rl("source_berry_pie")
		));
	// Compat Pie Blocks
	public static final DeferredHolder<Block, DPieBlock> CHORUS_PIE = registerBlock(UnusualEndCompat.chorus_pie,
		() -> new DPieBlock(DelightfulItems.CHORUS_PIE_SLICE, Modid.UE.rl(UnusualEndCompat.chorus_pie)));
	public static final DeferredHolder<Block, DPieBlock> GLOOMGOURD_PIE = registerBlock("gloomgourd_pie",
		() -> new DPieBlock(DelightfulItems.GLOOMGOURD_PIE_SLICE, Modid.UG.rl("gloomgourd_pie")));
	public static final DeferredHolder<Block, DPieBlock> BLUEBERRY_PIE = registerBlock("blueberry_pie",
		() -> new DPieBlock(DelightfulItems.BLUEBERRY_PIE_SLICE, Modid.BWG.rl("blueberry_pie")));
	public static final DeferredHolder<Block, DPieBlock> GREEN_APPLE_PIE = registerBlock("green_apple_pie",
		() -> new DPieBlock(DelightfulItems.GREEN_APPLE_PIE_SLICE, Modid.BWG.rl("green_apple_pie")));
	public static final DeferredHolder<Block, DPieBlock> MULBERRY_PIE = registerBlock("mulberry_pie",
		() -> new DPieBlock(DelightfulItems.MULBERRY_PIE_SLICE, Modid.UA.rl("mulberry_pie")));
	public static final DeferredHolder<Block, DPieBlock> PASSION_FRUIT_TART = registerBlock("passion_fruit_tart",
		() -> new DPieBlock(DelightfulItems.PASSION_FRUIT_TART_SLICE, Modid.AT.rl("passion_fruit_tart")));
	public static final DeferredHolder<Block, DPieBlock> MUTTON_PIE = registerBlock("mutton_pie",
		() -> new DPieBlock(DelightfulItems.MUTTON_PIE_SLICE, Modid.WS.rl("mutton_pie")));
	public static final DeferredHolder<Block, Block> ACORN_SACK = registerBlock("acorn_sack",
		() -> new Block(SACK(MapColor.COLOR_BROWN)));
	public static final DeferredHolder<Block, Block> SALMONBERRY_ICE_CREAM_BLOCK = registerBlock("salmonberry_ice_cream_block",
		() -> new Block(DelightfulBlocks.copy(Blocks.SNOW_BLOCK).mapColor(MapColor.COLOR_ORANGE).strength(0.2F).sound(SoundType.SNOW)));
	public static final DeferredHolder<Block, Block> MATCHA_ICE_CREAM_BLOCK = registerBlock("matcha_ice_cream_block",
		() -> new Block(DelightfulBlocks.copy(Blocks.SNOW_BLOCK).mapColor(MapColor.COLOR_LIGHT_GREEN).strength(0.2F).sound(SoundType.SNOW)));
	public static final DeferredHolder<Block, Block> SOURCE_BERRY_ICE_CREAM_BLOCK = registerBlock("source_berry_ice_cream_block",
		() -> new Block(DelightfulBlocks.copy(Blocks.SNOW_BLOCK).mapColor(MapColor.COLOR_PURPLE).strength(0.2F).sound(SoundType.SNOW)));
	public static final DeferredHolder<Block, Block> SALMONBERRY_MILKSHAKE_CAULDRON = registerBlock("salmonberry_milkshake_cauldron",
		() -> new DelightfulMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			DelightfulCauldronInteractions.SALMONBERRY_MILKSHAKE :
			new CauldronInteraction.Dispatcher())
	);
	public static final DeferredHolder<Block, Block> MATCHA_MILKSHAKE_CAULDRON = registerBlock("matcha_milkshake_cauldron",
		() -> new DelightfulMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			DelightfulCauldronInteractions.MATCHA_MILKSHAKE :
			new CauldronInteraction.Dispatcher())
	);
	public static final DeferredHolder<Block, Block> SOURCE_BERRY_MILKSHAKE_CAULDRON = registerBlock("source_berry_milkshake_cauldron",
		() -> new DelightfulMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			DelightfulCauldronInteractions.SOURCE_BERRY_MILKSHAKE :
			new CauldronInteraction.Dispatcher())
	);
	public static final DeferredHolder<Block, Block> BLUEBERRY_SACK = registerBlock("blueberry_sack",
		() -> new Block(SACK(MapColor.TERRACOTTA_BLUE)));
	public static final DeferredHolder<Block, Block> MENDOSTEEN_CRATE = registerBlock("mendosteen_crate",
		() -> new Block(CRATE(MapColor.COLOR_LIGHT_GREEN)));
	public static final DeferredHolder<Block, Block> BASTION_FRUIT_CRATE = registerBlock("bastion_fruit_crate",
		() -> new Block(CRATE(MapColor.COLOR_PURPLE)));
	public static final DeferredHolder<Block, Block> FROSTAYA_CRATE = registerBlock("frostaya_crate",
		() -> new Block(CRATE(MapColor.COLOR_LIGHT_BLUE)));
	public static final DeferredHolder<Block, Block> BOMBEGRANATE_CRATE = registerBlock("bombegranate_crate",
		() -> new Block(CRATE(MapColor.COLOR_RED)));
	public static final DeferredHolder<Block, Block> GREEN_APPLE_CRATE = registerBlock("green_apple_crate",
		() -> new Block(CRATE(MapColor.COLOR_LIGHT_GREEN)));
	public static final DeferredHolder<Block, Block> YUCCA_FRUIT_CRATE = registerBlock("yucca_fruit_crate",
		() -> new Block(CRATE(MapColor.COLOR_LIGHT_GREEN)));
	public static final DeferredHolder<Block, Block> BAOBAB_FRUIT_CRATE = registerBlock("baobab_fruit_crate",
		() -> new Block(CRATE(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, Block> GLOW_JAM_COOKIE_TILES = registerBlock("glow_jam_cookie_tiles",
		() -> new Block(COOKIE(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, StairBlock> GLOW_JAM_COOKIE_TILE_STAIRS = registerBlock("glow_jam_cookie_tile_stairs",
		() -> new StairBlock(
			GLOW_JAM_COOKIE_TILES.get().defaultBlockState(),
			COOKIE(MapColor.COLOR_YELLOW)
		));
	public static final DeferredHolder<Block, SlabBlock> GLOW_JAM_COOKIE_TILE_SLAB = registerBlock("glow_jam_cookie_tile_slab",
		() -> new SlabBlock(COOKIE(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, WallBlock> GLOW_JAM_COOKIE_TILE_WALL = registerBlock("glow_jam_cookie_tile_wall",
		() -> new WallBlock(COOKIE(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, Block> SOURCE_BERRY_COOKIE_TILES = registerBlock("source_berry_cookie_tiles",
		() -> new Block(COOKIE(MapColor.COLOR_PURPLE)));
	public static final DeferredHolder<Block, StairBlock> SOURCE_BERRY_COOKIE_TILE_STAIRS = registerBlock("source_berry_cookie_tile_stairs",
		() -> new StairBlock(
			SOURCE_BERRY_COOKIE_TILES.get().defaultBlockState(),
			COOKIE(MapColor.COLOR_PURPLE)
		));
	public static final DeferredHolder<Block, SlabBlock> SOURCE_BERRY_COOKIE_TILE_SLAB = registerBlock("source_berry_cookie_tile_slab",
		() -> new SlabBlock(COOKIE(MapColor.COLOR_PURPLE)));
	public static final DeferredHolder<Block, WallBlock> SOURCE_BERRY_COOKIE_TILE_WALL = registerBlock("source_berry_cookie_tile_wall",
		() -> new WallBlock(COOKIE(MapColor.COLOR_PURPLE)));

	public static final DeferredHolder<Block, Block> STURGEON_ROE = registerBlock("sturgeon_roe_block", () ->
		
		new Block(DelightfulBlocks.props())
	);

	private static final ThreadLocal<ResourceKey<Block>> CURRENT = new ThreadLocal<>();

	public static <B extends Block> DeferredHolder<Block, B> registerBlock(String name, Supplier<B> block) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Util.rl(Delightful.MODID, name));
		return BLOCKS.register(name, () -> {
			CURRENT.set(key);
			try {
				return block.get();
			} finally {
				CURRENT.remove();
			}
		});
	}

	public static BlockBehaviour.Properties props() {
		return withId(BlockBehaviour.Properties.of());
	}

	public static BlockBehaviour.Properties copy(BlockBehaviour block) {
		return withId(BlockBehaviour.Properties.ofFullCopy(block));
	}

	public static BlockBehaviour.Properties legacyCopy(BlockBehaviour block) {
		return withId(BlockBehaviour.Properties.ofLegacyCopy(block));
	}

	private static BlockBehaviour.Properties withId(BlockBehaviour.Properties properties) {
		ResourceKey<Block> key = CURRENT.get();
		return key != null ? properties.setId(key) : properties;
	}

	public static void create(IEventBus bus) {
		BLOCKS.register(bus);
	}

	private static BlockBehaviour.Properties CRATE(MapColor color) {
		return copy(Blocks.OAK_PLANKS)
			.strength(2F, 3F)
			.sound(SoundType.WOOD)
			.mapColor(color);
	}

	private static BlockBehaviour.Properties SACK(MapColor color) {
		return copy(Blocks.WHITE_WOOL)
			.strength(0.5F)
			.sound(SoundType.WOOL)
			.mapColor(color);
	}

	private static BlockBehaviour.Properties COOKIE(MapColor color) {
		return DelightfulBlocks.props()
			.strength(2F, 3F)
			.sound(SoundType.WOOD)
			.mapColor(color);
	}
}
