package com.serilum.fullbrightnesstoggle.forge.events;

import com.serilum.fullbrightnesstoggle.events.ToggleEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

import java.lang.invoke.MethodHandles;

public class ForgeToggleEvent {
	public static void registerEventsInBus() {
		// BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeToggleEvent.class);

		TickEvent.ClientTickEvent.Post.BUS.addListener(ForgeToggleEvent::onClientTick);
	}

	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent.Post e) {
		ToggleEvent.onClientTick();
	}
}
