package ru.factop.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * FACTOP command panel. Server commands are sent only when the player clicks
 * a button; the server still checks the player's permissions.
 */
public final class FactopScreen extends Screen {
    public FactopScreen() {
        super(Component.literal("FACTOP"));
    }

    @Override
    protected void init() {
        int panelWidth = 300;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 230) / 2;
        int buttonWidth = 132;
        int gap = 10;

        addRenderableWidget(Button.builder(Component.literal("GM 1"), b -> run("gamemode creative"))
            .bounds(left + 12, top + 52, buttonWidth, 24).build());
        addRenderableWidget(Button.builder(Component.literal("GM 3"), b -> run("gamemode spectator"))
            .bounds(left + 12 + buttonWidth + gap, top + 52, buttonWidth, 24).build());
        addRenderableWidget(Button.builder(Component.literal("GOD"), b -> run("god"))
            .bounds(left + 12, top + 84, buttonWidth, 24).build());
        addRenderableWidget(Button.builder(Component.literal("VANISH"), b -> run("vanish"))
            .bounds(left + 12 + buttonWidth + gap, top + 84, buttonWidth, 24).build());
        addRenderableWidget(Button.builder(Component.literal("HELP"), b -> run("help"))
            .bounds(left + 12, top + 116, buttonWidth, 24).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
            .bounds(left + 12 + buttonWidth + gap, top + 116, buttonWidth, 24).build());
    }

    private void run(String command) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null) {
            client.player.connection.sendCommand(command);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}