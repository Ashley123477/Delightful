package net.brnbrd.delightful.common.item.knife.compat.aether.ancient_aether;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.brnbrd.delightful.Util;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public interface ValkyrumReach {

	default Multimap<Holder<Attribute>, AttributeModifier> extendReachModifier(Multimap<Holder<Attribute>, AttributeModifier> map, EquipmentSlot slot) {
		if (slot == EquipmentSlot.MAINHAND) {
			ImmutableMultimap.Builder<Holder<Attribute>, AttributeModifier> attributeBuilder = ImmutableMultimap.builder();
			attributeBuilder.putAll(map);
			attributeBuilder.put(Attributes.BLOCK_INTERACTION_RANGE, new AttributeModifier(
				Util.delight("block_reach"),
				getModifier(),
				AttributeModifier.Operation.ADD_VALUE
			));
			attributeBuilder.put(Attributes.ENTITY_INTERACTION_RANGE, new AttributeModifier(
				Util.delight("entity_reach"),
				getModifier(),
				AttributeModifier.Operation.ADD_VALUE
			));
			map = attributeBuilder.build();
		}
		return map;
	}

	private double getModifier() {
		return 1;
	}
}
