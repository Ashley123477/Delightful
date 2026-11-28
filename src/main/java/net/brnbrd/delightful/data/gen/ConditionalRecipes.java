package net.brnbrd.delightful.data.gen;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.conditions.ICondition;

final class ConditionalRecipes {
	private ConditionalRecipes() {}

	static Builder builder() {
		return new Builder();
	}

	static final class Builder {
		private final List<ICondition> conditions = new ArrayList<>();
		private final List<Consumer<RecipeOutput>> recipes = new ArrayList<>();
		private final List<ICondition[]> recipeConditions = new ArrayList<>();

		Builder addCondition(ICondition condition) {
			conditions.add(condition);
			return this;
		}

		Builder addRecipe(Consumer<RecipeOutput> recipe) {
			recipes.add(recipe);
			recipeConditions.add(conditions.toArray(ICondition[]::new));
			conditions.clear();
			return this;
		}

		void build(RecipeOutput output, String namespace, String path) {
			build(output, ResourceLocation.fromNamespaceAndPath(namespace, path));
		}

		void build(RecipeOutput output, ResourceLocation id) {
			for (int i = 0; i < recipes.size(); i++) {
				ResourceLocation recipeId = i == 0 ? id : id.withSuffix("_variant_" + i);
				RecipeOutput conditional = output.withConditions(recipeConditions.get(i));
				recipes.get(i).accept(new RecipeOutput() {
					@Override
					public Advancement.Builder advancement() {
						return conditional.advancement();
					}

					@Override
					public void accept(ResourceLocation originalId, Recipe<?> recipe, AdvancementHolder advancement, ICondition... conditions) {
						if (advancement != null) {
							Advancement value = advancement.value();
							var criteria = new LinkedHashMap<String, Criterion<?>>(value.criteria());
							criteria.put("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId));
							AdvancementRewards rewards = value.rewards();
							Advancement updated = new Advancement(value.parent(), value.display(),
								new AdvancementRewards(rewards.experience(), rewards.loot(),
									rewards.recipes().stream().map(id -> id.equals(originalId) ? recipeId : id).toList(), rewards.function()),
								criteria, value.requirements(), value.sendsTelemetryEvent());
							advancement = new AdvancementHolder(recipeId.withPrefix("recipes/"), updated);
						}
						conditional.accept(recipeId, recipe, advancement, conditions);
					}
				});
			}
		}
	}
}
