package net.brnbrd.delightful.common.item;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;

import net.brnbrd.delightful.compat.Modid;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

public class CompatItem extends Item implements IConfigured {
	private final Modid[] modid;

	public CompatItem(Properties properties, Modid... modid) {
		super(properties);
		this.modid = modid;
	}

	public Modid[] getModid() {
		return this.modid;
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag isAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		if (this.enabledText(comps)) {
			super.appendHoverText(stack, level, display, tooltipOut, isAdvanced);
		}
	}
}
