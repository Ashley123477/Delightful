package net.brnbrd.delightful;

import java.util.List;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.neoforged.neoforge.items.ItemStackHandler;

@GameTestHolder("delightful_recipe_tags")
@PrefixGameTestTemplate(false)
public class SeedRecipeGameTests {
    @GameTest(template = "empty")
    public static void seedFoodTagExcludesWholeCrops(GameTestHelper helper) {
        for (var seed : List.of(Items.WHEAT_SEEDS, Items.BEETROOT_SEEDS, Items.PUMPKIN_SEEDS, Items.MELON_SEEDS,
            item("farmersdelight:cabbage_seeds"), item("farmersdelight:tomato_seeds"),
            DelightfulItems.SALMONBERRY_PIPS.get(), DelightfulItems.CANTALOUPE_SEEDS.get())) {
            helper.assertTrue(seed != Items.AIR && stack(seed).is(seeds()), "Actual seed lost its food tag: " + seed);
        }
        for (var crop : List.of(Items.CARROT, Items.POTATO, DelightfulItems.SALMONBERRIES.get())) {
            helper.assertTrue(!stack(crop).is(seeds()), "Whole crop incorrectly classified as seeds: " + crop);
        }
        if (Boolean.getBoolean("delightful.fdSubstitutionTest")) {
            helper.assertTrue(stack(DelightfulItems.SALMONBERRIES.get()).is(ItemTags.VILLAGER_PLANTABLE_SEEDS),
                "Missing synthetic plantable-crop fixture");
        }
        if (ModList.get().isLoaded("hearthandharvest")) {
            for (String name : List.of("red_grapes", "green_grapes")) {
                var grapes = stack(item("hearthandharvest:" + name));
                helper.assertTrue(!grapes.isEmpty() && grapes.is(ItemTags.VILLAGER_PLANTABLE_SEEDS), "Grapes lost plantability: " + name);
                helper.assertTrue(!grapes.is(seeds()), "Grapes still qualify for seed oil: " + name);
                var oil = helper.getLevel().getRecipeManager().byKey(Util.rl("hearthandharvest", "stomping/cooking_oil_from_seeds")).orElseThrow().value();
                helper.assertTrue(oil.getIngredients().stream().noneMatch(ingredient -> ingredient.test(grapes)), "Oil recipe accepts grapes: " + name);
            }
        }
        System.out.println("SEED_TAG_REGRESSION actualSeedsRetained=true wholeCropsExcluded=true hearthHarvest=" + ModList.get().isLoaded("hearthandharvest"));
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void hearthHarvestBasinProducesJuiceAndSeedOil(GameTestHelper helper) throws Exception {
        if (!ModList.get().isLoaded("hearthandharvest")) { helper.succeed(); return; }
        int checked = 0;
        for (String grape : List.of("red", "green")) {
            for (int count : new int[]{4, 8, 16, 64}) {
                stomp(helper, item("hearthandharvest:" + grape + "_grapes"), count, 4,
                    "hearthandharvest:" + grape + "_grape_juice", 500);
                checked++;
            }
        }
        for (var seed : List.of(Items.WHEAT_SEEDS, item("farmersdelight:cabbage_seeds"),
            DelightfulItems.CANTALOUPE_SEEDS.get(), DelightfulItems.SALMONBERRY_PIPS.get(),
            item("hearthandharvest:sunflower_seeds"))) {
            stomp(helper, seed, 8, 8, "hearthandharvest:cooking_oil", 125);
            checked++;
        }
        System.out.println("HEARTH_HARVEST_BASIN_REGRESSION completed=" + checked + " grapesProduceJuice=true seedsProduceOil=true");
        helper.succeed();
    }

    private static void stomp(GameTestHelper helper, Item ingredient, int count, int consumed, String fluid, int amount) throws Exception {
        var pos = new BlockPos(2, 2, 2);
        helper.setBlock(pos, Blocks.AIR);
        var block = BuiltInRegistries.BLOCK.get(Util.rl("hearthandharvest", "stomping_basin"));
        helper.assertTrue(block != Blocks.AIR && ingredient != Items.AIR, "Missing Hearth and Harvest test content");
        helper.setBlock(pos, block);
        var basin = helper.getBlockEntity(pos);
        // Use only public HH APIs; no runtime patching or optional production dependency.
        var remainder = (ItemStack) basin.getClass().getMethod("insertItem", ItemStack.class).invoke(basin, new ItemStack(ingredient, count));
        helper.assertTrue(remainder.isEmpty(), "Basin rejected test ingredients");
        basin.getClass().getMethod("tryProcess", net.minecraft.world.entity.LivingEntity.class)
            .invoke(basin, helper.makeMockPlayer(net.minecraft.world.level.GameType.SURVIVAL));
        var tank = (FluidTank) basin.getClass().getMethod("getFluidTank").invoke(basin);
        helper.assertTrue(BuiltInRegistries.FLUID.getKey(tank.getFluid().getFluid()).equals(ResourceLocation.parse(fluid))
            && tank.getFluidAmount() == amount, "Wrong basin result for " + ingredient + " x" + count + ": " + tank.getFluid());
        var inventory = (ItemStackHandler) basin.getClass().getMethod("getItemHandler").invoke(basin);
        int remaining = 0;
        for (int slot = 0; slot < inventory.getSlots(); slot++) remaining += inventory.getStackInSlot(slot).getCount();
        helper.assertTrue(remaining == count - consumed, "Basin consumed the wrong ingredient count for " + ingredient);
    }

    private static TagKey<Item> seeds() { return TagKey.create(Registries.ITEM, Util.rl("c", "seeds")); }
    private static Item item(String id) { return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)); }
    private static ItemStack stack(Item item) { return new ItemStack(item); }
}
