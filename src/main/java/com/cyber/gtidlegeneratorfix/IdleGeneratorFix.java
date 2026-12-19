package com.cyber.gtidlegeneratorfix;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;

@Mod(
    modid = IdleGeneratorFix.MODID,
    version = Tags.VERSION,
    name = "GregTech Idle Generator Fix",
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "required-after:gregtech",
    acceptableRemoteVersions = "*")
public class IdleGeneratorFix {

    public static final String MODID = "gtidlegeneratorfix";

    public static final Logger LOG = LogManager.getLogger(MODID);

    /** Reports in the log and in chat when the mixin could not patch the installed GregTech, as it fails silently. */
    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        FixStatus.check();
    }
}
