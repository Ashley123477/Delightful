package net.brnbrd.delightful.common.block;

import net.brnbrd.delightful.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.tag.ModTags;

public class CantaloupeBlock extends MiniBlock {
	public CantaloupeBlock(Properties pProperties) {
		super(pProperties);
	}

	@SuppressWarnings("deprecation")
	public @NotNull InteractionResult interact(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos,
		Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
		if (player.getItemInHand(hand).is(ModTags.Items.KNIVES)) {
			if (!Util.canSliceBlock(level, pos, player, player.getItemInHand(hand))) return InteractionResult.FAIL;
			if (!level.isClientSide()) {
				SlicedMiniMelonBlock sliced = (SlicedMiniMelonBlock) DelightfulBlocks.SLICED_CANTALOUPE.get();
				if (!level.setBlock(pos, sliced.defaultBlockState(), 3)) return InteractionResult.FAIL;
				Direction direction = hit.getDirection();
				Util.dropOrGive(
					sliced.getSliceItem(),
					level,
					pos,
					direction.getAxis() == Direction.Axis.Y ? player.getDirection().getOpposite() : direction,
					player
				);
				level.playSound(null, pos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 1F, 1F);
				player.getItemInHand(hand).hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
			}
			return InteractionResult.sidedSuccess(level.isClientSide());
		}
		return InteractionResult.FAIL;
	}

	@Override
	protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
		Player player, InteractionHand hand, BlockHitResult hit) {
		return Util.itemInteraction(interact(state, level, pos, player, hand, hit));
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		return interact(state, level, pos, player, InteractionHand.MAIN_HAND, hit);
	}
}
