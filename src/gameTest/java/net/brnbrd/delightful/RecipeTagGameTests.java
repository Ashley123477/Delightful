package net.brnbrd.delightful;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("delightful_recipe_tags")
@PrefixGameTestTemplate(false)
public class RecipeTagGameTests {
    @GameTest(template = "empty")
    public static void loadedIntegrationIngredients(GameTestHelper helper) throws Exception {
        var errors = new ArrayList<String>();
        int checked = 0;
        try (var input = RecipeTagGameTests.class.getResourceAsStream("/delightful-recipe-ids.txt")) {
            if (input == null) throw new IllegalStateException("Missing production recipe ID inventory");
            try (var reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
                for (String id : reader.lines().toList()) {
                    var loaded = helper.getLevel().getRecipeManager().byKey(ResourceLocation.parse(id));
                    if (loaded.isEmpty()) continue; // Optional recipes can be disabled by conditions.
                    checked++;
                    for (var ingredient : loaded.get().value().getIngredients()) {
                        if (ingredient != Ingredient.EMPTY && ingredient.getItems().length == 0) {
                            errors.add(id + ": " + Ingredient.CODEC.encodeStart(com.mojang.serialization.JsonOps.INSTANCE, ingredient));
                        }
                    }
                }
            }
        }
        System.out.println("RECIPE_TAG_AUDIT checked=" + checked + " errors=" + errors);
        helper.assertTrue(checked > 50, "Recipe audit checked too few production resources: " + checked);
        helper.assertTrue(errors.isEmpty(), "Empty production recipe ingredients: " + errors);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void stapleMembershipAndOverrides(GameTestHelper helper) {
        member(helper, "c:crops/wheat", Items.WHEAT);
        member(helper, "c:crops/rice", item("farmersdelight:rice"));
        member(helper, "c:foods/dough", item("farmersdelight:wheat_dough"));
        member(helper, "c:foods/dough", DelightfulItems.NUT_DOUGH.get());
        member(helper, "c:foods/dough/wheat", item("farmersdelight:wheat_dough"));
        helper.assertTrue(!new ItemStack(DelightfulItems.NUT_DOUGH.get()).is(tag("c:foods/dough/wheat")),
            "Nut dough must not satisfy a wheat-specific dough ingredient");
        member(helper, "c:foods/dough/nut", DelightfulItems.NUT_DOUGH.get());
        member(helper, "c:foods/cooked_egg", item("farmersdelight:fried_egg"));
        member(helper, "c:foods/cooked_bacon", item("farmersdelight:cooked_bacon"));
        accepts(helper, "delightful:food/cooking/dog_food_from_animal_fat", Items.BEEF);
        if (ModList.get().isLoaded("brewinandchewin")) {
            accepts(helper, "brewinandchewin:pizza", Items.WHEAT);
            accepts(helper, "brewinandchewin:cooking/cheesy_pasta", item("farmersdelight:raw_pasta"));
            accepts(helper, "delightful:integration/brewinandchewin/pizza_from_dough", item("farmersdelight:wheat_dough"));
        }
        if (ModList.get().isLoaded("minersdelight")) {
            accepts(helper, "minersdelight:cooking/stuffed_squid", item("farmersdelight:rice"));
            accepts(helper, "minersdelight:cooking/takoyaki", item("farmersdelight:wheat_dough"));
        }
        if (ModList.get().isLoaded("neapolitan")) {
            member(helper, "c:foods/fruit/banana", item("neapolitan:banana"));
            member(helper, "c:foods/fruit/strawberry", item("neapolitan:strawberries"));
            accepts(helper, "neapolitan:banana/banana_bread", item("farmersdelight:wheat_dough"));
        }
        if (ModList.get().isLoaded("atmospheric")) {
            member(helper, "c:foods/currant", item("atmospheric:currant"));
            member(helper, "c:foods/fruit/currant", item("atmospheric:currant"));
            accepts(helper, "atmospheric:currant_muffin", item("atmospheric:currant"));
            var muffin = helper.getLevel().getRecipeManager()
                .byKey(ResourceLocation.parse("atmospheric:currant_muffin")).orElseThrow().value();
            helper.assertTrue(muffin.getIngredients().stream()
                .filter(ingredient -> ingredient.test(new ItemStack(item("atmospheric:currant")))).count() == 2,
                "Both currant muffin ingredients must accept Atmospheric currants");
        }
        if (ModList.get().isLoaded("culturaldelights")) {
            member(helper, "c:foods/dough/corn", item("culturaldelights:corn_dough"));
            member(helper, "c:foods/dough", item("culturaldelights:corn_dough"));
            member(helper, "c:foods/raw_calamari", item("culturaldelights:raw_calamari"));
            accepts(helper, "culturaldelights:mutton_sandwich", item("farmersdelight:fried_egg"));
        }
        if (ModList.get().isLoaded("croptopia")) {
            for (String fruit : new String[]{"banana", "strawberry", "fig", "lemon", "lime", "orange"}) {
                member(helper, "c:foods/fruit/" + fruit, item("croptopia:" + fruit));
            }
            member(helper, "c:foods/dough", item("croptopia:dough"));
        }
        if (ModList.get().isLoaded("cookscollection") && ModList.get().isLoaded("brewinandchewin")) {
            accepts(helper, "brewinandchewin:pizza_from_dough", item("farmersdelight:wheat_dough"));
        }
        helper.succeed();
    }

    private static Item item(String id) { return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)); }
    private static TagKey<Item> tag(String id) { return TagKey.create(Registries.ITEM, ResourceLocation.parse(id)); }
    private static void member(GameTestHelper helper, String id, Item item) {
        helper.assertTrue(item != Items.AIR && new ItemStack(item).is(tag(id)), "Missing member in " + id + ": " + item);
    }
    private static void accepts(GameTestHelper helper, String id, Item item) {
        var recipe = helper.getLevel().getRecipeManager().byKey(ResourceLocation.parse(id));
        helper.assertTrue(recipe.isPresent(), "Missing integration recipe: " + id);
        helper.assertTrue(item != Items.AIR && recipe.orElseThrow().value().getIngredients().stream()
            .anyMatch(ingredient -> ingredient.test(new ItemStack(item))), "Recipe " + id + " rejects " + item);
    }
}
