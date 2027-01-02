package ru.factop.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class FactopClient implements ClientModInitializer {
    private static KeyMapping openMenu;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
            net.minecraft.resources.Identifier.fromNamespaceAndPath("factop", "main")
        );
        openMenu = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.factop.open_menu", GLFW.GLFW_KEY_RIGHT_SHIFT, category)
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new FactopScreen());
                } else if (client.screen instanceof FactopScreen) {
                    client.setScreen(null);
                }
            }
        });

        System.out.println("[FACTOP] Right Shift menu key registered.");
    }
}
