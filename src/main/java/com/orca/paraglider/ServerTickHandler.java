package com.orca.paraglider;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public class ServerTickHandler implements ServerTickEvents.EndTick {
    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(new ServerTickHandler());
    }

    @Override
    public void onEndTick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            StaminaManager.tickPlayer(player);
        }
    }
}
