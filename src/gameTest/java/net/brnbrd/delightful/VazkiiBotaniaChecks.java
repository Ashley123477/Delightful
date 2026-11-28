package net.brnbrd.delightful;

import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import vazkii.botania.api.mana.ManaItem;
import vazkii.botania.common.entity.ManaBurstEntity;
import vazkii.botania.common.handler.PixieHandler;
import vazkii.botania.common.item.BotaniaItems;

/** Original Botania (vazkii.botania) hooks for {@link BotaniaGameChecks}. */
final class VazkiiBotaniaChecks implements BotaniaGameChecks.Api {
	@Override
	public Holder<Attribute> pixieSpawnChance() {
		return PixieHandler.PIXIE_SPAWN_CHANCE;
	}

	@Override
	public ItemStack manaTablet() {
		return new ItemStack(BotaniaItems.MANA_TABLET);
	}

	@Override
	public BotaniaGameChecks.Mana mana(ItemStack stack) {
		ManaItem mana = ManaItem.LOOKUP.find(stack);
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
			.anyMatch(burst -> burst.getSourceLens().is(BotaniaItems.TERRA_BLADE));
	}
}
