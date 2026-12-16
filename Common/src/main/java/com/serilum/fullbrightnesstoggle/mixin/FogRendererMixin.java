package com.serilum.fullbrightnesstoggle.mixin;

import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FogRenderer.class, priority = 1001)
public class FogRendererMixin {
	@Inject(method = "computeFogColor(Lnet/minecraft/client/Camera;FLnet/minecraft/client/multiplayer/ClientLevel;IFLorg/joml/Vector4f;)V", at = @At(value = "TAIL"))
	public void computeFogColor(Camera camera, float partialTicks, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f dest, CallbackInfo ci) {
		if (!Util.shouldBrightenFog(camera.entity())) {
			return;
		}

		float brightnessScale = Util.getFogBrightnessScale(dest.x(), dest.y(), dest.z());
		dest.mul(brightnessScale, brightnessScale, brightnessScale, 1.0F);
	}
}
