package com.serilum.fullbrightnesstoggle.neoforge.events;

import com.serilum.fullbrightnesstoggle.events.ToggleEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

public class NeoForgeToggleEvent {
	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post e) {
		ToggleEvent.onClientTick();
	}
}
