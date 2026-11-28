package net.brnbrd.delightful;

import com.google.gson.*;
import com.mojang.serialization.JsonOps;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.*;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.wrapper.RecipeWrapper;
import vectorwing.farmersdelight.common.crafting.*;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;
import vectorwing.farmersdelight.common.registry.ModBlocks;

@GameTestHolder("delightful_recipe_tags")
@PrefixGameTestTemplate(false)
public class FarmersDelightRecipeTests {
    private static JsonObject inputs() throws Exception {
        try (var stream = FarmersDelightRecipeTests.class.getResourceAsStream("/recipe-audit-inputs.json")) {
            if (stream == null) throw new IllegalStateException("Missing generated recipe audit inputs");
            try (var reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                return JsonParser.parseReader(reader).getAsJsonObject();
            }
        }
    }

    private static ConditionalOps<JsonElement> ops(GameTestHelper helper) {
        var access = helper.getLevel().registryAccess();
        return new ConditionalOps<>(RegistryOps.create(JsonOps.INSTANCE, access), new ICondition.IContext() {
            @Override
            public <T> Map<ResourceLocation, Collection<Holder<T>>> getAllTags(ResourceKey<? extends Registry<T>> key) {
                var tags = new HashMap<ResourceLocation, Collection<Holder<T>>>();
                access.registryOrThrow(key).getTags().forEach(pair ->
                    tags.put(pair.getFirst().location(), pair.getSecond().stream().toList()));
                return tags;
            }
        });
    }

