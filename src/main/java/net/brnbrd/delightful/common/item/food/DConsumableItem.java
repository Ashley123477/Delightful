package net.brnbrd.delightful.common.item.food;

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
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull List<Component> comps, @NotNull TooltipFlag isAdvanced) {
		this.enabledText(comps);
		super.appendHoverText(stack, level, comps, isAdvanced);
	}
}
