package com.serilum.fullbrightnesstoggle.mixin;

import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FogRenderer.class, priority = 1001)
public class FogRendererMixin {
	@Shadow private static float fogRed;
	@Shadow private static float fogGreen;
	@Shadow private static float fogBlue;

	@Inject(method = "setupColor(Lnet/minecraft/client/Camera;FLnet/minecraft/client/multiplayer/ClientLevel;IF)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;clearColor(FFFF)V", ordinal = 1))
	private static void setupColor(Camera camera, float partialTicks, ClientLevel level, int renderDistanceChunks, float bossColorModifier, CallbackInfo ci) {
		if (!Util.shouldBrightenFog(camera.getEntity())) {
			return;
		}

		float brightnessScale = Util.getFogBrightnessScale(fogRed, fogGreen, fogBlue);
		fogRed *= brightnessScale;
		fogGreen *= brightnessScale;
		fogBlue *= brightnessScale;
	}

	@Inject(method = "getPriorityFogFunction(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/FogRenderer$MobEffectFogFunction;", at = @At(value = "HEAD"), cancellable = true)
	private static void getPriorityFogFunction(Entity entity, float partialTick, CallbackInfoReturnable<Object> cir) {
		if (!Util.shouldHideDarknessEffect()) {
			return;
		}

		if (entity instanceof LivingEntity livingEntity && !livingEntity.hasEffect(MobEffects.BLINDNESS)) {
			cir.setReturnValue(null);
		}
	}
}
