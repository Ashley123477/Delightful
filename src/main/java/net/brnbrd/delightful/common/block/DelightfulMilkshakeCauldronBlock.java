package net.brnbrd.delightful.common.block;

import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;

public class DelightfulMilkshakeCauldronBlock extends LayeredCauldronBlock {
	public static final Predicate<Biome.Precipitation> FALSE = (precipitation) -> false;

	public DelightfulMilkshakeCauldronBlock(CauldronInteraction.InteractionMap map) {
		super(Biome.Precipitation.NONE, map, Properties.ofFullCopy(Blocks.CAULDRON));
	}

	@Override
	public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
		return new ItemStack(Items.CAULDRON);
	}
}
