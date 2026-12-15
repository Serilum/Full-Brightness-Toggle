package com.serilum.fullbrightnesstoggle.forge.events;

import com.serilum.fullbrightnesstoggle.events.ToggleEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeToggleEvent {
	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent e) {
		if (!e.phase.equals(TickEvent.Phase.END)) {
			return;
		}

		ToggleEvent.onClientTick();
	}
}
