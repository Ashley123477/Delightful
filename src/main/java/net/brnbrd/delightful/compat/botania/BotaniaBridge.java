package net.brnbrd.delightful.compat.botania;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

/**
 * The parts of Botania's API Delightful uses. Both the original Botania (vazkii.botania) and
 * Botania Revived (velrondevs.botania) register the "botania" mod id under different packages,
 * so each gets its own implementation and nothing outside it may reference either package.
 */
public interface BotaniaBridge {
	Tier manasteelTier();

	Tier elementiumTier();

	Tier terrasteelTier();

	boolean requestManaExactForTool(ItemStack stack, Player player, int manaToGet, boolean remove);

	Holder<Attribute> pixieSpawnChance();

	/** A Terra Blade-style mana burst fired by the player, not yet added to the level. */
	Entity createTerraBurst(Player player, int manaPerDamage);

	SoundEvent terraBladeSound();
}
