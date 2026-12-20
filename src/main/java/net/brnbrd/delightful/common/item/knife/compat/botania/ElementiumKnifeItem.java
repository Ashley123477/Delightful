package net.brnbrd.delightful.common.item.knife.compat.botania;

import net.brnbrd.delightful.Util;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.brnbrd.delightful.compat.botania.BotaniaCompat;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.Holder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

public class ElementiumKnifeItem extends ManasteelKnifeItem {

	public ElementiumKnifeItem(Properties properties, TagKey<Item> tag, ToolMaterial tier) {
		super(properties, tag, tier);
	}

	@Override
	public Ingredient getRod() {
		return Util.ingredient(DelightfulItemTags.DREAMWOOD_TWIG);
	}

	@NotNull
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> getDefaultAttributeModifiers(@NotNull EquipmentSlot slot) {
		var ret = super.getDefaultAttributeModifiers(slot);
		if (enabled() && slot == EquipmentSlot.MAINHAND) {
			ret = HashMultimap.create(ret);
			BotaniaCompat.handlePixies(ret);
		}
		return ret;
	}
}