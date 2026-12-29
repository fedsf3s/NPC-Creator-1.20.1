package ru.gog.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.gog.StoryProject;

public class GogScreen extends Screen {
    private EditBox titleBox;
    private EditBox descriptionBox;
    private String status = "Проект загружается";

    public GogScreen() { super(Component.literal("StoryMaker Studio")); }

    @Override protected void init() {
        StoryProject project = StoryProject.current();
        int panelW = Math.min(520, width - 32);
        int left = (width - panelW) / 2;
        titleBox = new EditBox(font, left + 24, 91, panelW - 48, 20, Component.literal("Название истории"));
        titleBox.setMaxLength(80);
        titleBox.setValue(project.title);
        addRenderableWidget(titleBox);
        descriptionBox = new EditBox(font, left + 24, 137, panelW - 48, 20, Component.literal("Описание"));
        descriptionBox.setMaxLength(240);
        descriptionBox.setValue(project.description);
        addRenderableWidget(descriptionBox);

        addRenderableWidget(Button.builder(Component.literal("СОХРАНИТЬ ПРОЕКТ"), b -> saveProject())
                .bounds(left + 24, 180, panelW - 48, 24).build());
        addRenderableWidget(Button.builder(Component.literal("ВИЗУАЛЬНЫЕ ДЕЙСТВИЯ"), b -> {
            saveFields(); minecraft.setScreen(new VisualScriptScreen());
        }).bounds(left + 24, 214, panelW - 48, 26).build());
        addRenderableWidget(Button.builder(Component.literal("ТЕКСТ СЦЕНАРИЯ"), b -> {
            saveFields(); minecraft.setScreen(new CodeScreen());
        }).bounds(left + 24, 250, panelW - 48, 24).build());
        addRenderableWidget(Button.builder(Component.literal("ЗАКРЫТЬ"), b -> onClose())
                .bounds(left + 24, 284, panelW - 48, 22).build());
    }

    private void saveFields() {
        StoryProject p = StoryProject.current();
        p.title = titleBox.getValue();
        p.description = descriptionBox.getValue();
    }
    private void saveProject() {
        saveFields();
        status = StoryProject.current().save() ? "Проект сохранён" : "Ошибка сохранения";
    }

    @Override public void render(GuiGraphics g, int mx, int my, float pt) {
        renderBackground(g);
        g.fill(0, 0, width, height, 0xD9080C13);
        int panelW = Math.min(560, width - 28);
        int left = (width - panelW) / 2;
        g.fill(left - 2, 22, left + panelW + 2, 326, 0xFF080B12);
        g.fill(left, 24, left + panelW, 324, 0xF01B2432);
        g.fill(left, 24, left + panelW, 27, 0xFFFF9238);
        g.drawString(font, "STORYMAKER", left + 24, 42, 0xFFFF9A35);
        g.drawString(font, "STUDIO  /  СОЗДАНИЕ ИСТОРИИ", left + 24, 58, 0xFFB8C6D9);
        g.drawString(font, "НАЗВАНИЕ ПРОЕКТА", left + 24, 78, 0xFFE8A96C);
        g.drawString(font, "ОПИСАНИЕ", left + 24, 124, 0xFFE8A96C);
        super.render(g, mx, my, pt);
        g.drawString(font, status, left + 24, 310, 0xFFFFC078);
    }
    @Override public boolean isPauseScreen() { return false; }
}