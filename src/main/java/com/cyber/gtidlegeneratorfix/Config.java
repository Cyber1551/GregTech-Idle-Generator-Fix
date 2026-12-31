package com.cyber.gtidlegeneratorfix;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

/** Options read from the mod's config file. */
public final class Config {

    private static final int DEFAULT_ACTIVE_HOLD_TICKS = 32;

    private static final String ACTIVE_HOLD_COMMENT = "How long a generator keeps looking active after it last sent "
        + "out power, in ticks (20 ticks = 1 second). "
        + "Generators of every tier send power in bursts, not as a steady stream. When a machine uses less than "
        + "the generator can supply, there are short gaps between bursts, and without a hold the generator would "
        + "blink on and off during them. "
        + "32 (1.6 seconds) keeps it steady for anything using at least 1/32 of the generator's output, for example "
        + "1 EU/t from an LV generator or 4 EU/t from an MV one. The price is that it stays lit for 1.6 seconds "
        + "after it really stops. "
        + "0 turns it off instantly. That is fine with a handful of generators, but every blink makes the game "
        + "redraw the blocks around it, so a large bank of blinking generators can lower your FPS.";

    public static int activeHoldTicks = DEFAULT_ACTIVE_HOLD_TICKS;

    private Config() {}

    /** Reads the options from the file, writing it first if it is missing or incomplete. */
    public static void load(File file) {
        var config = new Configuration(file);

        activeHoldTicks = config.getInt("activeHoldTicks", Configuration.CATEGORY_GENERAL, DEFAULT_ACTIVE_HOLD_TICKS, 0,
            1200, ACTIVE_HOLD_COMMENT);

        if (config.hasChanged()) {
            config.save();
        }
    }
}