    @GameTest(template = "empty", timeoutTicks = 400)
    public static void preserveEveryFarmersDelightRecipe(GameTestHelper helper) throws Exception {
        var errors = new ArrayList<String>();
        var externalOverrides = new ArrayList<String>();
        int checked = 0;
        int alternatives = 0;
        var ops = ops(helper);
        var audit = inputs();
        for (var entry : audit.getAsJsonObject("original").entrySet()) {
            try {
                var decoded = Recipe.CONDITIONAL_CODEC.parse(ops, entry.getValue()).getOrThrow();
                if (decoded.isEmpty()) continue;
                var original = decoded.get().carrier();
                var actual = helper.getLevel().getRecipeManager().byKey(ResourceLocation.parse(entry.getKey()))
                    .orElseThrow(() -> new IllegalStateException("Original recipe removed")).value();
                var id = ResourceLocation.parse(entry.getKey());
                var resource = helper.getLevel().getServer().getResourceManager()
                    .getResourceOrThrow(id.withPath("recipe/" + id.getPath() + ".json"));
                if (!audit.getAsJsonObject("production").has(entry.getKey())) {
                    try (var reader = resource.openAsReader()) {
                        if (!JsonParser.parseReader(reader).equals(entry.getValue())) {
                            externalOverrides.add(entry.getKey() + " from " + resource.sourcePackId());
                            continue;
                        }
                    }
                }
                require(original.getSerializer() == actual.getSerializer(), "Serializer changed");
                require(ItemStack.matches(original.getResultItem(helper.getLevel().registryAccess()),
                    actual.getResultItem(helper.getLevel().registryAccess())), "Output/count/components changed");
                if (original instanceof CookingPotRecipe before && actual instanceof CookingPotRecipe after) {
                    require(ItemStack.matches(before.getOutputContainer(), after.getOutputContainer()), "Serving container changed");
                    require(before.getCookTime() == after.getCookTime() && before.getExperience() == after.getExperience(), "Cooking time/experience changed");
                }
                if (original instanceof CuttingBoardRecipe before && actual instanceof CuttingBoardRecipe after) {
                    require(before.getRollableResults().size() == after.getRollableResults().size(), "Cutting output count changed");
                    for (int i = 0; i < before.getRollableResults().size(); i++) {
                        var a = before.getRollableResults().get(i);
                        var b = after.getRollableResults().get(i);
                        require(a.chance() == b.chance() && ItemStack.matches(a.stack(), b.stack()), "Cutting outputs/chances changed");
                    }
                }
                var samples = supported(original) ? samples(original) : List.<ItemStack>of();
                if (!samples.isEmpty()) {
                    for (int index = 0; index < original.getIngredients().size(); index++) {
                        for (var alternative : original.getIngredients().get(index).getItems()) {
                            var substituted = new ArrayList<>(samples);
                            substituted.set(index, alternative.copyWithCount(1));
                            var input = input(original, substituted);
                            require(matches(original, input, helper), "Invalid baseline sample");
                            require(matches(actual, input, helper), "Rejected original ingredient " + alternative + " in slot " + index);
                            alternatives++;
                        }
                    }
                    var input = input(original, samples);
                    require(matches(actual, input, helper), "Original recipe no longer matches");
                }
                checked++;
            } catch (Exception | AssertionError failure) { errors.add(entry.getKey() + ": " + failure.getMessage()); }
        }
        System.out.println("FD_BASELINE_AUDIT recipes=" + checked + " ingredientAlternatives=" + alternatives + " externalOverrides=" + externalOverrides + " errors=" + errors);
        helper.assertTrue(checked > 250 && alternatives > 500 && errors.isEmpty(), "Farmer's Delight regressions: " + errors);
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 400)
    public static void everyProductionRecipeLoadsAndMatches(GameTestHelper helper) throws Exception {
        var errors = new ArrayList<String>();
        var otherTypes = new TreeSet<String>();
        var ops = ops(helper);
        int enabled = 0, disabled = 0, matched = 0, cooking = 0, cutting = 0;
        for (var entry : inputs().getAsJsonObject("production").entrySet()) {
            try {
                var decoded = Recipe.CONDITIONAL_CODEC.parse(ops, entry.getValue()).getOrThrow();
                var loaded = helper.getLevel().getRecipeManager().byKey(ResourceLocation.parse(entry.getKey()));
                // A false override can intentionally suppress a lower-priority resource.
                if (decoded.isEmpty()) { disabled++; continue; }
                enabled++;
                require(loaded.isPresent(), "Enabled recipe did not load");
                var recipe = loaded.orElseThrow().value();
                if (supported(recipe)) {
                    require(!recipe.getResultItem(helper.getLevel().registryAccess()).isEmpty(), "Empty output");
                    var samples = samples(recipe);
                    require(!samples.isEmpty(), "No sample inputs");
                    var input = input(recipe, samples);
                    require(matches(recipe, input, helper), "Recipe rejects its own ingredients");
                    require(ItemStack.matches(assemble(recipe, input, helper), recipe.getResultItem(helper.getLevel().registryAccess())), "Assembled output differs");
                    if (recipe instanceof CookingPotRecipe pot) {
                        require(samples.size() <= CookingPotRecipe.INPUT_SLOTS && pot.getCookTime() > 0, "Invalid cooking-pot recipe");
                        cooking++;
                    }
                    if (recipe instanceof CuttingBoardRecipe board) {
                        require(!board.getResults().isEmpty() && board.getResults().stream().noneMatch(ItemStack::isEmpty), "Empty cutting output");
                        cutting++;
                    }
                    matched++;
                } else otherTypes.add(BuiltInRegistries.RECIPE_SERIALIZER.getKey(recipe.getSerializer()).toString());
            } catch (Exception | AssertionError failure) { errors.add(entry.getKey() + ": " + failure.getMessage()); }
        }
        System.out.println("FD_PRODUCTION_AUDIT enabled=" + enabled + " disabled=" + disabled + " matched=" + matched +
            " cooking=" + cooking + " cutting=" + cutting + " otherSerializers=" + otherTypes + " errors=" + errors);
        helper.assertTrue(enabled > 50 && cooking > 5 && cutting > 5 && errors.isEmpty(), "Production recipe failures: " + errors);
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 400)
    public static void productionCookingPotRecipesComplete(GameTestHelper helper) throws Exception {
        var production = inputs().getAsJsonObject("production");
        var errors = new ArrayList<String>();
        int checked = 0;
        var pos = new BlockPos(2, 2, 2);
        for (var holder : helper.getLevel().getRecipeManager().getRecipes()) {
            if (!production.has(holder.id().toString()) || !(holder.value() instanceof CookingPotRecipe recipe)) continue;
            try {
                helper.setBlock(pos, Blocks.AIR);
                helper.setBlock(pos.below(), Blocks.CAMPFIRE);
                helper.setBlock(pos, ModBlocks.COOKING_POT.get());
                var pot = (CookingPotBlockEntity) helper.getBlockEntity(pos);
                var samples = samples(recipe);
                var inventory = pot.getInventory();
                for (int i = 0; i < samples.size(); i++) inventory.setStackInSlot(i, samples.get(i).copy());
                var expected = recipe.getResultItem(helper.getLevel().registryAccess());
                if (!recipe.getOutputContainer().isEmpty()) {
                    inventory.setStackInSlot(CookingPotBlockEntity.CONTAINER_SLOT, recipe.getOutputContainer().copyWithCount(expected.getCount()));
                }
                require(pot.isHeated(), "Test pot is not heated");
                for (int tick = 0; tick <= recipe.getCookTime() + 1; tick++) {
                    CookingPotBlockEntity.cookingTick(helper.getLevel(), helper.absolutePos(pos), helper.getBlockState(pos), pot);
                }
                var output = inventory.getStackInSlot(CookingPotBlockEntity.OUTPUT_SLOT);
                require(ItemStack.matches(expected, output), "Cooking/serving produced " + output + ", expected " + expected + "; meal=" + pot.getMeal());
                checked++;
            } catch (Exception | AssertionError failure) { errors.add(holder.id() + ": " + failure.getMessage()); }
        }
        System.out.println("FD_COOKING_POT_AUDIT completed=" + checked + " errors=" + errors);
        helper.assertTrue(checked > 5 && errors.isEmpty(), "Cooking pot failures: " + errors);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void preserveFarmersDelightTagsAndSubstitutions(GameTestHelper helper) throws Exception {
        int checked = 0;
        for (var entry : inputs().getAsJsonObject("tags").entrySet()) {
            var parent = TagKey.create(Registries.ITEM, ResourceLocation.parse(entry.getKey()));
            var removed = new HashSet<Item>();
            var resourceId = parent.location().withPath("tags/item/" + parent.location().getPath() + ".json");
            for (var resource : helper.getLevel().getServer().getResourceManager().getResourceStack(resourceId)) {
                // Other mods can deliberately exclude their new items, e.g. HH
                // cleavers from knife enchantments. Never excuse our own removals.
                if (resource.sourcePackId().equals("mod/delightful")) continue;
                try (var reader = resource.openAsReader()) {
                    var json = JsonParser.parseReader(reader).getAsJsonObject();
                    if (!json.has("remove")) continue;
                    for (var value : json.getAsJsonArray("remove")) {
                        String id = value.isJsonPrimitive() ? value.getAsString() : value.getAsJsonObject().get("id").getAsString();
                        if (id.startsWith("#")) {
                            var tag = TagKey.create(Registries.ITEM, ResourceLocation.parse(id.substring(1)));
                            Arrays.stream(Ingredient.of(tag).getItems()).map(ItemStack::getItem).forEach(removed::add);
                        } else removed.add(item(id));
                    }
                }
            }
            for (var value : entry.getValue().getAsJsonObject().getAsJsonArray("values")) {
                String id = value.isJsonPrimitive() ? value.getAsString() : value.getAsJsonObject().get("id").getAsString();
                if (id.startsWith("#")) {
                    var child = TagKey.create(Registries.ITEM, ResourceLocation.parse(id.substring(1)));
                    for (var member : Ingredient.of(child).getItems()) {
                        if (removed.contains(member.getItem())) continue;
                        helper.assertTrue(member.is(parent), "Original tag import lost: " + entry.getKey() + " <- " + id + ": " + member);
                        checked++;
                    }
                } else {
                    var item = BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
                    if (item == Items.AIR || removed.contains(item)) continue;
                    helper.assertTrue(new ItemStack(item).is(parent), "Original tag member lost: " + entry.getKey() + " <- " + id);
                    checked++;
                }
            }
        }
        if (Boolean.getBoolean("delightful.fdSubstitutionTest")) {
            for (String id : List.of("hamburger_variant_1", "mutton_wrap_variant_1", "melon_popsicle_variant_1", "chocolate_pie_variant_1")) {
                helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.rl("farmersdelight", id)).isPresent(), "Optional substitute recipe not loaded: " + id);
            }
            craft(helper, "hamburger", Items.BREAD, item("farmersdelight:beef_patty"), item("farmersdelight:cabbage"), item("farmersdelight:tomato"), item("farmersdelight:onion"));
            craft(helper, "hamburger_variant_1", Items.PAPER, item("farmersdelight:beef_patty"), item("farmersdelight:cabbage_leaf"), item("farmersdelight:tomato"), item("farmersdelight:onion"));
            craft(helper, "mutton_wrap", Items.BREAD, Items.COOKED_MUTTON, item("farmersdelight:cabbage"), item("farmersdelight:onion"));
            craft(helper, "mutton_wrap_variant_1", Items.DRIED_KELP, Items.COOKED_MUTTON, item("farmersdelight:cabbage_leaf"), item("farmersdelight:onion"));
        }
        craft(helper, "stuffed_potato", Items.BAKED_POTATO, Items.COOKED_BEEF, item("farmersdelight:milk_bottle"));
        craft(helper, "stuffed_potato", Items.BAKED_POTATO, item("farmersdelight:beef_patty"), Items.MILK_BUCKET);
        System.out.println("FD_TAG_RETENTION memberships=" + checked + " substitutions=" + Boolean.getBoolean("delightful.fdSubstitutionTest"));
        helper.succeed();
    }

    private static Item item(String id) { return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)); }
    private static boolean supported(Recipe<?> recipe) {
        return recipe instanceof CraftingRecipe || recipe instanceof CookingPotRecipe ||
            recipe instanceof CuttingBoardRecipe || recipe instanceof AbstractCookingRecipe || recipe instanceof SingleItemRecipe;
    }
    private static void craft(GameTestHelper helper, String id, Item... items) {
        var recipe = helper.getLevel().getRecipeManager().byKey(Util.rl("farmersdelight", id)).orElseThrow().value();
        var stacks = Arrays.stream(items).map(ItemStack::new).toList();
        require(matches(recipe, input(recipe, stacks), helper), "Crafting failed: " + id);
    }
    private static List<ItemStack> samples(Recipe<?> recipe) {
        return recipe.getIngredients().stream().map(i -> i == Ingredient.EMPTY ? ItemStack.EMPTY :
            Arrays.stream(i.getItems()).findFirst().orElseThrow(() -> new IllegalStateException("Empty ingredient: " + i)).copyWithCount(1)).toList();
    }
    private static RecipeInput input(Recipe<?> recipe, List<ItemStack> stacks) {
        if (recipe instanceof CraftingRecipe) {
            int width = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : Math.min(3, stacks.size());
            int height = recipe instanceof ShapedRecipe shaped ? shaped.getHeight() : (stacks.size() + width - 1) / width;
            var grid = new ArrayList<>(stacks);
            while (grid.size() < width * height) grid.add(ItemStack.EMPTY);
            return CraftingInput.of(width, height, grid);
        }
        if (recipe instanceof CookingPotRecipe) {
            var inventory = new ItemStackHandler(CookingPotRecipe.INPUT_SLOTS);
            for (int i = 0; i < stacks.size(); i++) inventory.setStackInSlot(i, stacks.get(i));
            return new RecipeWrapper(inventory);
        }
        if (recipe instanceof CuttingBoardRecipe cutting) {
            var tool = Arrays.stream(cutting.getTool().getItems()).filter(cutting.getTool()::test).findFirst()
                .orElseGet(() -> BuiltInRegistries.ITEM.stream().map(ItemStack::new).filter(cutting.getTool()::test).findFirst().orElseThrow());
            return new CuttingBoardRecipeInput(stacks.getFirst(), tool);
        }
        return new SingleRecipeInput(stacks.getFirst());
    }
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static boolean matches(Recipe recipe, RecipeInput input, GameTestHelper helper) { return recipe.matches(input, helper.getLevel()); }
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static ItemStack assemble(Recipe recipe, RecipeInput input, GameTestHelper helper) { return recipe.assemble(input, helper.getLevel().registryAccess()); }
    private static void require(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
}
