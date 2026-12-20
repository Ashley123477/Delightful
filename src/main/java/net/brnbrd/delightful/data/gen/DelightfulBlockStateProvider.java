package net.brnbrd.delightful.data.gen;

import com.mojang.math.Quadrant;
import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.block.*;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;
import net.neoforged.neoforge.client.model.generators.template.FaceBuilder;
import net.neoforged.neoforge.client.model.generators.template.ElementBuilder;
import net.neoforged.neoforge.registries.DeferredHolder;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class DelightfulBlockStateProvider extends ModelProvider {
	// These are in src/main/resources
	private static final List<String> HANDWRITTEN = List.of(
		"baklava",
		"matcha_milkshake_cauldron",
		"salmonberry_milkshake_cauldron",
		"source_berry_milkshake_cauldron"
	);
	private static final TextureSlot INNER = TextureSlot.create("inner");
	private final Set<Identifier> createdModels = new HashSet<>();
	private Consumer<net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator> blockStateOutput;
	private BiConsumer<Identifier, ModelInstance> modelOutput;

	public DelightfulBlockStateProvider(PackOutput output) {
		super(output, Delightful.MODID);
	}

	@Override
	protected Stream<? extends Holder<Block>> getKnownBlocks() {
		return super.getKnownBlocks().filter(h -> !HANDWRITTEN.contains(h.getKey().identifier().getPath()));
	}

	@Override
	protected Stream<? extends Holder<Item>> getKnownItems() {
		return Stream.empty();
	}

	@Override
	public String getName() {
		return "Block States - " + Delightful.MODID;
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		this.createdModels.clear();
		this.blockStateOutput = blockModels.blockStateOutput;
		this.modelOutput = blockModels.modelOutput;

		this.wildCropBlock(DelightfulBlocks.WILD_SALMONBERRIES.get());
		this.stageBlock(DelightfulBlocks.SALMONBERRY_BUSH.get(), SalmonberryBushBlock.AGE);
		this.existingStageBlock(DelightfulBlocks.CANTALOUPE_PLANT.get(), CantaloupePlantBlock.AGE);
		this.sackBlock(DelightfulBlocks.SALMONBERRY_SACK.get(), "salmonberry");
		this.sackBlock(DelightfulBlocks.ACORN_SACK.get(), "acorn");
		this.miniBlock(DelightfulBlocks.CANTALOUPE.get(),
				this.resourceBlock("cantaloupe_side_small"), this.resourceBlock("cantaloupe_top"));
		this.miniBlock(DelightfulBlocks.MINI_MELON.get(),
				Modid.MC.rl("block/melon_side"), Modid.MC.rl("block/melon_top"));
		this.slicedMiniBlock((SlicedMiniMelonBlock) DelightfulBlocks.SLICED_MINI_MELON.get(),
				"melon", Modid.MC.rl("block/melon_side"), Modid.MC.rl("block/melon_top"));
		this.slicedMiniBlock((SlicedMiniMelonBlock) DelightfulBlocks.SLICED_CANTALOUPE.get(),
				"cantaloupe", this.resourceBlock("cantaloupe_side_small"), this.resourceBlock("cantaloupe_top"));
		this.bigSlicedMelonBlock(DelightfulBlocks.SLICED_MELON.get(),
				this.resourceBlock("melon_inside_rind"), Modid.MC.rl("block/melon_side"), Modid.MC.rl("block/melon_top"));
		this.bigSlicedMelonBlock(DelightfulBlocks.SLICED_PUMPKIN.get(),
				this.resourceBlock("pumpkin_inside_rind"), Modid.MC.rl("block/pumpkin_side"), Modid.MC.rl("block/pumpkin_top"));
		this.bigSlicedMelonBlock(DelightfulBlocks.SLICED_GLOOMGOURD.get(),
				this.resourceBlock("gloomgourd_inside_rind"), Identifier.withDefaultNamespace("block/pumpkin_side"), Identifier.withDefaultNamespace("block/pumpkin_top"));
		// Real textures are in builtin/undergarden
		this.pieBlock(DelightfulBlocks.SALMONBERRY_PIE);
		this.pieBlock(DelightfulBlocks.SOURCE_BERRY_PIE);
		this.pieBlock(DelightfulBlocks.GLOOMGOURD_PIE);
		this.pieBlock(DelightfulBlocks.GREEN_APPLE_PIE);
		this.pieBlock(DelightfulBlocks.BLUEBERRY_PIE);
		this.pieBlock(DelightfulBlocks.CHORUS_PIE);
		this.pieBlock(DelightfulBlocks.MULBERRY_PIE);
		this.pieBlock(DelightfulBlocks.PASSION_FRUIT_TART);
		this.pieBlock(DelightfulBlocks.MUTTON_PIE);
		this.cabinet(DelightfulBlocks.BASALT_CABINET.get());
		this.cabinet(DelightfulBlocks.QUARTZ_CABINET.get());
		this.simpleBlock(DelightfulBlocks.SALMONBERRY_ICE_CREAM_BLOCK.get());
		this.simpleBlock(DelightfulBlocks.MATCHA_ICE_CREAM_BLOCK.get());
		this.simpleBlock(DelightfulBlocks.SOURCE_BERRY_ICE_CREAM_BLOCK.get());
		this.sackBlock(DelightfulBlocks.BLUEBERRY_SACK.get(), "blueberry");
		this.crateBlock(DelightfulBlocks.MENDOSTEEN_CRATE.get(), "mendosteen", false);
		this.crateBlock(DelightfulBlocks.BASTION_FRUIT_CRATE.get(), "bastion_fruit", false);
		this.crateBlock(DelightfulBlocks.FROSTAYA_CRATE.get(), "frostaya", false);
		this.crateBlock(DelightfulBlocks.BOMBEGRANATE_CRATE.get(), "bombegranate", false);
		this.crateBlock(DelightfulBlocks.GREEN_APPLE_CRATE.get(), "green_apple", true);
		this.crateBlock(DelightfulBlocks.YUCCA_FRUIT_CRATE.get(), "yucca_fruit", false);
		this.crateBlock(DelightfulBlocks.BAOBAB_FRUIT_CRATE.get(), "baobab_fruit", false);
		this.feastBlock((FeastBlock) DelightfulBlocks.STUFFED_CANTALOUPE_BLOCK.get());
		this.simpleBlock(DelightfulBlocks.GLOW_JAM_COOKIE_TILES.get());
		this.tileFamily(DelightfulBlocks.GLOW_JAM_COOKIE_TILES.get(), DelightfulBlocks.GLOW_JAM_COOKIE_TILE_STAIRS.get(),
			DelightfulBlocks.GLOW_JAM_COOKIE_TILE_SLAB.get(), DelightfulBlocks.GLOW_JAM_COOKIE_TILE_WALL.get());
		this.simpleBlock(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILES.get());
		this.tileFamily(DelightfulBlocks.SOURCE_BERRY_COOKIE_TILES.get(), DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_STAIRS.get(),
			DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_SLAB.get(), DelightfulBlocks.SOURCE_BERRY_COOKIE_TILE_WALL.get());
		this.roeBlock(DelightfulBlocks.STURGEON_ROE.get());
	}

	// Adapted from: https://github.com/vectorwing/FarmersDelight/blob/1.19/src/main/java/vectorwing/farmersdelight/data/BlockStates.java
	public void stageBlock(Block block, IntegerProperty ageProperty) {
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(ageProperty).generate(age -> {
				String stageName = Util.name(block) + "_stage" + age;
				return BlockModelGenerators.plainVariant(this.createModel(this.resourceBlock(stageName), ModelTemplates.CROSS,
					TextureMapping.cross(this.texture(this.resourceBlock(stageName)))));
			})));
	}

	// Adapted from: https://github.com/vectorwing/FarmersDelight/blob/1.19/src/main/java/vectorwing/farmersdelight/data/BlockStates.java
	public void feastBlock(FeastBlock block) {
		String name = Util.name(block);
		IntegerProperty servingsProperty = block.getServingsProperty();
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(FeastBlock.FACING, servingsProperty).generate((facing, servings) -> {
				String suffix = "_stage" + (block.getMaxServings() - servings);
				if (servings == 0) {
					suffix = block.hasLeftovers ? "_leftover" : "_stage" + (servingsProperty.getPossibleValues().size() - 2);
				}
				return this.rotated(this.resourceBlock(name + suffix), facing);
			})));
	}

	public void existingStageBlock(Block block, IntegerProperty ageProperty) {
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(ageProperty).generate(age ->
				BlockModelGenerators.plainVariant(this.resourceBlock(Util.name(block) + "_stage" + age)))));
	}

	public void sackBlock(Block block, String cropName) {
		this.simpleBlock(block, this.cubeBottomTop(block,
			this.resourceBlock(cropName + "_sack"),
			this.resourceBlock(cropName + "_sack_bottom"),
			this.resourceBlock(cropName + "_sack_top")));
	}

	public void crateBlock(Block block, String cropName, boolean customBottom) {
		this.simpleBlock(block, this.cubeBottomTop(block,
			this.resourceBlock(cropName + "_crate_side"),
			customBottom ?
				this.resourceBlock(cropName + "_crate_bottom") :
				Util.rl(FarmersDelight.MODID, "block/crate_bottom"),
			this.resourceBlock(cropName + "_crate_top")));
	}

	public void wildCropBlock(Block block) {
		this.simpleBlock(block, this.createModel(this.blockLocation(block), ModelTemplates.CROSS,
			TextureMapping.cross(this.texture(this.resourceBlock(Util.name(block))))));
	}

	public void cabinet(Block block) {
		String path = Util.name(block);
		String type = path.replace("_cabinet", Util.EMPTY_STR).trim();
		Identifier closed = this.cabinetModel(path, type, Util.EMPTY_STR);
		Identifier open = this.cabinetModel(path, type, "_open");
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(CabinetBlock.FACING, CabinetBlock.OPEN).generate((facing, opened) ->
				this.rotated(opened ? open : closed, facing))));
	}

	private Identifier cabinetModel(String path, String type, String suffix) {
		TextureMapping mapping = new TextureMapping()
			.put(TextureSlot.SIDE, this.texture(this.resourceBlock(type + "_cabinet_side")))
			.put(TextureSlot.FRONT, this.texture(this.resourceBlock(type + "_cabinet_front" + suffix)))
			.put(TextureSlot.BOTTOM, this.texture(this.resourceBlock(type + "_cabinet_bottom")))
			.put(TextureSlot.TOP, this.texture(this.resourceBlock(type + "_cabinet_top")));
		return this.createModel(this.resourceBlock(path + suffix), ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM, mapping);
	}

	public void miniBlock(Block block, Identifier side, Identifier top) {
		ExtendedModelTemplateBuilder builder = ExtendedModelTemplateBuilder.builder()
			.requiredTextureSlot(TextureSlot.SIDE)
			.requiredTextureSlot(TextureSlot.TOP)
			.requiredTextureSlot(TextureSlot.PARTICLE)
			.ambientOcclusion(false)
			.element(e -> {
				e.from(3f, 0f, 3f).to(13f, 10f, 13f);
				sideFaces(e);
				e.face(Direction.UP, f -> f.texture(TextureSlot.TOP));
				e.face(Direction.DOWN, f -> f.texture(TextureSlot.TOP));
			});
		miniTransforms(builder);
		this.simpleBlock(block, this.createModel(this.blockLocation(block), builder.build(), new TextureMapping()
			.put(TextureSlot.SIDE, this.texture(side))
			.put(TextureSlot.TOP, this.texture(top))
			.put(TextureSlot.PARTICLE, this.texture(side))));
	}

	public void bigSlicedMelonBlock(Block block, Identifier inside, Identifier side, Identifier top) {
		if (block instanceof ISliceable slice) {
			String name = Util.name(block);
			this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
				.with(PropertyDispatch.initial(slice.getBitesProperty()).generate(bites -> {
					ExtendedModelTemplateBuilder builder = ExtendedModelTemplateBuilder.builder()
						.requiredTextureSlot(TextureSlot.INSIDE)
						.requiredTextureSlot(TextureSlot.SIDE)
						.requiredTextureSlot(TextureSlot.TOP)
						.requiredTextureSlot(TextureSlot.PARTICLE)
						.ambientOcclusion(false)
						.element(e -> {
							e.from(0f, 0f, 0f).to(16f, slice.getHeight(bites), 16f);
							sideFaces(e);
							e.face(Direction.UP, f -> f.texture(TextureSlot.INSIDE));
							e.face(Direction.DOWN, f -> f.texture(TextureSlot.TOP));
						});
					return BlockModelGenerators.plainVariant(this.createModel(this.resourceBlock(name + "_bite" + bites), builder.build(),
						new TextureMapping()
							.put(TextureSlot.INSIDE, this.texture(inside))
							.put(TextureSlot.SIDE, this.texture(side))
							.put(TextureSlot.TOP, this.texture(top))
							.put(TextureSlot.PARTICLE, this.texture(side))));
				})));
		}
	}

	public void slicedMiniBlock(SlicedMiniMelonBlock block, String alias, Identifier side, Identifier top) {
		String name = Util.name(block);
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(block.getBitesProperty()).generate(bites -> {
				ExtendedModelTemplateBuilder builder = ExtendedModelTemplateBuilder.builder()
					.requiredTextureSlot(TextureSlot.INSIDE)
					.requiredTextureSlot(TextureSlot.SIDE)
					.requiredTextureSlot(TextureSlot.TOP)
					.requiredTextureSlot(TextureSlot.PARTICLE)
					.ambientOcclusion(false)
					.element(e -> {
						e.from(3f, 0f, 3f).to(13f, block.getHeight(bites), 13f);
						sideFaces(e);
						e.face(Direction.UP, f -> f.uvs(3f, 6f, 13f, 16f).texture(TextureSlot.INSIDE));
						e.face(Direction.DOWN, f -> f.texture(TextureSlot.TOP));
					});
				miniTransforms(builder);
				return BlockModelGenerators.plainVariant(this.createModel(this.resourceBlock(name + "_bite" + bites), builder.build(),
					new TextureMapping()
						.put(TextureSlot.INSIDE, this.texture(this.resourceBlock(alias + "_inside_small")))
						.put(TextureSlot.SIDE, this.texture(side))
						.put(TextureSlot.TOP, this.texture(top))
						.put(TextureSlot.PARTICLE, this.texture(side))));
			})));
	}

	private static void sideFaces(ElementBuilder e) {
		Consumer<FaceBuilder> side = f -> f.texture(TextureSlot.SIDE);
		e.face(Direction.NORTH, side);
		e.face(Direction.EAST, side);
		e.face(Direction.SOUTH, side);
		e.face(Direction.WEST, side);
	}

	private static void miniTransforms(ExtendedModelTemplateBuilder builder) {
		builder
			.transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, t -> t.rotation(75f, 45f, 0f).translation(0f, 2.5f, 0f).scale(0.375f, 0.375f, 0.375f))
			.transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, t -> t.rotation(75f, 45f, 0f).translation(0f, 2.5f, 0f).scale(0.375f, 0.375f, 0.375f))
			.transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, t -> t.rotation(0f, 45f, 0f).scale(0.4f, 0.4f, 0.4f))
			.transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, t -> t.rotation(0f, 225f, 0f).scale(0.4f, 0.4f, 0.4f))
			.transform(ItemDisplayContext.GROUND, t -> t.translation(0f, 3f, 0f).scale(0.25f, 0.25f, 0.25f))
			.transform(ItemDisplayContext.GUI, t -> t.rotation(30f, 225f, 0f).scale(0.625f, 0.625f, 0.625f))
			.transform(ItemDisplayContext.HEAD, t -> t.translation(0f, 14.25f, 0f))
			.transform(ItemDisplayContext.FIXED, t -> t.scale(0.5f, 0.5f, 0.5f));
	}

	// Adapted from: https://github.com/vectorwing/FarmersDelight/blob/1.19/src/main/java/vectorwing/farmersdelight/data/BlockStates.java
	public void pieBlock(DeferredHolder<? extends Block, ? extends Block> holder) {
		Block block = holder.get();
		String name = Util.name(block);
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(PieBlock.BITES, PieBlock.FACING).generate((bites, facing) -> {
				String suffix = bites > 0 ? "_slice" + bites : Util.EMPTY_STR;
				TextureMapping mapping = new TextureMapping()
					.put(TextureSlot.TOP, this.texture(this.resourceBlock(name + "_top")))
					.put(TextureSlot.BOTTOM, this.texture(this.resourceBlock(name + "_bottom")))
					.put(TextureSlot.SIDE, this.texture(this.resourceBlock(name + "_side")))
					.put(TextureSlot.PARTICLE, this.texture(this.resourceBlock(name + "_top")));
				ModelTemplate template = bites > 0 ?
					template(Util.rl(FarmersDelight.MODID, "block/template_pie" + suffix), TextureSlot.BOTTOM, INNER, TextureSlot.PARTICLE, TextureSlot.SIDE, TextureSlot.TOP) :
					template(Util.rl(FarmersDelight.MODID, "block/template_pie"), TextureSlot.BOTTOM, TextureSlot.PARTICLE, TextureSlot.SIDE, TextureSlot.TOP);
				if (bites > 0) {
					mapping.put(INNER, this.texture(this.resourceBlock(name + "_inner")));
				}
				return this.rotated(this.createModel(this.resourceBlock("template_" + name + suffix), template, mapping), facing);
			})));
	}

	private void roeBlock(Block block) {
		String name = Util.name(block);
		this.simpleBlock(block, this.createModel(this.blockLocation(block),
			template(vanillaBlock("frogspawn"), TextureSlot.PARTICLE, TextureSlot.TEXTURE),
			new TextureMapping()
				.put(TextureSlot.PARTICLE, this.texture(this.resourceBlock(name)))
				.put(TextureSlot.TEXTURE, this.texture(this.resourceBlock(name)))));
	}

	private void tileFamily(Block base, Block stairs, Block slab, Block wall) {
		Identifier full = this.blockLocation(base);
		Material tex = this.texture(full);
		TextureMapping mapping = new TextureMapping()
			.put(TextureSlot.BOTTOM, tex)
			.put(TextureSlot.TOP, tex)
			.put(TextureSlot.SIDE, tex)
			.put(TextureSlot.WALL, tex);
		this.blockStateOutput.accept(BlockModelGenerators.createStairs(stairs,
			BlockModelGenerators.plainVariant(ModelTemplates.STAIRS_INNER.create(stairs, mapping, this.modelOutput)),
			BlockModelGenerators.plainVariant(ModelTemplates.STAIRS_STRAIGHT.create(stairs, mapping, this.modelOutput)),
			BlockModelGenerators.plainVariant(ModelTemplates.STAIRS_OUTER.create(stairs, mapping, this.modelOutput))));
		this.blockStateOutput.accept(BlockModelGenerators.createSlab(slab,
			BlockModelGenerators.plainVariant(ModelTemplates.SLAB_BOTTOM.create(slab, mapping, this.modelOutput)),
			BlockModelGenerators.plainVariant(ModelTemplates.SLAB_TOP.create(slab, mapping, this.modelOutput)),
			BlockModelGenerators.plainVariant(full)));
		this.blockStateOutput.accept(BlockModelGenerators.createWall(wall,
			BlockModelGenerators.plainVariant(ModelTemplates.WALL_POST.create(wall, mapping, this.modelOutput)),
			BlockModelGenerators.plainVariant(ModelTemplates.WALL_LOW_SIDE.create(wall, mapping, this.modelOutput)),
			BlockModelGenerators.plainVariant(ModelTemplates.WALL_TALL_SIDE.create(wall, mapping, this.modelOutput))));
	}

	private void simpleBlock(Block block) {
		this.simpleBlock(block, this.createModel(this.blockLocation(block), ModelTemplates.CUBE_ALL,
			TextureMapping.cube(this.texture(this.blockLocation(block)))));
	}

	private void simpleBlock(Block block, Identifier model) {
		this.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(model)));
	}

	private Identifier cubeBottomTop(Block block, Identifier side, Identifier bottom, Identifier top) {
		return this.createModel(this.blockLocation(block), ModelTemplates.CUBE_BOTTOM_TOP, new TextureMapping()
			.put(TextureSlot.SIDE, this.texture(side))
			.put(TextureSlot.BOTTOM, this.texture(bottom))
			.put(TextureSlot.TOP, this.texture(top)));
	}

	private MultiVariant rotated(Identifier model, Direction facing) {
		return BlockModelGenerators.variant(BlockModelGenerators.plainModel(model).withYRot(quadrant((int) facing.toYRot() + 180)));
	}

	private Identifier createModel(Identifier target, ModelTemplate template, TextureMapping mapping) {
		if (this.createdModels.add(target)) {
			template.create(target, mapping, this.modelOutput);
		}
		return target;
	}

	private static ModelTemplate template(Identifier parent, TextureSlot... slots) {
		return new ModelTemplate(Optional.of(parent), Optional.empty(), slots);
	}

	private static Quadrant quadrant(int degrees) {
		return switch (((degrees % 360) + 360) % 360) {
			case 90 -> Quadrant.R90;
			case 180 -> Quadrant.R180;
			case 270 -> Quadrant.R270;
			default -> Quadrant.R0;
		};
	}

	private Identifier blockLocation(Block block) {
		return ModelLocationUtils.getModelLocation(block);
	}

	private Material texture(Identifier id) {
		return new Material(id);
	}

	public Identifier resourceBlock(String path) {
		return Util.delight("block/" + path);
	}

	public static Identifier vanillaBlock(String path) {
		return Modid.MC.rl("block/" + path);
	}
}
