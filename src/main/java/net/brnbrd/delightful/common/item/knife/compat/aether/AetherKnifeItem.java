package net.brnbrd.delightful.common.item.knife.compat.aether;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.Mods;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.Nullable;

public class AetherKnifeItem extends DKnifeItem {
	public AetherKnifeItem(@Nullable TagKey<Item> tag, ToolMaterial tier, Properties properties, Modid modid) {
		super(tag, tier, properties, modid, Modid.AE);
	}

	public AetherKnifeItem(@Nullable TagKey<Item> tag, ToolMaterial tier, Properties properties) {
		super(tag, tier, properties, Modid.AE);
	}

	@Override
	public Mods.Strategy getStrategy() {
		return Mods.Strategy.AND;
	}

	@Override
	public Ingredient getRod() {
		return Util.ingredient(DelightfulItemTags.SKYROOT_STICK);
	}
}
