package com.serilum.fullbrightnesstoggle.mixin;

import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FogRenderer.class, priority = 1001)
public class FogRendererMixin {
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
