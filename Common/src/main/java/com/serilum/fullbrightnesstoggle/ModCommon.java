package com.serilum.fullbrightnesstoggle;


import com.serilum.collective.globalcallbacks.MainMenuLoadedCallback;
import com.serilum.collective.services.Services;
import com.serilum.fullbrightnesstoggle.config.ConfigHandler;
import com.serilum.fullbrightnesstoggle.data.Constants;
import com.serilum.fullbrightnesstoggle.events.ToggleEvent;
import com.mojang.blaze3d.platform.InputConstants;

public class ModCommon {

	public static void init() {
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		MainMenuLoadedCallback.MAIN_MENU_LOADED.register(() -> {
			ToggleEvent.onMainMenuLoaded();
		});
	}

	public static void registerHotkeys() {
		Constants.hotkey = Services.REGISTERKEYMAPPING.registerKeyMapping("collective.fullbrightnesstoggle.key.togglebrightness", InputConstants.KEY_G,"key.categories.misc");
	}
}