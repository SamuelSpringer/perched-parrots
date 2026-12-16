package io.github.samuelspringer.perchedparrots.mixin;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    // Vanilla drops parrots when falling, touching water, flying, sleeping or in powder snow. Skip that.
    @WrapWithCondition(method = "handleShoulderEntities", at = @At(value = "INVOKE", target = "removeEntitiesOnShoulder()V"))
    private boolean perchedparrots$keepParrots(ServerPlayer self) {
        return false;
    }

    // Parrots hop off when the player sneaks and jumps together, or is fully under water.
    @Inject(method = "handleShoulderEntities", at = @At("HEAD"))
    private void perchedparrots$checkDismount(CallbackInfo ci) {
        ServerPlayer self = (ServerPlayer) (Object) this;
        if (self.getShoulderEntityLeft().isEmpty() && self.getShoulderEntityRight().isEmpty()) {
            return;
        }
        Input input = self.getLastClientInput();
        if ((input.shift() && input.jump()) || self.isUnderWater()) {
            ((PlayerInvoker) self).perchedparrots$dropShoulderEntities();
        }
    }
}
