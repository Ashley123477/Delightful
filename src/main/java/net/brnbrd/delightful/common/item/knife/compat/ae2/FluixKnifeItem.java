package net.brnbrd.delightful.common.item.knife.compat.ae2;

import net.minecraft.world.item.ItemInstance;
import java.util.List;

import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jetbrains.annotations.Nullable;

public class FluixKnifeItem extends DKnifeItem {
	public FluixKnifeItem(Properties properties) {
		super(DelightfulItemTags.FLUIX_BLOCK, DelightfulTiers.FLUIX.material(), properties, Modid.AE2);
	}

	@Override
	public int getEnchantmentLevel(ItemInstance stack, Holder<Enchantment> enchantment) {
		if (enchantment.is(Enchantments.LOOTING)) {
			return Math.max(1, super.getEnchantmentLevel(stack, enchantment));
		}
		return super.getEnchantmentLevel(stack, enchantment);
	}

	@Override
	public List<Component> getTools() {
		return List.of(Component.literal("Always has at least ").append(Component.translatable("enchantment.minecraft.looting")));
	}

	@Override
	public @Nullable RecipeType<?> getRecipeType() {
		return RecipeType.SMITHING;
	}
}
