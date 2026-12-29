package ru.gog.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DialogueScreen extends Screen {
    private final String npcName;
    private final String dialogue;

    public DialogueScreen(String npcName, String dialogue) {
        super(Component.literal("Диалог"));
        this.npcName = npcName;
        this.dialogue = dialogue;
    }

    @Override
    protected void init() {
        int center = width / 2;
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Продолжить"), button -> onClose())
                .bounds(center - 60, height / 2 + 48, 120, 20).build());
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Закрыть"), button -> onClose())
                .bounds(center - 60, height / 2 + 74, 120, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        int center = width / 2;
        graphics.fill(center - 150, height / 2 - 60, center + 150, height / 2 + 38, 0xE8202028);
        graphics.drawCenteredString(font, npcName, center, height / 2 - 48, 0xFFFFAA33);
        graphics.drawWordWrap(font, Component.literal(dialogue), center - 135, height / 2 - 24, 270, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
