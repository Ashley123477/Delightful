package net.brnbrd.delightful.common.item.knife.compat.aether;

import java.util.Iterator;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

public class ZaniteKnifeItem extends AetherKnifeItem {
	public ZaniteKnifeItem(Properties properties) {
		super(DelightfulItemTags.GEMS_ZANITE, DelightfulTiers.ZANITE.material(), properties);
	}

	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
		Multimap<Holder<Attribute>, AttributeModifier> map = super.getAttributeModifiers(slot, stack);
		ImmutableMultimap.Builder<Holder<Attribute>, AttributeModifier> builder = ImmutableMultimap.builder();
		if (this.enabled() && slot == EquipmentSlot.MAINHAND) {
			builder.putAll(map);
			builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(
				Util.delight("zanite_damage_bonus"),
				calculateIncrease(map, stack),
				AttributeModifier.Operation.ADD_VALUE)
			);
			return builder.build();
		}
		return map;
	}

	private int calculateIncrease(Multimap<Holder<Attribute>, AttributeModifier> map, ItemStack stack) {
		double baseDamage = 0.0;
		for (Iterator<AttributeModifier> it = map.get(Attributes.ATTACK_DAMAGE).stream().iterator(); it.hasNext();) {
			AttributeModifier modifier = it.next();
			baseDamage += modifier.amount();
		}
		double boostedDamage = baseDamage * (2.0 * ((double) stack.getDamageValue()) / ((double) stack.getMaxDamage()) + 0.5);
		boostedDamage -= baseDamage;
		if (boostedDamage < 0.0) {
			boostedDamage = 0.0;
		}
		return (int) Math.round(boostedDamage);
	}
}
