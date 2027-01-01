package ru.factop.client;

import net.fabricmc.api.ClientModInitializer;

public final class FactopClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[FACTOP] Client mod initialized.");
    }
}
