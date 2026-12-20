package net.brnbrd.delightful.common.block;

import net.minecraft.world.InteractionResult;
import java.util.function.Supplier;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.DelightfulConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;


import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.ModTags;

public class SlicedMiniMelonBlock extends Block implements ISliceable {
	public static final Integer MAX_BITES = 3;
	public static final IntegerProperty BITES = IntegerProperty.create("bites", 1, MAX_BITES);
	private final Supplier<Item> sliceItem;
	@Nullable private final Supplier<Item> juiceItem;

	public SlicedMiniMelonBlock(Properties pProperties, Supplier<Item> sliceItem, @Nullable Supplier<Item> juiceItem) {
		super(pProperties);
		this.registerDefaultState(this.stateDefinition.any().setValue(BITES, 1));
		this.sliceItem = sliceItem;
		this.juiceItem = juiceItem;
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData, Player player) {
		return this.getSliceItem();
	}

	public VoxelShape byBite(BlockState state) {
		return Block.box(3D, 0D, 3D, 13D, this.getHeight(state.getValue(BITES)), 13D);
	}

	@Override
	public @NotNull VoxelShape getShape(@NotNull BlockState pState, @NotNull BlockGetter pLevel, @NotNull BlockPos pPos, @NotNull CollisionContext pContext) {
		return byBite(pState);
	}

	@Override
	protected @NotNull VoxelShape getOcclusionShape(@NotNull BlockState pState) {
		return Shapes.empty();
	}

	@Override
	public int getMaxBites() {
		return MAX_BITES;
	}

	@Override
	public IntegerProperty getBitesProperty() {
		return BITES;
	}

	@Override
	public int getBaseHeight() {
		return 10;
	}

	@Override
	public ItemStack getSliceItem() {
		return Util.getStack(this.sliceItem, 1);
	}

	@Override
	public Item getSlice() {
		return this.sliceItem.get();
	}

	@NotNull
	public ItemStack getJuiceItem() {
		return Util.getStack(this.juiceItem);
	}

	@Override
	public BlockState getStateForPlacement(@NotNull BlockPlaceContext context) {
		return this.defaultBlockState();
	}

	public @NotNull InteractionResult interact(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos,
		Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
		ItemStack heldStack = player.getItemInHand(hand);
		if (heldStack.is(ModTags.Items.KNIVES)) {
			return this.cutSlice(level, pos, state, player, hand, hit);
		} else if (heldStack.is(Items.GLASS_BOTTLE) && DelightfulConfig.MELON_JUICING.get() && !this.getJuiceItem().isEmpty()) {
			return this.bottleJuice(level, pos, state, player, hand);
		}
		return this.consumeBite(level, pos, state, player);
	}

	protected InteractionResult consumeBite(Level level, BlockPos pos, BlockState state, Player playerIn) {
		if (!playerIn.canEat(false)) {
			return InteractionResult.PASS;
		} else if (!level.isClientSide()) {
			ItemStack sliceStack = this.getSliceItem();
			Item slice = sliceStack.getItem();
			FoodProperties sliceFood = sliceStack.get(DataComponents.FOOD);
			if (sliceFood != null) playerIn.getFoodData().eat(sliceFood);
			Util.applyConsumeEffects(level, sliceStack, playerIn);
			int bites = state.getValue(BITES);
			if (bites == this.getMaxBites()) {
				level.removeBlock(pos, false);
			} else if (bites < this.getMaxBites()) {
				level.setBlock(pos, state.setValue(BITES, bites + 1), 3);
			}
			level.playSound(null, playerIn.blockPosition().above(), SoundEvents.GENERIC_EAT.value(), SoundSource.PLAYERS, 1F, 1F);
		}
		return InteractionResult.SUCCESS;
	}

	protected InteractionResult cutSlice(Level level, BlockPos pos, BlockState state, Player player, InteractionHand hand, BlockHitResult hit) {
		if (!Util.canSliceBlock(level, pos, player, player.getItemInHand(hand))) return InteractionResult.FAIL;
		if (!level.isClientSide()) {
			int bites = state.getValue(BITES);
			if (bites == this.getMaxBites()) {
				level.removeBlock(pos, false);
			} else if (bites < this.getMaxBites()) {
				level.setBlock(pos, state.setValue(BITES, bites + 1), 3);
			}
			Direction direction = hit.getDirection();
			Util.dropOrGive(
				this.getSliceItem(),
				level,
				pos,
				direction.getAxis() == Direction.Axis.Y ? player.getDirection().getOpposite() : direction,
				player
			);
			level.playSound(null, pos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 1F, 1F);
			player.getItemInHand(hand).hurtAndBreak(1, player, hand.asEquipmentSlot());
		}
		return InteractionResult.SUCCESS;
	}

	protected InteractionResult bottleJuice(Level level, BlockPos pos, BlockState state, Player player, InteractionHand hand) {
		ItemStack juice = this.getJuiceItem();
		// one slice is already gone
		if (juice.isEmpty() || state.getValue(BITES) != 1) return InteractionResult.FAIL;
		if (!level.isClientSide()) {
			if (!level.removeBlock(pos, false)) return InteractionResult.FAIL;
			if (!player.getAbilities().instabuild) {
				player.getItemInHand(hand).shrink(1);
			}
			ItemHandlerHelper.giveItemToPlayer(player, juice, 0);
			level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.PLAYERS, 1F, 1F);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(BITES);
	}

	@Override
	protected int getAnalogOutputSignal(BlockState blockState, @NotNull Level level, @NotNull BlockPos pos, Direction direction) {
		return this.getMaxBites() - blockState.getValue(BITES);
	}

	@Override
	public boolean hasAnalogOutputSignal(@NotNull BlockState state) {
		return true;
	}

	@Override
	public boolean isPathfindable(@NotNull BlockState state, @NotNull PathComputationType type) {
		return false;
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
		Player player, InteractionHand hand, BlockHitResult hit) {
		return Util.itemInteraction(interact(state, level, pos, player, hand, hit));
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		return interact(state, level, pos, player, InteractionHand.MAIN_HAND, hit);
	}
}
