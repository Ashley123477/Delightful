package net.brnbrd.delightful.common.item;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

public class DItem extends Item implements IConfigured {
	public DItem(Item.Properties prop) {
		super(prop);
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag pIsAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		this.enabledText(comps);
		super.appendHoverText(stack, level, display, tooltipOut, pIsAdvanced);
	}
}
