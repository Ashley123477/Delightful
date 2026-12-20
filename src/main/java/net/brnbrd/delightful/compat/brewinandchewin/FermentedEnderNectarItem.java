package net.brnbrd.delightful.compat.brewinandchewin;

import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.food.EnderNectarItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.Configuration;

public class FermentedEnderNectarItem extends DBoozeItem {
	public FermentedEnderNectarItem(Fluid fluid, Properties properties) {
		super(fluid, properties);
	}

	@Override
	public void affectConsumer(LivingEntity consumer, int duration, int potency) {
		super.affectConsumer(consumer, duration, potency);
		if (consumer instanceof ServerPlayer player) EnderNectarItem.openChest(player);
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag pIsAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		if (Configuration.ENABLE_FOOD_EFFECT_TOOLTIP.get()) {
			comps.add(Util.fdTooltip(Util.name(this)).withStyle(ChatFormatting.BLUE));
		}
		super.appendHoverText(stack, level, display, tooltipOut, pIsAdvanced);
	}
}
