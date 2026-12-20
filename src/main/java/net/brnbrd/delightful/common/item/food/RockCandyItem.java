package net.brnbrd.delightful.common.item.food;

import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.InteractionResult;
import java.util.List;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.registry.ModParticleTypes;
import vectorwing.farmersdelight.common.utility.MathUtils;

public class RockCandyItem extends DConsumableItem {
	private static final List<MobEffectInstance> FED_EFFECTS = ImmutableList.of(
		new MobEffectInstance(MobEffects.WEAKNESS, 200, 0)
	);

	public RockCandyItem(Properties properties) {
		super(properties, true, false);
	}

	@Override
	public @Nullable TagKey<Item> getDependencyTag() {
		return DelightfulItemTags.GEMS_ROSE_QUARTZ;
	}

	public static List<MobEffectInstance> getFeedEffects() {
		List<MobEffectInstance> ALL_EFFECTS = Lists.newArrayList(Nutrition.ROCK_CANDY.effects());
		ALL_EFFECTS.addAll(FED_EFFECTS);
		return ALL_EFFECTS;
	}

	// runs before the pet sits down
	public boolean canFeed(@NotNull ItemStack stack, @NotNull Player player, @NotNull Entity target) {
		return this.enabled() &&
			!player.getCooldowns().isOnCooldown(stack) &&
			target instanceof TamableAnimal tame &&
			tame.isTame() &&
			tame.isAlive() &&
			tame.isAffectedByPotions();
	}

	public InteractionResult feed(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target) {
		if (player.level() instanceof ServerLevel server) {
			Util.addEffects(target, RockCandyItem.getFeedEffects());
			server.playSound(null, target.blockPosition(), SoundEvents.GENERIC_EAT.value(), SoundSource.PLAYERS, 0.8F, 0.8F);
			for (int i = 0; i < 4; ++i) {
				server.sendParticles(
					ModParticleTypes.STAR.get(),
					target.getRandomX(0.55D),
					target.getRandomY(),
					target.getRandomZ(0.55D),
					1,
					MathUtils.RAND.nextGaussian() * 0.02D,
					MathUtils.RAND.nextGaussian() * 0.02D,
					MathUtils.RAND.nextGaussian() * 0.02D,
					0D
				);
			}
			player.getCooldowns().addCooldown(stack, 40);
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
				ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(Items.STICK));
			}
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
		if (this.canFeed(stack, player, target)) {
			return this.feed(stack, player, target);
		}
		return InteractionResult.PASS;
	}

	// Code adapted from: https://github.com/vectorwing/FarmersDelight/blob/1.20/src/main/java/vectorwing/farmersdelight/common/item/DogFoodItem.java
	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag isAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		super.appendHoverText(stack, level, display, tooltipOut, isAdvanced);
		if (this.enabled()) {
			comps.add(Component.empty());
			comps.add(Util.delightfulTooltip("rose_rock_candy.when_feeding").withStyle(ChatFormatting.GRAY));
			for (MobEffectInstance effectInstance : RockCandyItem.getFeedEffects()) {
				MutableComponent effectDescription = Component.literal(" ");
				effectDescription.append(Component.translatable(effectInstance.getDescriptionId()));
				Holder<MobEffect> effect = effectInstance.getEffect();
				if (effectInstance.getAmplifier() > 0) {
					effectDescription.append(" ").append(Component.translatable("potion.potency." + effectInstance.getAmplifier()));
				}
				if (effectInstance.getDuration() > 20) {
					effectDescription.append(" (").append(MobEffectUtil.formatDuration(effectInstance, 1.0F, level.tickRate())).append(")");
				}
				comps.add(effectDescription.withStyle(effect.value().getCategory().getTooltipFormatting()));
			}
		}
	}

	@Override
	public int getUseDuration(@NotNull ItemStack stack, LivingEntity entity) {
		return 48;
	}

	@Override
	public boolean canDestroyBlock(@NotNull ItemStack stack, @NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull LivingEntity user) {
		return !(user instanceof Player player && player.isCreative());
	}
}
