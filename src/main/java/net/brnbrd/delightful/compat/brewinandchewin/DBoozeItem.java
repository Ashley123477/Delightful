package net.brnbrd.delightful.compat.brewinandchewin;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;

import net.brnbrd.delightful.common.item.IConfigured;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import umpaz.brewinandchewin.common.item.BoozeItem;

public class DBoozeItem extends BoozeItem implements IConfigured {
	public DBoozeItem(Fluid fluid, Item.Properties properties) {
		super(() -> fluid, properties);
	}

	@Override
	public @NotNull Modid[] getModid() {
		return new Modid[]{Modid.BC};
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag pIsAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		this.enabledText(comps);

		super.appendHoverText(stack, level, display, tooltipOut, pIsAdvanced);
	}
}
