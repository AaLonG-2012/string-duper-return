package com.stringduperreturn.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.block.TripWireHookBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Reintroduces the classic string duplication behaviour (MC-59471 / MC-129055)
 * on Minecraft 26.3 by undoing the state-write-back guard Mojang added in 24w33a.
 */
@Mixin(TripWireHookBlock.class)
public abstract class TripwireHookBlockMixin {

	@WrapOperation(
			method = "calculateState",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z",
					ordinal = 3
			)
	)
	private static boolean reintroduceStringDuper(BlockState instance, Object o, Operation<Boolean> original) {
		return true;
	}
}
