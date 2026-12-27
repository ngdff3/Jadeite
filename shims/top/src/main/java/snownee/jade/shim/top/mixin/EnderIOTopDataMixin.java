package snownee.jade.shim.top.mixin;

import java.util.Iterator;
import java.util.Objects;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import com.google.common.collect.Iterators;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

@Pseudo
@Mixin(targets = "crazypants.enderio.base.integration.top.TOPData", remap = false)
abstract class EnderIOTopDataMixin {
	@ModifyExpressionValue(method = "<init>", at = @At(value = "INVOKE",
			target = "Lcom/enderio/core/common/inventory/EnderInventory$View;iterator()Ljava/util/Iterator;"),
			remap = false, require = 0)
	private static Iterator<?> jade$skipMissingSlots(Iterator<?> slots) {
		return Iterators.filter(slots, Objects::nonNull);
	}
}
