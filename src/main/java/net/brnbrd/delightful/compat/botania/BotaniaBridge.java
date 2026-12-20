package net.brnbrd.delightful.compat.botania;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;

// Botania and Botania Revived use different packages
public interface BotaniaBridge {
	ToolMaterial manasteelTier();

	ToolMaterial elementiumTier();

	ToolMaterial terrasteelTier();

	boolean requestManaExactForTool(ItemStack stack, Player player, int manaToGet, boolean remove);

	Holder<Attribute> pixieSpawnChance();

	Entity createTerraBurst(Player player, int manaPerDamage);

	SoundEvent terraBladeSound();
}
