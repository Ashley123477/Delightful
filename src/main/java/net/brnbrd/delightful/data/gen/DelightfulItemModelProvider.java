package net.brnbrd.delightful.data.gen;

import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.common.item.knife.Knives;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBlock;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

public class DelightfulItemModelProvider extends ModelProvider {
	private static final List<Identifier> HANDHELD = List.of(
		DelightfulItems.MARSHMALLOW_STICK.getId(),
		DelightfulItems.COOKED_MARSHMALLOW_STICK.getId(),
		DelightfulItems.ROCK_CANDY.getId()
	);
	private static final List<Identifier> FLAT_BLOCKS = List.of(
		DelightfulItems.WILD_SALMONBERRIES.getId(),
		DelightfulItems.STUFFED_CANTALOUPE_BLOCK.getId()
	);
	private static final List<Identifier> ITEM_BLOCKS = List.of(
		DelightfulItems.SALMONBERRY_PIE.getId(),
		DelightfulItems.BAKLAVA.getId(),
		DelightfulItems.STURGEON_ROE.getId()
	);
	private static final List<Identifier> EMISSIVE = List.of(
		Knives.FIERY.getId()
	);
	private ItemModelOutput itemModelOutput;
	private BiConsumer<Identifier, ModelInstance> modelOutput;

	public DelightfulItemModelProvider(PackOutput output) {
		super(output, Delightful.MODID);
	}

	@Override
	protected Stream<? extends Holder<Block>> getKnownBlocks() {
		return Stream.empty();
	}

	@Override
	public String getName() {
		return "Item Models - " + Delightful.MODID;
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		this.itemModelOutput = itemModels.itemModelOutput;
		this.modelOutput = itemModels.modelOutput;
		for (DeferredHolder<Item, ? extends Item> entry : DelightfulItems.ITEMS.getEntries()) {
			Identifier id = entry.getId();
			Item item = entry.get();
			String path = id.getPath();
			if (DelightfulItems.NO_GEN.contains(id)) {
				this.parented(item, Util.delight("block/template_" + path.substring("debug_".length())));
			} else if (path.startsWith("strong_")) {
				this.flat(item, ModelTemplates.FLAT_ITEM, Util.delight("item/" + path.replace("strong_", "")));
			} else if (path.startsWith("long_")) {
				this.flat(item, ModelTemplates.FLAT_ITEM, Util.delight("item/" + path.replace("long_", "")));
			} else if (EMISSIVE.contains(id)) {
				this.flat(item, ExtendedModelTemplateBuilder.of(ModelTemplates.FLAT_HANDHELD_ITEM)
					.guiLight(UnbakedModel.GuiLight.FRONT).build(), Util.delight("item/" + path));
			} else if (HANDHELD.contains(id) || item instanceof DKnifeItem) {
				this.flat(item, ModelTemplates.FLAT_HANDHELD_ITEM, Util.delight("item/" + path));
			} else if (FLAT_BLOCKS.contains(id)) {
				this.flat(item, ModelTemplates.FLAT_ITEM, Identifier.fromNamespaceAndPath(id.getNamespace(), "block/" + path));
			} else if (item instanceof BlockItem b && isOwnBlock(b, id) && !ITEM_BLOCKS.contains(id)) {
				if (b.getBlock() instanceof WallBlock) {
					this.clientItem(item, ModelTemplates.WALL_INVENTORY.create(ModelLocationUtils.getModelLocation(item),
						TextureMapping.singleSlot(TextureSlot.WALL, new Material(Util.rl(id.getNamespace(), "block/" + path.replace("_wall", "s")))),
						this.modelOutput));
				} else {
					this.parented(item, Util.rl(Delightful.MODID, "block/" + path));
				}
			} else {
				this.flat(item, ModelTemplates.FLAT_ITEM, Util.delight("item/" + path));
			}
		}
	}

	// False for seeds and berries
	private static boolean isOwnBlock(BlockItem item, Identifier id) {
		return BuiltInRegistries.BLOCK.getKey(item.getBlock()).equals(id);
	}

	private void parented(Item item, Identifier parent) {
		this.clientItem(item, new ModelTemplate(Optional.of(parent), Optional.empty())
			.create(ModelLocationUtils.getModelLocation(item), new TextureMapping(), this.modelOutput));
	}

	private void flat(Item item, ModelTemplate template, Identifier texture) {
		this.clientItem(item, template.create(ModelLocationUtils.getModelLocation(item),
			TextureMapping.singleSlot(TextureSlot.LAYER0, new Material(texture)), this.modelOutput));
	}

	private void clientItem(Item item, Identifier model) {
		this.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
	}
}
