package net.vanillaoutsider.truesleep;

import net.minecraft.world.effect.MobEffectInstance;

public interface MobEffectInstanceExtensions {
    void truesleep$ageEffect(int ticks);
    MobEffectInstance truesleep$getHiddenEffect();
}
