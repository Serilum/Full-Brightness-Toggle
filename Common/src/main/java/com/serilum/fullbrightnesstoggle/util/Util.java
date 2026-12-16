package com.serilum.fullbrightnesstoggle.util;

import com.serilum.collective.functions.DataFunctions;
import com.serilum.collective.functions.GameSettingsFunctions;
import com.serilum.fullbrightnesstoggle.config.ConfigHandler;
import com.serilum.fullbrightnesstoggle.data.Variables;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Util {
	private static final String configDirPath = DataFunctions.getConfigDirectory() + File.separator + Reference.MOD_ID;
	private static final File configDir = new File(configDirPath);
	private static final String stateConfigFilePath = configDirPath + File.separator + "laststate.txt";
	private static final File stateConfigFile = new File(stateConfigFilePath);

	public static boolean isFullBright() {
		return GameSettingsFunctions.getGamma(Minecraft.getInstance().options) == Variables.fullBrightGamma;
	}

	public static boolean shouldHideDarknessEffect() {
		return ConfigHandler.hideDarknessEffectWhileFullBright && isFullBright();
	}

	public static boolean shouldBrightenFog(Entity cameraEntity) {
		if (ConfigHandler.fogBrightnessWhileFullBright <= 0.0 || !isFullBright()) {
			return false;
		}

		if (cameraEntity instanceof LivingEntity livingEntity && livingEntity.hasEffect(MobEffects.DARKNESS)) {
			return ConfigHandler.hideDarknessEffectWhileFullBright;
		}

		return true;
	}

	public static float getFogBrightnessScale(float red, float green, float blue) {
		float brightestChannel = Math.max(red, Math.max(green, blue));
		if (brightestChannel <= 0.0F) {
			return 1.0F;
		}

		return Mth.lerp((float)ConfigHandler.fogBrightnessWhileFullBright, 1.0F, 1.0F / brightestChannel);
	}

	public static void saveLastStateToConfig(boolean fullBright) {
		if (!configDir.isDirectory() || !stateConfigFile.isFile()) {
			boolean ignored = configDir.mkdirs();
		}

		try {
			PrintWriter configWriter = new PrintWriter(stateConfigFilePath, StandardCharsets.UTF_8);

			configWriter.print("fullbright=" + (fullBright ? 1 : 0));
			configWriter.close();
		}
		catch (IOException ignored) {}
	}

	public static boolean wasLastStateFullBright() {
		if (!configDir.isDirectory() || !stateConfigFile.isFile()) {
			return false;
		}

		try {
			String stateConfigContent = new String(Files.readAllBytes(Paths.get(stateConfigFilePath, new String[0]))).strip();
			return stateConfigContent.replace("fullbright=", "").equals("1");
		}
		catch (IOException ignored) { }

		return false;
	}
}
