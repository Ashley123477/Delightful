package net.brnbrd.delightful.common.block;

// import com.teamabnormals.neapolitan.core.other.NeapolitanCauldronInteractions; // TODO 26.1
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.minecraft.core.cauldron.CauldronInteraction;

public class DelightfulCauldronInteractions {
	public static CauldronInteraction.Dispatcher MATCHA_MILKSHAKE = new CauldronInteraction.Dispatcher();
	public static CauldronInteraction.Dispatcher SALMONBERRY_MILKSHAKE = new CauldronInteraction.Dispatcher();
	public static CauldronInteraction.Dispatcher SOURCE_BERRY_MILKSHAKE = new CauldronInteraction.Dispatcher();

	public static void registerCauldronInteractions() {
		// TODO 26.1:
		// NeapolitanCauldronInteractions.addMilkshakeInteractions(DelightfulItems.MATCHA_MILKSHAKE.get(), DelightfulBlocks.MATCHA_MILKSHAKE_CAULDRON.get(), DelightfulItems.MATCHA_ICE_CREAM.get(), MATCHA_MILKSHAKE.map());
		// NeapolitanCauldronInteractions.addMilkshakeInteractions(DelightfulItems.SALMONBERRY_MILKSHAKE.get(), DelightfulBlocks.SALMONBERRY_MILKSHAKE_CAULDRON.get(), DelightfulItems.SALMONBERRY_ICE_CREAM.get(), SALMONBERRY_MILKSHAKE.map());
		// NeapolitanCauldronInteractions.addMilkshakeInteractions(DelightfulItems.SOURCE_BERRY_MILKSHAKE.get(), DelightfulBlocks.SOURCE_BERRY_MILKSHAKE_CAULDRON.get(), DelightfulItems.SOURCE_BERRY_ICE_CREAM.get(), SOURCE_BERRY_MILKSHAKE.map());
	}
}
