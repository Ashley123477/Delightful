package net.brnbrd.delightful.common.item.knife.compat.additionaladditions;

import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.Nullable;

public class RoseGoldKnifeItem extends DKnifeItem {

	public RoseGoldKnifeItem(Properties properties) {
		super(DelightfulItemTags.ROSE_GOLD_INGOT, DelightfulTiers.ROSE_GOLD, properties, Modid.AA);
	}

	// Crafted like Additional Additions' own rose gold tools (iron tool + rose gold ingot),
	// from a hand-written recipe in data/delightful/recipe/knives/rose_gold_knife.json.
	@Override
	public @Nullable RecipeType<?> getRecipeType() {
		return null;
	}
}
