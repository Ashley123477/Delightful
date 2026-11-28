package net.brnbrd.delightful;

import net.brnbrd.delightful.common.item.knife.Knives;
import net.brnbrd.delightful.common.item.knife.compat.botania.ManasteelKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.botania.TerraKnifeItem;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.brnbrd.delightful.compat.botania.BotaniaCompat;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;

/**
 * Botania knife checks shared by the original Botania and Botania Revived. The parts that touch
 * either API live in {@link Api} implementations, picked by which API classes are present.
 */
public class BotaniaGameChecks {
	public interface Mana {
		int get();

		void add(int amount);
	}

	public interface Api {
		Holder<Attribute> pixieSpawnChance();

		ItemStack manaTablet();

		Mana mana(ItemStack stack);

		boolean hasTerraBurstNear(GameTestHelper helper, Player player);
	}

	public static void check(GameTestHelper helper) {
		helper.assertTrue(BotaniaCompat.available(), "Botania API not detected");
		check(helper, api());
	}

	private static Api api() {
		try {
			Class.forName("vazkii.botania.api.BotaniaAPI", false, BotaniaGameChecks.class.getClassLoader());
			return new VazkiiBotaniaChecks();
		} catch (ClassNotFoundException e) {
			return new RevivedBotaniaChecks();
		}
	}

	private static void check(GameTestHelper helper, Api api) {
		for (var item : new Item[]{Knives.MANASTEEL.get(), Knives.ELEMENTIUM.get(), Knives.TERRA.get()}) {
			helper.assertTrue(item instanceof ManasteelKnifeItem && ((ManasteelKnifeItem) item).enabled(), "Botania knife unavailable");
			helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.delight("knives/" + Util.name(item))).isPresent(),
				"Botania knife recipe missing");
		}
		helper.assertTrue(new ItemStack(Knives.ELEMENTIUM.get()).getAttributeModifiers().modifiers().stream()
			.anyMatch(entry -> entry.attribute().equals(api.pixieSpawnChance()) && entry.modifier().amount() == 0.05), "Elementium pixie chance missing");
		var player = helper.makeMockPlayer(GameType.SURVIVAL);
		ItemStack tablet = api.manaTablet();
		var mana = api.mana(tablet);
		helper.assertTrue(mana != null, "Mana tablet capability missing");
		mana.add(1000);
		player.getInventory().setItem(1, tablet);
		ItemStack knife = new ItemStack(Knives.MANASTEEL.get());
		player.setItemInHand(InteractionHand.MAIN_HAND, knife);
		knife.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
		helper.assertTrue(knife.getDamageValue() == 0 && mana.get() == 940, "Manasteel did not consume mana instead of durability");
		knife.setDamageValue(3);
		knife.getItem().inventoryTick(knife, helper.getLevel(), player, 0, true);
		helper.assertTrue(knife.getDamageValue() == 2 && mana.get() == 820, "Manasteel mana repair failed");
		mana.add(-mana.get());
		knife.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
		helper.assertTrue(knife.getDamageValue() == 3, "Empty mana tablet should allow durability damage");
		ItemStack terra = new ItemStack(Knives.TERRA.get());
		player.setItemInHand(InteractionHand.MAIN_HAND, terra);
		var terraKnife = (TerraKnifeItem) terra.getItem();
		helper.assertTrue(!terraKnife.handle(player, terra, 0.5F), "Terra burst ignored cooldown");
		helper.assertTrue(terraKnife.handle(player, terra, 1F), "Terra burst did not spawn");
		helper.assertTrue(terra.getDamageValue() == 1, "Terra burst durability cost changed");
		helper.assertTrue(api.hasTerraBurstNear(helper, player), "Terra burst has no functioning blade lens");
		player.discard();
	}
}
