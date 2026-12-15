package com.serilum.fullbrightnesstoggle.mixin;

import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LevelRenderer.class, priority = 1001)
public class LevelRendererMixin {
	@Inject(method = "doesMobEffectBlockSky(Lnet/minecraft/client/Camera;)Z", at = @At(value = "HEAD"), cancellable = true)
	public void doesMobEffectBlockSky(Camera camera, CallbackInfoReturnable<Boolean> cir) {
		if (!Util.shouldHideDarknessEffect()) {
			return;
		}

		if (camera.getEntity() instanceof LivingEntity livingEntity) {
			cir.setReturnValue(livingEntity.hasEffect(MobEffects.BLINDNESS));
		}
	}
}
