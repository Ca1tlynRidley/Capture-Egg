package com.caitlyn.capture.mixin;

import com.caitlyn.capture.item.CaptureEggItem;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * VillagerEntity opens the trading screen on right click, so our item's useOnEntity()
 * never gets a chance to run. Sneak (shift) + right click skips the trade GUI and lets
 * the Capture Egg through instead.
 */
@Mixin(VillagerEntity.class)
public class VillagerCaptureMixin {

    @Inject(method = "interactMob", at = @At("HEAD"), cancellable = true)
    private void captureEgg$bypassTrading(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = player.getStackInHand(hand);

        if (player.isSneaking() && stack.getItem() instanceof CaptureEggItem) {
            VillagerEntity self = (VillagerEntity) (Object) this;
            ActionResult result = CaptureEggItem.attemptCapture(stack, player, self);
            cir.setReturnValue(result);
            cir.cancel();
        }
    }
}
