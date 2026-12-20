package net.brnbrd.delightful.common.item.food;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import org.jetbrains.annotations.Nullable;

// Effects are looked up late so ones from other mods are registered by then
public final class DFood {
	private final FoodProperties food;
	private final List<Effect> effects;
	private final boolean fast;
	@Nullable private final Consumable fixed;

	private DFood(FoodProperties food, List<Effect> effects, boolean fast, @Nullable Consumable fixed) {
		this.food = food;
		this.effects = effects;
		this.fast = fast;
		this.fixed = fixed;
	}

	public static DFood of(FoodProperties food, Consumable consumable) {
		return new DFood(food, List.of(), false, consumable);
	}

	public static Builder builder() {
		return new Builder();
	}

	public FoodProperties food() {
		return this.food;
	}

	public Consumable consumable() {
		return this.fixed != null ? this.fixed : this.build(Consumables.defaultFood());
	}

	public Consumable drink() {
		return this.build(Consumables.defaultDrink());
	}

	public Consumable shake() {
		return this.build(Consumables.defaultDrink().consumeSeconds(2F).sound(SoundEvents.HONEY_DRINK));
	}

	public List<MobEffectInstance> effects() {
		return this.effects.stream().map(e -> e.effect().get()).toList();
	}

	private Consumable build(Consumable.Builder builder) {
		if (this.fast) {
			builder.consumeSeconds(0.8F);
		}
		for (Effect effect : this.effects) {
			builder.onConsume(new ApplyStatusEffectsConsumeEffect(effect.effect().get(), effect.probability()));
		}
		return builder.build();
	}

	private record Effect(Supplier<MobEffectInstance> effect, float probability) {
	}

	public static class Builder {
		private final FoodProperties.Builder food = new FoodProperties.Builder();
		private final List<Effect> effects = new ArrayList<>();
		private boolean fast = false;

		public Builder nutrition(int nutrition) {
			this.food.nutrition(nutrition);
			return this;
		}

		public Builder saturationModifier(float saturationModifier) {
			this.food.saturationModifier(saturationModifier);
			return this;
		}

		public Builder alwaysEdible() {
			this.food.alwaysEdible();
			return this;
		}

		public Builder fast() {
			this.fast = true;
			return this;
		}

		public Builder effect(Supplier<MobEffectInstance> effect, float probability) {
			this.effects.add(new Effect(effect, probability));
			return this;
		}

		public DFood build() {
			return new DFood(this.food.build(), List.copyOf(this.effects), this.fast, null);
		}
	}
}
