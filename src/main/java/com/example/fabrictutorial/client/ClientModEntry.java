package com.example.fabrictutorial.client;

import net.fabricmc.api.ClientModInitializer;

public class ClientModEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudOverlay.register();
    }
}