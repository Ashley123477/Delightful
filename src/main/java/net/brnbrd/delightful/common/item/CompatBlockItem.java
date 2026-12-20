package net.brnbrd.delightful.common.item;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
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
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag pIsAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		this.enabledText(comps);
		super.appendHoverText(stack, level, display, tooltipOut, pIsAdvanced);
	}

	@Override
	public Modid[] getModid() {
		return modid;
	}
}
