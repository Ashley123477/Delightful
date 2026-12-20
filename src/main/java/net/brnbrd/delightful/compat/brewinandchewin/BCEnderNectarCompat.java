package net.brnbrd.delightful.compat.brewinandchewin;

import net.brnbrd.delightful.common.item.DelightfulItems;
import java.util.function.Supplier;

import net.brnbrd.delightful.common.fluid.DelightfulFluids;
import net.brnbrd.delightful.common.item.food.Nutrition;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class BCEnderNectarCompat {
	public static final Supplier<Item> ENDER_NECTAR = () ->
		new FermentedEnderNectarItem(DelightfulFluids.ENDER_NECTAR.get(),
			DelightfulItems.props()
				.food(Nutrition.ENDER_NECTAR.food(), Nutrition.ENDER_NECTAR.consumable())
				.stacksTo(16)
				.craftRemainder(Items.GLASS_BOTTLE)
	);
}
