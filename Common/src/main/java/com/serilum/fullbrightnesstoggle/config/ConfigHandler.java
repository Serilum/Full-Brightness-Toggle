package com.serilum.fullbrightnesstoggle.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.fullbrightnesstoggle.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<>();

	@Entry(min = 1.0, max = 15.0, slider = true, percent = true) public static double fullBrightnessGamma = 15.0;
	@Entry public static boolean hideDarknessEffectWhileFullBright = false;
	@Entry(min = 0.0, max = 1.0, slider = true, percent = true) public static double fogBrightnessWhileFullBright = 0.0;

	public static void initConfig() {
		configMetaData.put("fullBrightnessGamma", Arrays.asList(
			"The brightness the hotkey sets. 1.0 is the vanilla maximum (100%), 15.0 is 1500%."
		));
		configMetaData.put("hideDarknessEffectWhileFullBright", Arrays.asList(
			"Whether the Darkness effect no longer darkens your screen while full brightness is on."
		));
		configMetaData.put("fogBrightnessWhileFullBright", Arrays.asList(
			"How much the fog is brightened while full brightness is on, so the distance does not fade to black."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}
