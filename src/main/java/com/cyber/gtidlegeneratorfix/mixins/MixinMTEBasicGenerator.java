package com.cyber.gtidlegeneratorfix.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.cyber.gtidlegeneratorfix.IdleGeneratorFixApplied;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.metatileentity.implementations.MTEBasicGenerator;

@Mixin(value = MTEBasicGenerator.class, remap = false)
public abstract class MixinMTEBasicGenerator implements IdleGeneratorFixApplied {

    /**
     * GregTech marks a generator active whenever its buffer holds a packet of EU; this makes it active only while it is
     * allowed to work and actually outputting EU.
     */
    @Inject(method = "onPostTick", at = @At("TAIL"))
    private void gtidlegeneratorfix$activeOnlyWhenOutputting(IGregTechTileEntity te, long tick, CallbackInfo ci) {
        if (!te.isServerSide()) {
            return;
        }

        te.setActive(te.isAllowedToWork() && te.getAverageElectricOutput() > 0);
    }
}
