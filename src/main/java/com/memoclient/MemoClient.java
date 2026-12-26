package com.memoclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class MemoClient implements ClientModInitializer {
    public static final String MOD_ID = "memoclient";
    private static ModuleManager moduleManager;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && moduleManager != null) {
                moduleManager.onTick();
            }
        });
    }

    public static ModuleManager getModuleManager() {
        return moduleManager;
    }
}
