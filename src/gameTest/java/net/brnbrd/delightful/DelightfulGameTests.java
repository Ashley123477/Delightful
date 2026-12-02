package net.brnbrd.delightful;

import net.brnbrd.delightful.common.block.DelightfulBlocks;
import java.util.List;
import vectorwing.farmersdelight.common.registry.ModItems;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.CraftingInput;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.block.SalmonberryBushBlock;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.common.item.knife.Knives;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import vectorwing.farmersdelight.common.block.entity.CabinetBlockEntity;

@GameTestHolder(Delightful.MODID)
@PrefixGameTestTemplate(false)
public class DelightfulGameTests {
	@GameTest(template = "empty")
	public static void wildCropGeneration(GameTestHelper helper) {
		var registries = helper.getLevel().registryAccess();
		var biomes = registries.registryOrThrow(Registries.BIOME);
		var placed = registries.registryOrThrow(Registries.PLACED_FEATURE);
		var configured = registries.registryOrThrow(Registries.CONFIGURED_FEATURE);
		String[] paths = {"patch_mini_melon", "patch_cantaloupe", "patch_salmonberries"};
		String[] biomeNames = {"plains", "beach", "forest"};
		Block[] crops = {DelightfulBlocks.MINI_MELON.get(), DelightfulBlocks.CANTALOUPE.get(), DelightfulBlocks.WILD_SALMONBERRIES.get()};
		for (int i = 0; i < paths.length; i++) {
			var feature = placed.get(Util.delight(paths[i]));
			var biome = biomes.get(Util.rl("minecraft", biomeNames[i]));
			helper.assertTrue(feature != null && biome.getGenerationSettings().hasFeature(feature),
				"Wild crop missing from biome generation: " + paths[i]);
			for (int x = 0; x < 5; x++) {
				for (int z = 0; z < 5; z++) {
					helper.setBlock(new BlockPos(x, 1, z), i == 1 ? Blocks.SAND : Blocks.GRASS_BLOCK);
					helper.setBlock(new BlockPos(x, 2, z), Blocks.AIR);
				}
			}
			var patch = configured.get(Util.delight(paths[i]));
			var random = RandomSource.create(42);
			for (int attempt = 0; attempt < 16; attempt++) {
				patch.place(helper.getLevel(), helper.getLevel().getChunkSource().getGenerator(), random, helper.absolutePos(new BlockPos(2, 2, 2)));
			}
			boolean found = false;
			for (int x = 0; x < 5; x++) {
				for (int z = 0; z < 5; z++) found |= helper.getBlockState(new BlockPos(x, 2, z)).is(crops[i]);
			}
			helper.assertTrue(found, "Wild crop feature placed no fruit: " + paths[i]);
		}
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void cabinetPlacementAndInventory(GameTestHelper helper) {
		int x = 1;
		for (var block : new Block[]{DelightfulBlocks.QUARTZ_CABINET.get(), DelightfulBlocks.BASALT_CABINET.get()}) {
			BlockPos pos = new BlockPos(x++, 1, 1);
			helper.setBlock(pos, block);
			var entity = helper.getBlockEntity(pos);
			helper.assertTrue(entity instanceof CabinetBlockEntity, "Cabinet block entity missing");
			var cabinet = (CabinetBlockEntity) entity;
			cabinet.setItem(0, new ItemStack(Items.APPLE, 7));
			var tag = cabinet.saveWithFullMetadata(helper.getLevel().registryAccess());
			var restored = BlockEntity.loadStatic(helper.absolutePos(pos), helper.getBlockState(pos), tag, helper.getLevel().registryAccess());
			helper.assertTrue(restored instanceof CabinetBlockEntity, "Cabinet failed to reload");
			var restoredCabinet = (CabinetBlockEntity) restored;
			helper.assertTrue(restoredCabinet.getContainerSize() == 27 && restoredCabinet.getItem(0).is(Items.APPLE) && restoredCabinet.getItem(0).getCount() == 7,
				"Cabinet inventory lost on reload");
		}
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void botaniaKnives(GameTestHelper helper) {
		if (Modid.BTA.loaded()) BotaniaGameChecks.check(helper);
		helper.succeed();
	}

	// Additional Additions 10.x (1.21.1) makes rose gold tools from an iron tool and a rose gold ingot.
	@GameTest(template = "empty")
	public static void roseGoldKnife(GameTestHelper helper) {
		boolean aa = Modid.AA.loaded();
		var level = helper.getLevel();
		helper.assertTrue(((DKnifeItem) Knives.ROSE_GOLD.get()).enabled() == aa, "Rose gold knife enabled state wrong");
		helper.assertTrue(level.getRecipeManager().byKey(Util.delight("knives/rose_gold_knife")).isPresent() == aa,
			"Rose gold knife recipe state wrong");
		if (aa) {
			var input = CraftingInput.of(2, 1, List.of(
				new ItemStack(ModItems.IRON_KNIFE.get()),
				new ItemStack(BuiltInRegistries.ITEM.get(Modid.AA.rl("rose_gold_ingot")))));
			var result = level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
				.map(r -> r.value().assemble(input, level.registryAccess()));
			helper.assertTrue(result.isPresent() && result.get().is(Knives.ROSE_GOLD.get()),
				"Iron knife + rose gold ingot does not craft the rose gold knife");
		}
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void registries(GameTestHelper helper) {
		DelightfulItems.ITEMS.getEntries().forEach(item -> {
			helper.assertTrue(item.isBound(), "Unbound item: " + item.getId());
			helper.assertTrue(BuiltInRegistries.ITEM.getKey(item.get()).equals(item.getId()), "Wrong item ID: " + item.getId());
		});
		DelightfulBlocks.BLOCKS.getEntries().forEach(block -> {
			helper.assertTrue(block.isBound(), "Unbound block: " + block.getId());
			helper.assertTrue(!block.get().getStateDefinition().getPossibleStates().isEmpty(), "Missing states: " + block.getId());
		});
		helper.assertTrue(BuiltInRegistries.ITEM.get(Util.delight("aged_fish_roe")) == DelightfulItems.AGED_ROE.get(),
			"Legacy roe alias missing");
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void foodsAndKnives(GameTestHelper helper) {
		ItemStack acorn = new ItemStack(DelightfulItems.ROASTED_ACORN.get());
		helper.assertTrue(acorn.getFoodProperties(null).nutrition() == 4, "Roasted acorn nutrition changed");
		helper.assertTrue(new ItemStack(DelightfulItems.RAW_GOAT.get()).is(ItemTags.WOLF_FOOD), "Goat meat should still feed wolves");
		ItemStack knife = new ItemStack(Knives.BONE.get());
		helper.assertTrue(knife.getMaxDamage() == 190, "Bone knife durability changed");
		helper.assertTrue(knife.getAttributeModifiers().modifiers().stream()
			.anyMatch(entry -> entry.attribute().equals(Attributes.ATTACK_DAMAGE) && entry.modifier().amount() > 0), "Knife damage missing");
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void recipesAndPieMixin(GameTestHelper helper) {
		for (String path : new String[]{"smelting/cactus_steak", "cutting/cantaloupe", "cutting/salmonberry_pie",
			"cutting/cactus_steak", "food/cooking/cactus_chili", "food/cooking/matcha_latte", "food/cooking/nut_milk_from_water_bottle"}) {
			helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.delight(path)).isPresent(), "Missing recipe: " + path);
		}
		helper.assertTrue(new ItemStack(Knives.BONE.get()).is(TagKey.create(Registries.ITEM, Util.rl("c", "tools/knife"))),
			"Knife missing common tool tag");
		helper.assertTrue(new ItemStack(Items.PUMPKIN_PIE).getFoodProperties(null) == null, "Whole pies should be placed rather than eaten");
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void salmonberryHarvest(GameTestHelper helper) {
		BlockPos pos = new BlockPos(2, 2, 2);
		helper.setBlock(pos.below(), Blocks.DIRT);
		SalmonberryBushBlock bush = (SalmonberryBushBlock) DelightfulBlocks.SALMONBERRY_BUSH.get();
		helper.setBlock(pos, bush.defaultBlockState().setValue(SalmonberryBushBlock.AGE, SalmonberryBushBlock.MAX_AGE));
		var player = helper.makeMockPlayer(GameType.SURVIVAL);
		BlockPos absolute = helper.absolutePos(pos);
		bush.interact(helper.getBlockState(pos), helper.getLevel(), absolute, player, InteractionHand.MAIN_HAND,
			new BlockHitResult(Vec3.atCenterOf(absolute), Direction.UP, absolute, false));
		helper.assertTrue(helper.getBlockState(pos).getValue(SalmonberryBushBlock.AGE) == 1, "Harvest should reset bush growth");
		helper.assertItemEntityPresent(DelightfulItems.SALMONBERRIES.get(), pos, 2);
		helper.succeed();
	}

	@GameTest(template = "empty")
	public static void integrationKnifeAttributes(GameTestHelper helper) {
		if (Modid.AE.loaded()) {
			ItemStack zanite = new ItemStack(Knives.ZANITE.get());
			double fresh = damage(zanite);
			zanite.setDamageValue(zanite.getMaxDamage() - 1);
			helper.assertTrue(damage(zanite) > fresh, "Worn zanite knife should gain damage");
		}
		if (Modid.UG.loaded()) {
			helper.assertTrue(((DKnifeItem) Knives.UTHERIUM.get()).enabled(), "Utherium knife should enable with Undergarden");
		}
		if (Modid.DA.loaded()) {
			ItemStack skyjade = new ItemStack(Knives.SKYJADE.get());
			helper.assertTrue(((DKnifeItem) skyjade.getItem()).enabled(), "Skyjade knife should enable with Deep Aether");
			double fresh = damage(skyjade);
			skyjade.setDamageValue(skyjade.getMaxDamage() - 1);
			helper.assertTrue(fresh > damage(skyjade), "Fresh skyjade knife should have its damage bonus");
		}
		if (Modid.CRE.loaded() && Modid.BC.loaded()) requireRecipe(helper, "integration/create/filling/ender_nectar");
		if (Modid.BC.loaded()) {
			requireRecipe(helper, "integration/brewinandchewin/fermenting/ender_nectar_from_matcha_latte");
			requireRecipe(helper, "integration/brewinandchewin/pouring/matcha_latte");
		}
		if (ModList.get().isLoaded("immersiveengineering")) requireRecipe(helper, "integration/immersiveengineering/cloche/cantaloupe");
		helper.succeed();
	}

	private static void requireRecipe(GameTestHelper helper, String path) {
		helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.delight(path)).isPresent(), "Integration recipe missing: " + path);
	}

	private static double damage(ItemStack stack) {
		return stack.getAttributeModifiers().modifiers().stream()
			.filter(entry -> entry.attribute().equals(Attributes.ATTACK_DAMAGE))
			.mapToDouble(entry -> entry.modifier().amount()).sum();
	}
}
