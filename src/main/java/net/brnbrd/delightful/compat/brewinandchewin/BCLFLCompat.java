package net.brnbrd.delightful.compat.brewinandchewin;

import net.brnbrd.delightful.common.item.DelightfulItems;
import java.util.function.Supplier;

import net.brnbrd.delightful.common.fluid.DelightfulFluids;
import net.brnbrd.delightful.common.item.food.Nutrition;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class BCLFLCompat {
	public static final Supplier<Item> AGED_ROE = () ->
		new AgedRoeItem(DelightfulFluids.AGED_ROE.get(),
			DelightfulItems.props()
				.stacksTo(16)
				.food(Nutrition.AGED_ROE.food(), Nutrition.AGED_ROE.consumable())
				.craftRemainder(Items.GLASS_BOTTLE)
		);
	public static final Supplier<Item> CAVIAR = () ->
		new CaviarItem(DelightfulFluids.CAVIAR.get(),
			DelightfulItems.props()
				.stacksTo(16)
				.food(Nutrition.CAVIAR.food(), Nutrition.CAVIAR.consumable())
				.craftRemainder(Items.GLASS_BOTTLE)
		);
}
