package com.example.redacteddisc.mixin;

import com.example.redacteddisc.RedactedDiscMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

	/**
	 * tryUseDeathProtector повертає true, коли тотем безсмертя щойно спрацював.
	 * Тоді з шансом DROP_CHANCE викидаємо платівку під гравцем.
	 */
	@Inject(method = "tryUseDeathProtector", at = @At("RETURN"))
	private void redacteddisc$onTotemUsed(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ()) {
			return;
		}
		LivingEntity self = (LivingEntity) (Object) this;
		if (!(self instanceof ServerPlayerEntity)) {
			return;
		}
		if (!(self.getEntityWorld() instanceof ServerWorld world)) {
			return;
		}
		if (self.getRandom().nextFloat() < RedactedDiscMod.DROP_CHANCE) {
			self.dropStack(world, new ItemStack(RedactedDiscMod.DISC));
		}
	}
}
