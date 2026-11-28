package net.brnbrd.delightful.compat.botania;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import velrondevs.botania.api.BotaniaAPI;
import velrondevs.botania.api.mana.ManaItemHandler;
import velrondevs.botania.common.entity.ManaBurstEntity;
import velrondevs.botania.registry.BotaniaSounds;
import velrondevs.botania.common.handler.PixieHandler;
import velrondevs.botania.registry.BotaniaItems;

/** Botania Revived (velrondevs.botania). Only loaded by {@link BotaniaCompat} when its classes exist. */
final class RevivedBotania implements BotaniaBridge {
	@Override
	public Tier manasteelTier() {
		return BotaniaAPI.instance().getManasteelItemTier();
	}

	@Override
	public Tier elementiumTier() {
		return BotaniaAPI.instance().getElementiumItemTier();
	}

	@Override
	public Tier terrasteelTier() {
		return BotaniaAPI.instance().getTerrasteelItemTier();
	}

	@Override
	public boolean requestManaExactForTool(ItemStack stack, Player player, int manaToGet, boolean remove) {
		return ManaItemHandler.instance().requestManaExactForTool(stack, player, manaToGet, remove);
	}

	@Override
	public Holder<Attribute> pixieSpawnChance() {
		return PixieHandler.PIXIE_SPAWN_CHANCE;
	}

	@Override
	public Entity createTerraBurst(Player player, int manaPerDamage) {
		ManaBurstEntity burst = new ManaBurstEntity(player);
		burst.setColor(0x20FF20);
		burst.setMana(manaPerDamage);
		burst.setStartingMana(manaPerDamage);
		burst.setMinManaLoss(40);
		burst.setManaLossPerTick(4F);
		burst.setGravity(0F);
		burst.setDeltaMovement(burst.getDeltaMovement().scale(7F));
		burst.setSourceLens(BotaniaItems.terraSword.getDefaultInstance());
		return burst;
	}

	@Override
	public SoundEvent terraBladeSound() {
		return BotaniaSounds.terraBlade;
	}
}
