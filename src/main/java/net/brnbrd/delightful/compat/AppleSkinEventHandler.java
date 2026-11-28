package net.brnbrd.delightful.compat;

import net.brnbrd.delightful.common.events.PieEvents;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import squeek.appleskin.api.event.TooltipOverlayEvent;

public class AppleSkinEventHandler {
	@SubscribeEvent(priority = EventPriority.LOWEST)
	public void onPreTooltipEvent(TooltipOverlayEvent.Pre e) {
		e.setCanceled(PieEvents.isCompatPie(e.itemStack));
	}
}
