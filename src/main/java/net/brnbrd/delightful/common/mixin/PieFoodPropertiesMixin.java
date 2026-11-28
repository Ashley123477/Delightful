package net.brnbrd.delightful.common.mixin;

import net.brnbrd.delightful.common.DelightfulConfig;
import net.brnbrd.delightful.common.events.PieEvents;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.extensions.IItemExtension;
import org.spongepowered.asm.mixin.Mixin;
import vectorwing.farmersdelight.common.tag.ModTags;

@Mixin(Item.class)
public abstract class PieFoodPropertiesMixin implements IItemExtension {
	@Override
	public FoodProperties getFoodProperties(ItemStack stack, LivingEntity entity) {
		if (stack.is(ModTags.Items.PIES) && DelightfulConfig.PIE_EDIBLE_MIXIN.get()
			&& (!stack.is(DelightfulItemTags.COMPAT_PIES) || PieEvents.isCompatPie(stack))) {
			return null;
		}
		return stack.get(DataComponents.FOOD);
	}
}
