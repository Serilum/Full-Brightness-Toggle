package com.serilum.fullbrightnesstoggle.mixin;

import com.natamus.collective.functions.GameSettingsFunctions;
import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LightmapRenderStateExtractor.class, priority = 1001)
public class LightmapRenderStateExtractorMixin {
	@Inject(method = "extract(Lnet/minecraft/client/renderer/state/LightmapRenderState;F)V", at = @At(value = "RETURN"))
	public void extract(LightmapRenderState renderState, float partialTicks, CallbackInfo ci) {
		if (!renderState.needsUpdate || !Util.shouldHideDarknessEffect()) {
			return;
		}

		renderState.brightness = (float)GameSettingsFunctions.getGamma(Minecraft.getInstance().options);
		renderState.darknessEffectScale = 0.0F;
	}
}
