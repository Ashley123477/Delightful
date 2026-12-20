package net.brnbrd.delightful.common.item.knife.compat.aether;

import net.minecraft.world.level.block.entity.FuelValues;
import javax.annotation.Nullable;

import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;

public class SkyrootKnifeItem extends AetherKnifeItem {
	public SkyrootKnifeItem(Properties properties) {
		super(DelightfulItemTags.SKYROOT_TOOL_CRAFTING, DelightfulTiers.SKYROOT.material(), properties);
	}

	@Override
	public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType, FuelValues fuelValues) {
		return 200;
	}
}
