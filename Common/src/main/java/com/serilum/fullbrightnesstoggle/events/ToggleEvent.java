package com.serilum.fullbrightnesstoggle.events;

import com.serilum.collective.functions.GameSettingsFunctions;
import com.serilum.collective.functions.KeyMappingFunctions;
import com.serilum.fullbrightnesstoggle.config.ConfigHandler;
import com.serilum.fullbrightnesstoggle.data.Constants;
import com.serilum.fullbrightnesstoggle.data.Variables;
import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;

public class ToggleEvent {
	private static final Minecraft mc = Minecraft.getInstance();
	private static double initialGamma = -1;
	private static boolean restoreFullBrightAfterSave = false;
	private static boolean wasFullBrightLastTick = false;
	private static Screen lastScreen = null;
	private static double gammaResetByOpenedScreen = -1;

	public static void onClientTick() {
		Options options = mc.options;
		Screen screen = mc.gui.screen();

		if (screen != lastScreen) {
			double gamma = GameSettingsFunctions.getGamma(options);

			if (screen != null && wasFullBrightLastTick && gamma != Variables.fullBrightGamma) {
				gammaResetByOpenedScreen = gamma;
			}
			else if (screen == null && gammaResetByOpenedScreen >= 0) {
				if (gamma == gammaResetByOpenedScreen) {
					GameSettingsFunctions.setGamma(options, Variables.fullBrightGamma);
					options.save();
				}

				gammaResetByOpenedScreen = -1;
			}

			lastScreen = screen;
		}

		if (KeyMappingFunctions.consumePress(Constants.hotkey)) {
			onHotkeyPress();
		}

		wasFullBrightLastTick = Util.isFullBright();
	}

	public static void onMainMenuLoaded() {
		if (initialGamma >= 0) {
			return;
		}

		Options options = mc.options;

		initialGamma = Math.min(GameSettingsFunctions.getGamma(options), 1.0F);

		if (Util.wasLastStateFullBright()) {
			Variables.fullBrightGamma = ConfigHandler.fullBrightnessGamma;
			GameSettingsFunctions.setGamma(options, Variables.fullBrightGamma);
		}
	}

	// options.txt only accepts a gamma up to 1.0, so the player's own brightness is written instead of being dropped.
	public static void onOptionsSaveStart(Options options) {
		if (initialGamma < 0 || GameSettingsFunctions.getGamma(options) != Variables.fullBrightGamma) {
			return;
		}

		GameSettingsFunctions.setGamma(options, initialGamma);
		restoreFullBrightAfterSave = true;
	}

	public static void onOptionsSaveEnd(Options options) {
		if (!restoreFullBrightAfterSave) {
			return;
		}

		GameSettingsFunctions.setGamma(options, Variables.fullBrightGamma);
		restoreFullBrightAfterSave = false;
	}

	public static void onHotkeyPress() {
		if (mc.gui.screen() != null) {
			return;
		}

		Options options = mc.options;
		if (initialGamma < 0) {
			if (GameSettingsFunctions.getGamma(options) >= 1.0F) {
				initialGamma = 1.0F;
				GameSettingsFunctions.setGamma(options, 1.0F);
			}
			else {
				initialGamma = GameSettingsFunctions.getGamma(options);
			}
		}

		boolean fullBright = false;
		if (GameSettingsFunctions.getGamma(options) != initialGamma && GameSettingsFunctions.getGamma(options) != Variables.fullBrightGamma) {
			initialGamma = GameSettingsFunctions.getGamma(options);
			fullBright = true;
		}

		if (GameSettingsFunctions.getGamma(options) == initialGamma || fullBright) {
			Variables.fullBrightGamma = ConfigHandler.fullBrightnessGamma;
			GameSettingsFunctions.setGamma(options, Variables.fullBrightGamma);
			Util.saveLastStateToConfig(true);
		}
		else {
			GameSettingsFunctions.setGamma(options, initialGamma);
			Util.saveLastStateToConfig(false);
		}
	}
}
