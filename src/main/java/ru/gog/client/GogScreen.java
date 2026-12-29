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
    private String status = "Проект загружается из config/storymaker/";

    public GogScreen() { super(Component.literal("StoryMaker")); }

    @Override protected void init() {
        StoryProject project = StoryProject.current();
        int center = width / 2;
        titleBox = new EditBox(font, center - 170, 62, 340, 20, Component.literal("Название истории"));
        titleBox.setMaxLength(80);
        titleBox.setValue(project.title);
        addRenderableWidget(titleBox);

        descriptionBox = new EditBox(font, center - 170, 92, 340, 20, Component.literal("Описание"));
        descriptionBox.setMaxLength(240);
        descriptionBox.setValue(project.description);
        addRenderableWidget(descriptionBox);

        addRenderableWidget(Button.builder(Component.literal("Сохранить проект"), b -> saveProject())
                .bounds(center - 170, 124, 165, 24).build());
        addRenderableWidget(Button.builder(Component.literal("Визуальный редактор"), b -> {
            saveFields(); minecraft.setScreen(new VisualScriptScreen());
        }).bounds(center + 5, 124, 165, 24).build());
        addRenderableWidget(Button.builder(Component.literal("Текстовый сценарий (F)"), b -> {
            saveFields(); minecraft.setScreen(new CodeScreen());
        }).bounds(center - 170, 156, 165, 24).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
                .bounds(center + 5, 156, 165, 24).build());
    }

    private void saveFields() {
        StoryProject project = StoryProject.current();
        project.title = titleBox.getValue();
        project.description = descriptionBox.getValue();
    }

    private void saveProject() {
        saveFields();
        status = StoryProject.current().save() ? "Проект сохранён!" : "Ошибка сохранения — смотри лог.";
    }

    @Override public void render(GuiGraphics g, int mx, int my, float pt) {
        renderBackground(g);
        g.fill(width / 2 - 190, 25, width / 2 + 190, 205, 0xE8171D29);
        g.drawCenteredString(font, "STORYMAKER", width / 2, 34, 0xFFFF9A35);
        g.drawCenteredString(font, "Редактор сюжетов для Minecraft 1.20.1", width / 2, 48, 0xFFE7E7E7);
        g.drawString(font, "Название проекта", width / 2 - 170, 52, 0xFFFFC078);
        g.drawString(font, "Краткое описание", width / 2 - 170, 82, 0xFFFFC078);
        super.render(g, mx, my, pt);
        g.drawCenteredString(font, status, width / 2, 190, 0xFFB8C6D9);
    }

    @Override public boolean isPauseScreen() { return false; }
}
