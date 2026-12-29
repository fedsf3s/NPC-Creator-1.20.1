package ru.gog.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.gog.StoryProject;

public class VisualScriptScreen extends Screen {
    private String status = "Добавляй события и действия — они сохраняются в проект.";
    public VisualScriptScreen() { super(Component.literal("StoryMaker — Визуальный сценарий")); }

    @Override protected void init() {
        int x = 14, y = 48;
        addRenderableWidget(Button.builder(Component.literal("+ Событие: начало главы"), b -> addNode("СОБЫТИЕ: Начало главы", 0xFF315D91)).bounds(x,y,210,22).build());
        addRenderableWidget(Button.builder(Component.literal("+ Событие: игрок рядом"), b -> addNode("СОБЫТИЕ: Игрок рядом", 0xFF315D91)).bounds(x,y+28,210,22).build());
        addRenderableWidget(Button.builder(Component.literal("+ Действие: показать диалог"), b -> addNode("ДЕЙСТВИЕ: Показать диалог", 0xFF397B58)).bounds(x,y+56,210,22).build());
        addRenderableWidget(Button.builder(Component.literal("+ Действие: выдать задание"), b -> addNode("ДЕЙСТВИЕ: Выдать задание", 0xFF397B58)).bounds(x,y+84,210,22).build());
        addRenderableWidget(Button.builder(Component.literal("+ Условие: есть предмет"), b -> addNode("УСЛОВИЕ: Есть предмет", 0xFF9A6B32)).bounds(x,y+112,210,22).build());
        addRenderableWidget(Button.builder(Component.literal("Удалить последний блок"), b -> {
            StoryProject p = StoryProject.current();
            if (!p.nodes.isEmpty()) p.nodes.remove(p.nodes.size()-1);
            status = p.save() ? "Последний блок удалён." : "Не удалось сохранить.";
        }).bounds(x,y+150,210,22).build());
        addRenderableWidget(Button.builder(Component.literal("Сохранить"), b -> {
            status = StoryProject.current().save() ? "Визуальный сценарий сохранён." : "Ошибка сохранения.";
        }).bounds(width-190,height-34,82,22).build());
        addRenderableWidget(Button.builder(Component.literal("Назад"), b -> minecraft.setScreen(new GogScreen())).bounds(width-100,height-34,86,22).build());
    }

    private void addNode(String node, int color) {
        StoryProject p = StoryProject.current();
        p.nodes.add(node);
        status = p.save() ? "Добавлен блок: " + node : "Блок добавлен, но сохранение не удалось.";
    }

    @Override public void render(GuiGraphics g, int mx, int my, float pt) {
        renderBackground(g);
        g.fill(0,0,width,height,0xCC10151E);
        g.drawString(font,"ВИЗУАЛЬНЫЙ СЦЕНАРИЙ",14,16,0xFFFF9A35);
        g.drawString(font,"Блоки проекта: " + StoryProject.current().nodes.size(),14,30,0xFFE8E8E8);
        int startX = 255, startY = 48, i = 0;
        for (String node : StoryProject.current().nodes) {
            int yy = startY + i * 31;
            if (yy > height - 60) break;
            int color = node.startsWith("СОБЫТИЕ") ? 0xFF315D91 : node.startsWith("УСЛОВИЕ") ? 0xFF9A6B32 : 0xFF397B58;
            g.fill(startX, yy, Math.min(width-18,startX+360), yy+24, color);
            g.drawString(font, node, startX+9, yy+8, 0xFFFFFFFF);
            i++;
        }
        if (i == 0) g.drawString(font,"Пока нет блоков. Добавь их слева.",startX,startY,0xFFB8C6D9);
        super.render(g,mx,my,pt);
        g.drawString(font,status,14,height-25,0xFFFFC078);
    }
    @Override public boolean isPauseScreen() { return false; }
}
