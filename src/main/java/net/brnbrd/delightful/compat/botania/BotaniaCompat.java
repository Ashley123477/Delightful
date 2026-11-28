package net.brnbrd.delightful.compat.botania;

import com.google.common.collect.Multimap;
import com.mojang.logging.LogUtils;
import java.util.function.Supplier;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.knife.compat.botania.ElementiumKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.botania.ManasteelKnifeItem;
import net.brnbrd.delightful.common.item.knife.compat.botania.TerraKnifeItem;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.brnbrd.delightful.network.DPacketHandler;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import org.jetbrains.annotations.Nullable;

/**
 * Botania support. Works with both the original Botania (vazkii.botania) and Botania Revived
 * (velrondevs.botania), which share the "botania" mod id. This class must not reference either
 * package directly; everything goes through {@link BotaniaBridge}.
 */
public class BotaniaCompat {
	public static final Supplier<Item> MANASTEEL =
		() -> new ManasteelKnifeItem(new Item.Properties(), DelightfulItemTags.ingot("manasteel"), manasteel().get());
	public static final Supplier<Item> ELEMENTIUM =
		() -> new ElementiumKnifeItem(new Item.Properties(), DelightfulItemTags.ingot("elementium"), elementium().get());
	public static final Supplier<Item> TERRA =
		() -> new TerraKnifeItem(new Item.Properties(), DelightfulItemTags.ingot("terrasteel"), terrasteel().get());

	private static boolean resolved;
	@Nullable private static BotaniaBridge bridge;

	/** Whether a supported Botania API is present. Check together with {@code Modid.BTA.loaded()}. */
	public static boolean available() {
		return bridge() != null;
	}

	@Nullable
	private static synchronized BotaniaBridge bridge() {
		if (!resolved) {
			resolved = true;
			bridge = load("vazkii.botania.api.BotaniaAPI", "net.brnbrd.delightful.compat.botania.VazkiiBotania");
			if (bridge == null) {
				bridge = load("velrondevs.botania.api.BotaniaAPI", "net.brnbrd.delightful.compat.botania.RevivedBotania");
			}
			if (bridge == null) {
				LogUtils.getLogger().warn("Delightful: a mod with the id 'botania' is loaded, but neither the Botania nor the Botania Revived API was found. Botania knives are disabled.");
			}
		}
		return bridge;
	}

	@Nullable
	private static BotaniaBridge load(String apiClass, String bridgeClass) {
		ClassLoader loader = BotaniaCompat.class.getClassLoader();
		try {
			Class.forName(apiClass, false, loader);
		} catch (ClassNotFoundException | LinkageError e) {
			return null;
		}
		try {
			return (BotaniaBridge) Class.forName(bridgeClass, true, loader).getDeclaredConstructor().newInstance();
		} catch (ReflectiveOperationException | LinkageError e) {
			LogUtils.getLogger().error("Delightful: failed to set up Botania support through {}", bridgeClass, e);
			return null;
		}
	}

	private static BotaniaBridge api() {
		BotaniaBridge api = bridge();
		if (api == null) {
			throw new IllegalStateException("Botania API is not available");
		}
		return api;
	}

	public static Supplier<Tier> manasteel() {
		return () -> api().manasteelTier();
	}

	public static Supplier<Tier> elementium() {
		return () -> api().elementiumTier();
	}

	public static Supplier<Tier> terrasteel() {
		return () -> api().terrasteelTier();
	}

	public static void sendServerMessage() {
		DPacketHandler.sendLeftClick();
	}

	public static int damageItemIfPossible(ItemStack stack, int amount, LivingEntity entity, int manaPerDamage) {
		if (entity instanceof Player player) {
			while (amount > 0 && requestManaExactForTool(stack, player, manaPerDamage, true)) {
				amount--;
			}
		}
		return amount;
	}

	public static boolean requestManaExactForTool(ItemStack stack, Player player, int manaToGet, boolean remove) {
		return api().requestManaExactForTool(stack, player, manaToGet, remove);
	}

	public static void handlePixies(Multimap<Holder<Attribute>, AttributeModifier> ret) {
		ret.put(
			api().pixieSpawnChance(),
			new AttributeModifier(Util.delight("elementium_knife_pixies"), 0.05, AttributeModifier.Operation.ADD_VALUE)
		);
	}

	public static boolean trySpawnBurst(Player player, ItemStack stack, int manaPerDamage, float attackStr) {
		if (attackStr == 1) {
			BotaniaBridge api = api();
			player.level().addFreshEntity(api.createTerraBurst(player, manaPerDamage));
			stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
			player.level().playSound(
				null,
				player.getX(),
				player.getY(),
				player.getZ(),
				api.terraBladeSound(),
				SoundSource.PLAYERS,
				1F,
				1F
			);
			return true;
		}
		return false;
	}
}
