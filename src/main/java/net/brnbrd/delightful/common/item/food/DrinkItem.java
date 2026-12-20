package net.brnbrd.delightful.common.item.food;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.InteractionResult;
import java.util.List;

import net.brnbrd.delightful.common.item.IConfigured;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.item.DrinkableItem;

public class DrinkItem extends DrinkableItem implements IConfigured {
	public DrinkItem(Item.Properties properties, boolean hasPotionEffectTooltip, boolean hasCustomTooltip) {
		super(properties, hasPotionEffectTooltip, hasCustomTooltip);
	}

	@Override
	public @NotNull InteractionResult use(@NotNull Level world, @NotNull Player player, @NotNull InteractionHand hand) {
		return ItemUtils.startUsingInstantly(world, player, hand);
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag pIsAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		this.enabledText(comps);
		super.appendHoverText(stack, level, display, tooltipOut, pIsAdvanced);
	}
}
