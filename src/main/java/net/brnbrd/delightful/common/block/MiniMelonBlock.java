package net.brnbrd.delightful.common.block;

import net.brnbrd.delightful.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.CommonHooks;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.tag.ModTags;

public class MiniMelonBlock extends MiniBlock implements BonemealableBlock {
	public MiniMelonBlock(Properties properties) {
		super(properties);
	}

	public void grow(Level level, BlockPos pos) {
		BlockState oldState = level.getBlockState(pos);
		level.setBlock(pos, Blocks.MELON.defaultBlockState(), 2);
		CommonHooks.fireCropGrowPost(level, pos, oldState);
	}

	@Override
	protected boolean isRandomlyTicking(@NotNull BlockState state) {
		return true;
	}

	@SuppressWarnings("deprecation")
	@Override
	public void randomTick(@NotNull BlockState state, ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
		if (!level.isAreaLoaded(pos, 1)) return; // Forge: prevent loading unloaded chunks when checking neighbor's light
		if (
			level.getRawBrightness(pos, 0) >= 5 &&
			level.getBlockState(pos.below()).is(Blocks.DIRT) &&
			CommonHooks.canCropGrow(level, pos, state, random.nextInt(10) == 0)
		) {
			grow(level, pos);
		}
	}

	@SuppressWarnings("deprecation")
	@Override
	public void performBonemeal(ServerLevel level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
		if (!level.isAreaLoaded(pos, 1)) return; // Forge: prevent loading unloaded chunks when checking neighbor's light
		if (CommonHooks.canCropGrow(level, pos, state, true)) grow(level, pos);
	}

	@Override
	public boolean isValidBonemealTarget(@NotNull LevelReader pLevel, @NotNull BlockPos pPos, @NotNull BlockState pState) {
		return true;
	}

	@Override
	public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
		return true;
	}

	@SuppressWarnings("deprecation")
	public @NotNull InteractionResult interact(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos,
		Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
		if (player.getItemInHand(hand).is(ModTags.Items.KNIVES)) {
			if (!Util.canSliceBlock(level, pos, player, player.getItemInHand(hand))) return InteractionResult.FAIL;
			if (!level.isClientSide()) {
				SlicedMiniMelonBlock sliced = (SlicedMiniMelonBlock) DelightfulBlocks.SLICED_MINI_MELON.get();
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
