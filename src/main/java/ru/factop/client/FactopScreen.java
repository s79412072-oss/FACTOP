package ru.factop.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class FactopScreen extends Screen {
    public FactopScreen() { super(Component.literal("FACTOP")); }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;
        this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Привилегии и префиксы"), button ->
                        this.minecraft.gui.getChat().addMessage(Component.literal("FACTOP: префиксы загружаются как визуальные ресурсы.")))
                .bounds(cx - 100, cy - 30, 200, 20).build());
        this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Закрыть"), button -> this.onClose())
                .bounds(cx - 100, cy + 5, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, "FACTOP", this.width / 2, this.height / 2 - 65, 0xFFB36BFF);
        graphics.drawCenteredString(this.font, "Right Shift — открыть меню", this.width / 2, this.height / 2 + 40, 0xFFB8B8C8);
        super.render(graphics, mouseX, mouseY, delta);
    }
}
