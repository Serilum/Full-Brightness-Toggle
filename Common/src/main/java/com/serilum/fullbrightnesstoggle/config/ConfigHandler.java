package com.serilum.fullbrightnesstoggle.config;

import com.natamus.collective.config.DuskConfig;
import com.serilum.fullbrightnesstoggle.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<>();

	@Entry(min = 1.0, max = 15.0) public static double fullBrightnessGamma = 15.0;
	@Entry public static boolean hideDarknessEffectWhileFullBright = false;

	public static void initConfig() {
		configMetaData.put("fullBrightnessGamma", Arrays.asList(
			"The brightness the hotkey sets. 1.0 is the vanilla maximum (100%), 15.0 is 1500%."
		));
		configMetaData.put("hideDarknessEffectWhileFullBright", Arrays.asList(
			"Whether the Darkness effect no longer darkens your screen while full brightness is on."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}
