package ru.gog.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.gog.StoryProject;

public class CodeScreen extends Screen {
    private EditBox code;
    private String status = "Текст сценария хранится в проекте. Java-код не выполняется.";
    public CodeScreen(){ super(Component.literal("StoryMaker — Текстовый сценарий")); }

    @Override protected void init(){
        code = new EditBox(font, 14, 48, width-28, Math.max(70,height-112), Component.literal("Текст сценария"));
        code.setMaxLength(30000);
        code.setValue(StoryProject.current().script == null ? "" : StoryProject.current().script);
        addRenderableWidget(code);
        addRenderableWidget(Button.builder(Component.literal("Сохранить сценарий"), b -> {
            StoryProject.current().script = code.getValue();
            status = StoryProject.current().save() ? "Сценарий сохранён." : "Ошибка сохранения.";
        }).bounds(width-205,height-34,120,22).build());
        addRenderableWidget(Button.builder(Component.literal("Назад"), b -> {
            StoryProject.current().script = code.getValue();
            StoryProject.current().save();
            minecraft.setScreen(new GogScreen());
        }).bounds(width-78,height-34,64,22).build());
    }
    @Override public void render(GuiGraphics g,int mx,int my,float pt){
        renderBackground(g);
        g.drawString(font,"ТЕКСТОВЫЙ РЕДАКТОР СЦЕНАРИЯ",14,16,0xFFFF9A35);
        g.drawString(font,"Пиши заметки и последовательность сцен. Выполнение произвольного кода отключено.",14,31,0xFFE8E8E8);
        super.render(g,mx,my,pt);
        g.drawString(font,status,14,height-25,0xFFFFC078);
    }
    @Override public boolean isPauseScreen(){ return false; }
}
