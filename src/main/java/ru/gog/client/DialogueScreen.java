package ru.gog.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DialogueScreen extends Screen {
    private final String npcName;
    private final String dialogue;

    public DialogueScreen(String npcName, String dialogue) {
        super(Component.literal("StoryMaker — Диалог"));
        this.npcName = npcName;
        this.dialogue = dialogue;
    }

    @Override
    protected void init() {
        int panelWidth = Math.min(520, width - 32);
        int left = (width - panelWidth) / 2;
        int buttonY = height / 2 + 76;
        addRenderableWidget(Button.builder(Component.literal("Далее  ›"), button -> onClose())
                .bounds(left + panelWidth - 112, buttonY, 100, 22).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), button -> onClose())
                .bounds(left + 8, buttonY, 90, 22).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        int panelWidth = Math.min(520, width - 32);
        int left = (width - panelWidth) / 2;
        int top = height / 2 - 86;
        int right = left + panelWidth;
        g.fill(0, 0, width, height, 0x66070B12);
        g.fill(left - 2, top - 2, right + 2, height / 2 + 108, 0xFF080B12);
        g.fill(left, top, right, height / 2 + 106, 0xF01B2432);
        g.fill(left, top, right, top + 3, 0xFFFF9238);
        g.fill(left + 12, top + 14, left + 116, top + 34, 0xFF303C50);
        g.drawCenteredString(font, "STORYMAKER", left + 64, top + 20, 0xFFFFA24B);
        g.drawString(font, npcName, left + 18, top + 48, 0xFFFFFFFF);
        g.fill(left + 16, top + 66, right - 16, top + 67, 0xFF46546A);
        g.drawWordWrap(font, Component.literal(dialogue), left + 18, top + 82, panelWidth - 36, 0xFFE6EAF0);
        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}