package net.brnbrd.delightful.common.item.food;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;

import net.brnbrd.delightful.common.item.IConfigured;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class DConsumableItem extends ConsumableItem implements IConfigured {
	public DConsumableItem(Item.Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
		super(properties, hasFoodEffectTooltip, hasCustomTooltip);
	}

	public DConsumableItem(Item.Properties properties) {
		super(properties, false, false);
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag isAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		this.enabledText(comps);
		super.appendHoverText(stack, level, display, tooltipOut, isAdvanced);
	}
}
