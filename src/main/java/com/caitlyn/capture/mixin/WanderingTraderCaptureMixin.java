package com.caitlyn.capture.mixin;

import com.caitlyn.capture.item.CaptureEggItem;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Same fix as VillagerCaptureMixin, but for Wandering Traders, which declare
 * their own interactMob() separately from VillagerEntity.
 */
@Mixin(WanderingTraderEntity.class)
public class WanderingTraderCaptureMixin {

    @Inject(method = "interactMob", at = @At("HEAD"), cancellable = true)
    private void captureEgg$bypassTrading(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = player.getStackInHand(hand);

        if (player.isSneaking() && stack.getItem() instanceof CaptureEggItem) {
            WanderingTraderEntity self = (WanderingTraderEntity) (Object) this;
            ActionResult result = CaptureEggItem.attemptCapture(stack, player, self);
            cir.setReturnValue(result);
            cir.cancel();
        }
    }
}
