package net.brnbrd.delightful.common.item.knife.compat.forbidden_arcanus;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.item.crafting.Ingredient;

public class DracoArcanusKnifeItem extends DKnifeItem {
	public DracoArcanusKnifeItem(Properties properties) {
		super(DelightfulItemTags.DRAGON_SCALE, DelightfulTiers.DRACO_ARCANUS.material(), properties, Modid.FA);
	}

	@Override
	public Ingredient getRod() {
		return Util.ingredient(DelightfulItemTags.DRACO_ARCANUS_STAFF);
	}
}
