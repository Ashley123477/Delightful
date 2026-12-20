package net.brnbrd.delightful.common.events;

import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public class KnifeEvents {
	@SubscribeEvent
	void onKnifeAttributes(ItemAttributeModifierEvent event) {
		if (event.getItemStack().getItem() instanceof DKnifeItem knife
			&& event.getDefaultModifiers().equals(knife.getBaseAttributeModifiers())) {
			knife.getDefaultAttributeModifiers(event.getItemStack()).modifiers().forEach(entry ->
				event.replaceModifier(entry.attribute(), entry.modifier(), entry.slot()));
		}
	}

	// Twilight Forest, Nether's Exoticism, Create Stuff & Additions Compat
	@SubscribeEvent
	void onFireKnife(LivingDamageEvent.Post e) {
		if (
			e.getInflictedDamage() > 0 &&
			(e.getSource().is(DamageTypes.PLAYER_ATTACK) || e.getSource().is(DamageTypes.MOB_ATTACK)
				|| e.getSource().is(DamageTypes.MOB_ATTACK_NO_AGGRO)) &&
			e.getSource().getEntity() instanceof LivingEntity living &&
			e.getSource().getDirectEntity() == living &&
			living.getMainHandItem().is(DelightfulItemTags.FIRE_KNIVES) &&
			!e.getEntity().fireImmune()
		) {
			e.getEntity().igniteForSeconds(15);
		}
	}
}
