package com.serilum.fullbrightnesstoggle;

import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.fullbrightnesstoggle.neoforge.config.IntegrateNeoForgeConfig;
import com.serilum.fullbrightnesstoggle.neoforge.events.NeoForgeToggleEvent;
import com.serilum.fullbrightnesstoggle.util.Reference;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;

@Mod(Reference.MOD_ID)
public class ModNeoForge {
	
	public ModNeoForge(IEventBus modEventBus) {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		if (!FMLEnvironment.getDist().equals(Dist.CLIENT)) {
			return;
		}


		modEventBus.addListener(this::loadComplete);
		ModCommon.registerHotkeys();

		setGlobalConstants();
		ModCommon.init();

		IntegrateNeoForgeConfig.registerScreen(ModLoadingContext.get());

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void loadComplete(final FMLLoadCompleteEvent event) {
		NeoForge.EVENT_BUS.register(NeoForgeToggleEvent.class);
	}

	private static void setGlobalConstants() {

	}
}