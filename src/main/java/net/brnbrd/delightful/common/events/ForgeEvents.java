package net.brnbrd.delightful.common.events;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.brnbrd.delightful.common.item.food.RockCandyItem;
import java.util.List;
import java.util.Objects;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.common.block.ISliceable;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.SOBCompat;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import vectorwing.farmersdelight.common.tag.ModTags;

public class ForgeEvents {
	@SubscribeEvent
	void onEatEffectProvider(LivingEntityUseItemEvent.Finish e) {
		// Effects are applied on the server only, like vanilla food effects
		if (!e.getItem().isEmpty() && !e.getEntity().level().isClientSide()) {
			final ItemStack stack = e.getItem();
			final LivingEntity entity = e.getEntity();
			if (
				Modid.CAD.loaded() &&
				stack.is(DelightfulItemTags.ROTTEN) &&
				entity.getRandom().nextBoolean() // 50% chance
			) {
				int duration = 160;
				if (stack.is(Modid.RL.item("rotten_chunk"))) {
					duration = 1800;
				}
				Util.addEffect(entity, Modid.CAD.effect("rotten"), duration, 0);
			} else if (
				Modid.SOB.loaded() &&
				stack.is(DelightfulItemTags.SPITE)
			) {
				int duration = 200;
				if (stack.is(Modid.ECO.item("cooked_prickly_pear"))) {
					duration = 400;
				}
				Util.addEffect(entity, SOBCompat.getSpite(), duration, 0);
			}
		}
	}

	@SubscribeEvent
	void onFeedRockCandy(PlayerInteractEvent.EntityInteract e) {
		final ItemStack stack = e.getItemStack();
		if (
			stack.getItem() instanceof RockCandyItem candy &&
			e.getTarget() instanceof LivingEntity target &&
			candy.canFeed(stack, e.getEntity(), target)
		) {
			e.setCancellationResult(candy.feed(stack, e.getEntity(), target));
			e.setCanceled(true);
		}
	}

	@SubscribeEvent
	void onWanderingTrader(WandererTradesEvent e) {
		final List<VillagerTrades.ItemListing> trades = e.getGenericTrades();
		if (Util.enabled(DelightfulItems.SALMONBERRIES) && Util.enabled(DelightfulItems.SALMONBERRY_PIPS)) {
			trades.add((ent, r) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2), Util.getStack(DelightfulItems.SALMONBERRY_PIPS), 5, 1, 1));
		}
		if (Util.enabled(DelightfulItems.CANTALOUPE) && Util.enabled(DelightfulItems.CANTALOUPE_SLICE)) {
			trades.add((ent, r) -> new MerchantOffer(new ItemCost(Items.EMERALD, 3), Util.getStack(DelightfulItems.CANTALOUPE_SLICE, 8), 5, 1, 1));
		}
		if (
			Util.enabled(DelightfulItems.CANTALOUPE) &&
			Util.enabled(DelightfulItems.STUFFED_CANTALOUPE_BLOCK) &&
			Util.enabled(DelightfulItems.STUFFED_CANTALOUPE)
		) {
			trades.add((ent, r) -> new MerchantOffer(new ItemCost(Items.EMERALD, 5), Util.getStack(DelightfulItems.STUFFED_CANTALOUPE_BLOCK, 1), 3, 1, 1));
		}
	}

	// Run after RightClickBlock protection checks and other block-use handlers.
	@SubscribeEvent(priority = EventPriority.LOWEST)
	void onInteract(UseItemOnBlockEvent e) {
		Level level = e.getLevel();
		BlockPos pos = e.getPos();
		Player player = e.getPlayer();
		if (e.isCanceled() || e.getUsePhase() != UseItemOnBlockEvent.UsePhase.BLOCK
			|| player == null || !Util.canSliceBlock(level, pos, player, e.getItemStack())) {
			return;
		}
		if (e.getItemStack().is(ModTags.Items.KNIVES) && !player.isCrouching()) {
			Block current = level.getBlockState(pos).getBlock();
			Block newBlock;
			if (current == Blocks.MELON) {
				newBlock = DelightfulBlocks.SLICED_MELON.get();
			} else if (current == Blocks.PUMPKIN) {
				newBlock = DelightfulBlocks.SLICED_PUMPKIN.get();
			} else if (
				Objects.equals(BuiltInRegistries.BLOCK.getKey(current), Modid.UG.rl("carved_gloomgourd"))
			) {
				newBlock = DelightfulBlocks.SLICED_GLOOMGOURD.get();
			} else {
				return;
			}
			if (newBlock instanceof ISliceable slice) {
				boolean client = level.isClientSide();
				e.cancelWithResult(ItemInteractionResult.sidedSuccess(client));
				if (!client) {
					slice(newBlock.defaultBlockState(), slice.getSliceItem(), level, pos, player, e.getHand());
				}
			}
		}
	}

	// Replaces Block in world, drops Item, cancels interaction event
	void slice(BlockState block, ItemStack slice, Level world, BlockPos pos, Player player, InteractionHand hand) {
		if (!world.setBlock(pos, block, 3)) return;
		Util.dropOrGive(slice, world, pos, player);
		world.playSound(null, pos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 1F, 1F);
		player.getItemInHand(hand).hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
	}
}
