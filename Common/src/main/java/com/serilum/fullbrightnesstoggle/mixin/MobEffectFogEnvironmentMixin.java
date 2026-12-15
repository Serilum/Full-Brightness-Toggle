package com.serilum.fullbrightnesstoggle.mixin;

import com.serilum.fullbrightnesstoggle.util.Util;
import net.minecraft.client.renderer.fog.environment.DarknessFogEnvironment;
import net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MobEffectFogEnvironment.class, priority = 1001)
public class MobEffectFogEnvironmentMixin {
	@Inject(method = "isApplicable(Lnet/minecraft/world/level/material/FogType;Lnet/minecraft/world/entity/Entity;)Z", at = @At(value = "HEAD"), cancellable = true)
	public void isApplicable(FogType fogType, Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if ((Object)this instanceof DarknessFogEnvironment && Util.shouldHideDarknessEffect()) {
			cir.setReturnValue(false);
		}
	}
}
