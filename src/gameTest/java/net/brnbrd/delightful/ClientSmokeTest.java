package net.brnbrd.delightful;

import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;

@EventBusSubscriber(modid = Delightful.MODID, value = Dist.CLIENT)
public class ClientSmokeTest {
	private static int titleTicks;

	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event) {
		if (!Boolean.getBoolean("delightful.clientSmoke")) return;
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.getOverlay() == null && minecraft.screen instanceof AccessibilityOnboardingScreen) {
			minecraft.setScreen(new TitleScreen());
		}
		if (minecraft.getOverlay() == null && minecraft.screen instanceof TitleScreen && ++titleTicks >= 40) {
			for (var block : new Block[]{
				DelightfulBlocks.QUARTZ_CABINET.get(),
				DelightfulBlocks.BASALT_CABINET.get()}) {
				var state = block.defaultBlockState();
				var entity = ((CabinetBlock) block).newBlockEntity(BlockPos.ZERO, state);
				if (entity == null || !entity.getType().isValid(state)) throw new IllegalStateException("Invalid cabinet on client: " + block);
			}
			Delightful.getLogger().info("Client cabinet block entity check passed");
			Delightful.getLogger().info("Client startup smoke test passed");
			minecraft.stop();
		}
	}
}
