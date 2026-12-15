package com.serilum.fullbrightnesstoggle.mixin;

import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LightTexture.class, priority = 1001)
public class LightTextureMixin {
	@Inject(method = "getDarknessGamma(F)F", at = @At(value = "HEAD"), cancellable = true)
	public void getDarknessGamma(float partialTick, CallbackInfoReturnable<Float> cir) {
		if (Util.shouldHideDarknessEffect()) {
			cir.setReturnValue(0.0F);
		}
	}
}
