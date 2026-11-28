package net.brnbrd.delightful;

import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.mana.ManaItem;
import velrondevs.botania.common.entity.ManaBurstEntity;
import velrondevs.botania.common.handler.PixieHandler;
import velrondevs.botania.registry.BotaniaItems;

/** Botania Revived (velrondevs.botania) hooks for {@link BotaniaGameChecks}. */
final class RevivedBotaniaChecks implements BotaniaGameChecks.Api {
	@Override
	public Holder<Attribute> pixieSpawnChance() {
		return PixieHandler.PIXIE_SPAWN_CHANCE;
	}

	@Override
	public ItemStack manaTablet() {
		return new ItemStack(BotaniaItems.manaTablet);
	}

	@Override
	public BotaniaGameChecks.Mana mana(ItemStack stack) {
		ManaItem mana = stack.getCapability(BotaniaCapabilities.MANA_ITEM);
		return mana == null ? null : new BotaniaGameChecks.Mana() {
			@Override
			public int get() {
				return mana.getMana();
			}

			@Override
			public void add(int amount) {
				mana.addMana(amount);
			}
		};
	}

	@Override
	public boolean hasTerraBurstNear(GameTestHelper helper, Player player) {
		return helper.getLevel().getEntitiesOfClass(ManaBurstEntity.class, player.getBoundingBox().inflate(4)).stream()
			.anyMatch(burst -> burst.getSourceLens().is(BotaniaItems.terraSword));
	}
}
