package com.example.quietbeacon.mixin;

import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(BeaconBlockEntity.class)
public class BeaconBlockEntityMixin {

    // MobEffectInstance(Holder effect, int duration, int amplifier, boolean ambient, boolean visible)
    // index 4 = "visible" (whether particles are shown)
    @ModifyArg(
        method = "applyEffects",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/effect/MobEffectInstance;<init>(Lnet/minecraft/core/Holder;IIZZ)V"
        ),
        index = 4
    )
    private static boolean quietbeacon$hideParticles(boolean visible) {
        return false;
    }
}
