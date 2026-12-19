package com.cyber.gtidlegeneratorfix;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;

/** Checks that the mixin patched GregTech and, if it did not, tells players in chat when they log in. */
public final class FixStatus {

    private static final String TARGET = "gregtech.api.metatileentity.implementations.MTEBasicGenerator";

    private static final String NOTICE = "[Idle Generator Fix] Not active: this GregTech version is not supported.";

    private FixStatus() {}

    /** Logs a warning and registers the login notice when the fix is not active; does nothing when it is. */
    public static void check() {
        var problem = findProblem();
        if (problem == null) {
            return;
        }

        IdleGeneratorFix.LOG.warn("The fix is inactive: {}.", problem);
        FMLCommonHandler.instance().bus().register(new FixStatus());
    }

    /** Returns why the fix is not active, or null when the target exists, was patched and still has onPostTick. */
    private static String findProblem() {
        try {
            var target = Class.forName(TARGET, false, FixStatus.class.getClassLoader());
            if (!IdleGeneratorFixApplied.class.isAssignableFrom(target)) {
                return "the patch was not applied to MTEBasicGenerator";
            }

            for (var method : target.getDeclaredMethods()) {
                if (method.getName().equals("onPostTick")) {
                    return null;
                }
            }
            return "MTEBasicGenerator has no onPostTick method";
        } catch (ClassNotFoundException | LinkageError e) {
            return "this GregTech version has no MTEBasicGenerator";
        }
    }

    /** Sends the notice to every player in single player or LAN, and only to operators on a dedicated server. */
    @SubscribeEvent
    public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP player)) {
            return;
        }

        var server = MinecraftServer.getServer();
        if (server.isDedicatedServer() && !server.getConfigurationManager().func_152596_g(player.getGameProfile())) {
            return;
        }

        var message = new ChatComponentText(NOTICE);
        message.getChatStyle().setColor(EnumChatFormatting.YELLOW);
        player.addChatMessage(message);
    }
}
