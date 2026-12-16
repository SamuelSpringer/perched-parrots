package io.github.samuelspringer.perchedparrots.mixin;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.samuelspringer.perchedparrots.ParrotTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerMixin {
    // Taking damage only knocks parrots off for damage types in the tag.
    @WrapWithCondition(method = "hurtServer", at = @At(value = "INVOKE", target = "removeEntitiesOnShoulder()V"))
    private boolean perchedparrots$onlyTaggedDamage(Player self, @Local(argsOnly = true) DamageSource source) {
        return source.is(ParrotTags.DROPS_SHOULDER_ENTITIES);
    }
}
