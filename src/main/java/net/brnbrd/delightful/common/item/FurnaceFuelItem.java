package net.brnbrd.delightful.common.item;

import net.minecraft.world.level.block.entity.FuelValues;
import net.minecraft.world.item.ItemStackTemplate;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.InteractionResult;
import java.util.List;

import net.brnbrd.delightful.Util;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FurnaceFuelItem extends DItem {
	private final int fuelTime;

	public FurnaceFuelItem(Properties pProperties, int fuelTime) {
		super(pProperties);
		this.fuelTime = fuelTime;
	}

	public static InteractionResult useFuel(ItemStack stack, BlockEntity entity, @Nullable Player player) {
		if (
			stack.getItem() instanceof FurnaceFuelItem fuel &&
			fuel.enabled() &&
			entity instanceof AbstractFurnaceBlockEntity furnace &&
			furnace.getLevel() != null
		) {
			if (furnace.getLevel().isClientSide()) {
				return InteractionResult.SUCCESS;
			}
			ContainerData data = furnace.dataAccess;
			int newTime = data.get(0) + fuel.fuelTime + 1;
			data.set(0, newTime);
			data.set(1, newTime);
			furnace.setChanged();
			if (player == null || !player.getAbilities().instabuild) {
				ItemStackTemplate template = stack.getItem().getCraftingRemainder(stack);
				ItemStack remainder = template != null ? template.create() : ItemStack.EMPTY;
				stack.shrink(1);
				if (!remainder.isEmpty()) {
					if (player != null) {
						ItemHandlerHelper.giveItemToPlayer(player, remainder);
					} else {
						Block.popResource(furnace.getLevel(), furnace.getBlockPos().above(), remainder);
					}
				}
			}
			return InteractionResult.CONSUME;
		}
		return InteractionResult.FAIL;
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag isAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		if (this.enabled()) {
			comps.add(
				Util.delightfulTooltip("sneak_right")
					.withStyle(ChatFormatting.GRAY)
					.withStyle(ChatFormatting.UNDERLINE)
			);
			comps.add(
				Component.literal(String.valueOf(this.fuelTime / 20))
					.withStyle(ChatFormatting.YELLOW)
					.append(
						Util.delightfulTooltip("furnace_fuel_burn_time")
							.withStyle(ChatFormatting.WHITE)
					)
			);
		}
		super.appendHoverText(stack, level, display, tooltipOut, isAdvanced);
	}

	@Override
	public @NotNull InteractionResult useOn(UseOnContext con) {
		return useFuel(
			con.getItemInHand(),
			con.getLevel().getBlockEntity(con.getClickedPos()),
			con.getPlayer()
		);
	}

	@Override
	public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType, FuelValues fuelValues) {
		return this.fuelTime;
	}
}
