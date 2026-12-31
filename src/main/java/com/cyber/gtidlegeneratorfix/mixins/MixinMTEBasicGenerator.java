package com.cyber.gtidlegeneratorfix.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.cyber.gtidlegeneratorfix.Config;
import com.cyber.gtidlegeneratorfix.IdleGeneratorFixApplied;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.metatileentity.implementations.MTEBasicGenerator;

@Mixin(value = MTEBasicGenerator.class, remap = false)
public abstract class MixinMTEBasicGenerator implements IdleGeneratorFixApplied {

    /** GregTech outputs nothing for the first 20 ticks after loading, so the average is 0 until then. */
    @Unique
    private static final int gtidlegeneratorfix$OUTPUT_START_TICKS = 25;

    /** Remembered because the average only covers the last few ticks, which is shorter than the hold can be. */
    @Unique
    private long gtidlegeneratorfix$lastOutputTick = -1;

    /** The active state before GregTech's own tick changed it, so it can be put back while waiting after a load. */
    @Unique
    private boolean gtidlegeneratorfix$activeBeforeTick;

    @Inject(method = "onPostTick", at = @At("HEAD"))
    private void gtidlegeneratorfix$rememberActiveState(IGregTechTileEntity te, long tick, CallbackInfo ci) {
        gtidlegeneratorfix$activeBeforeTick = te.isActive();
    }

    /**
     * GregTech marks a generator active whenever its buffer holds a packet of EU; this makes it active only while it is
     * allowed to work and is outputting EU, or did so within the configured hold. For the first ticks after loading,
     * when no generator can output yet, it keeps the state the generator was saved with.
     */
    @Inject(method = "onPostTick", at = @At("TAIL"))
    private void gtidlegeneratorfix$activeOnlyWhenOutputting(IGregTechTileEntity te, long tick, CallbackInfo ci) {
        if (!te.isServerSide()) {
            return;
        }

        if (tick < gtidlegeneratorfix$OUTPUT_START_TICKS) {
            te.setActive(gtidlegeneratorfix$activeBeforeTick && te.isAllowedToWork());
            return;
        }

        if (te.getAverageElectricOutput() > 0) {
            gtidlegeneratorfix$lastOutputTick = tick;
        }

        var lastOutputTick = gtidlegeneratorfix$lastOutputTick;
        var outputRecently = lastOutputTick >= 0 && tick - lastOutputTick <= Config.activeHoldTicks;

        te.setActive(te.isAllowedToWork() && outputRecently);
    }
}
