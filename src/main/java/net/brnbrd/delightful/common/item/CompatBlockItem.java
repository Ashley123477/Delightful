package net.brnbrd.delightful.common.item;

import java.util.List;

import net.brnbrd.delightful.compat.Modid;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

public class CompatBlockItem extends BlockItem implements IConfigured {
	private final Modid[] modid;

	public CompatBlockItem(Block block, Item.Properties props, Modid... modid) {
		super(block, props);
		this.modid = modid;
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull List<Component> comps, @NotNull TooltipFlag pIsAdvanced) {
		this.enabledText(comps);
		super.appendHoverText(stack, level, comps, pIsAdvanced);
	}

	@Override
	public Modid[] getModid() {
		return modid;
	}
}
