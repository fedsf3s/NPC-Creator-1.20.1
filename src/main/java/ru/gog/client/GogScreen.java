package ru.gog.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.gog.StoryProject;

/** Main StoryMaker studio: project, characters, animation, timeline and built-in help. */
public class GogScreen extends Screen {
    private String page = "Персонажи";
    private String status = "Проект готов к редактированию";
    private EditBox nameBox, skinBox, dialogueBox, titleBox;
    private Button runButton;

    public GogScreen() { this("Персонажи", "Проект готов к редактированию"); }
    public GogScreen(String initialPage, String initialStatus) { super(Component.literal("StoryMaker Studio")); this.page = initialPage; this.status = initialStatus; }

    @Override protected void init() {
        clearWidgets();
        StoryProject p = StoryProject.current();
        int left = 14, navW = 116, top = 48;
        String[] pages = {"Проект", "Персонажи", "Анимации", "Таймлайн", "Справка"};
        for (int i = 0; i < pages.length; i++) {
            final String target = pages[i];
            addRenderableWidget(Button.builder(Component.literal((page.equals(target) ? "› " : "") + target),
                    b -> { saveFields(); page = target; rebuild(); })
                    .bounds(left, top + i * 31, navW, 25).build());
        }
        runButton = addRenderableWidget(Button.builder(Component.literal(""), b -> runScene())
                .bounds(width - 144, 12, 130, 28).build());

        int x = 148, contentW = Math.max(220, width - 318);
        if (page.equals("Проект")) {
            titleBox = new EditBox(font, x + 12, 91, contentW - 24, 22, Component.literal("Название проекта"));
            titleBox.setMaxLength(80); titleBox.setValue(p.title); addRenderableWidget(titleBox);
            addRenderableWidget(Button.builder(Component.literal("СОХРАНИТЬ ПРОЕКТ"), b -> save())
                    .bounds(x + 12, 132, 170, 25).build());
        } else if (page.equals("Персонажи")) {
            nameBox = new EditBox(font, x + 12, 91, contentW - 24, 22, Component.literal("Имя персонажа"));
            nameBox.setMaxLength(48); nameBox.setValue(p.characterName); addRenderableWidget(nameBox);
            skinBox = new EditBox(font, x + 12, 139, contentW - 24, 22, Component.literal("Путь к PNG-скину"));
            skinBox.setMaxLength(240); skinBox.setValue(p.skinPath); addRenderableWidget(skinBox);
            dialogueBox = new EditBox(font, x + 12, 187, contentW - 24, 22, Component.literal("Реплика персонажа"));
            dialogueBox.setMaxLength(240); dialogueBox.setValue(p.script.startsWith("//") ? "" : p.script); addRenderableWidget(dialogueBox);
            addRenderableWidget(Button.builder(Component.literal("Создать NPC рядом"), b -> {
                saveFields();
                if (minecraft.player != null) { minecraft.player.connection.sendCommand("storymaker npc"); status = "NPC создан в мире. Для применения скина настрой путь в профиле."; }
            }).bounds(x + 12, 226, 170, 25).build());
        } else if (page.equals("Анимации")) {
            addRenderableWidget(Button.builder(Component.literal("Эмоция: " + p.emotion), b -> {
                String[] a = {"Нейтральная","Радость","Грусть","Злость","Страх","Удивление"};
                p.emotion = next(a, p.emotion); status = "Выбрана эмоция: " + p.emotion; rebuild();
            }).bounds(x + 12, 94, 210, 26).build());
            addRenderableWidget(Button.builder(Component.literal("Анимация: " + p.animation), b -> {
                String[] a = {"Ожидание","Разговор","Ходьба","Бег","Сидение","Жест рукой"};
                p.animation = next(a, p.animation); status = "Выбрана анимация: " + p.animation; rebuild();
            }).bounds(x + 12, 132, 210, 26).build());
            addRenderableWidget(Button.builder(Component.literal("+ Добавить ключ в таймлайн"), b -> {
                p.timeline.add("Персонаж: " + p.characterName + " | " + p.animation + " | " + p.emotion);
                status = p.save() ? "Ключ анимации добавлен" : "Ошибка сохранения"; rebuild();
            }).bounds(x + 12, 180, 230, 26).build());
        } else if (page.equals("Таймлайн")) {
            addRenderableWidget(Button.builder(Component.literal("+ Ключ текущей позы"), b -> {
                saveFields(); p.timeline.add("Кадр " + (p.timeline.size()+1) + ": " + p.animation + " / " + p.emotion);
                status = p.save() ? "Ключ добавлен" : "Ошибка сохранения"; rebuild();
            }).bounds(x + 12, 86, 190, 25).build());
            addRenderableWidget(Button.builder(Component.literal("Очистить таймлайн"), b -> {
                p.timeline.clear(); status = p.save() ? "Таймлайн очищен" : "Ошибка сохранения"; rebuild();
            }).bounds(x + 212, 86, 160, 25).build());
        } else {
            addRenderableWidget(Button.builder(Component.literal("Персонажи и скины"), b -> status = "Вкладка Персонажи: имя, путь к PNG-скину и реплика NPC.").bounds(x+12,88,220,24).build());
            addRenderableWidget(Button.builder(Component.literal("Эмоции и анимации"), b -> status = "Выбери эмоцию и движение, затем добавь ключ в таймлайн.").bounds(x+12,120,220,24).build());
            addRenderableWidget(Button.builder(Component.literal("Сцены и таймлайн"), b -> status = "Добавляй ключи по порядку — они сохраняются в проекте.").bounds(x+12,152,220,24).build());
            addRenderableWidget(Button.builder(Component.literal("Запуск теста"), b -> status = "Зелёная кнопка запускает тестовую сцену в текущем мире.").bounds(x+12,184,220,24).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Сохранить"), b -> save()).bounds(width - 218, height - 34, 96, 22).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose()).bounds(width - 112, height - 34, 98, 22).build());
    }

    private String next(String[] values, String current) {
        for (int i=0;i<values.length;i++) if (values[i].equals(current)) return values[(i+1)%values.length];
        return values[0];
    }
    private void rebuild() { if (minecraft != null) { saveFields(); minecraft.setScreen(new GogScreen(page, status)); } }
    private void saveFields() {
        StoryProject p = StoryProject.current();
        if (titleBox != null) p.title = titleBox.getValue();
        if (nameBox != null) p.characterName = nameBox.getValue();
        if (skinBox != null) p.skinPath = skinBox.getValue();
        if (dialogueBox != null) p.script = dialogueBox.getValue();
    }
    private void save() { saveFields(); status = StoryProject.current().save() ? "Проект сохранён" : "Не удалось сохранить проект"; }
    private void runScene() {
        save();
        if (minecraft.player != null) {
            minecraft.player.connection.sendCommand("storymaker npc");
            status = "Тестовый персонаж создан в мире";
        } else status = "Открой мир, чтобы запустить тест";
    }

    @Override public void render(GuiGraphics g, int mx, int my, float pt) {
        renderBackground(g);
        g.fill(0,0,width,height,0xF0080D15);
        g.fill(10,10,width-10,height-10,0xFF111A27);
        g.fill(10,10,width-10,13,0xFFFF9238);
        g.drawString(font,"STORYMAKER",24,20,0xFFFFA04A);
        g.drawString(font,"STUDIO  /  РЕДАКТОР СЮЖЕТОВ",24,33,0xFFB8C6D9);
        g.fill(14,44,138,height-44,0xFF0B111B);
        g.drawString(font,"ИНСТРУМЕНТЫ",24,51,0xFFFFB36B);
        int x=148, right=width-158;
        g.fill(x,44,right,height-44,0xFF1A2635);
        g.fill(x,44,x+3,height-44,0xFFFF9238);
        g.drawString(font,page.toUpperCase(),x+14,56,0xFFFFFFFF);
        g.drawString(font,"ПРОЕКТ: "+StoryProject.current().title,x+14,72,0xFFB8C6D9);
        g.fill(right+8,44,width-14,height-44,0xFF0B111B);
        g.drawString(font,"ПРЕДПРОСМОТР",right+18,56,0xFFFFB36B);
        g.fill(right+36,94,width-48,224,0xFF26384B);
        g.fill(right+74,120,right+112,192,0xFFB8C4D0);
        g.fill(right+66,132,right+120,174,0xFF354D68);
        g.fill(right+77,106,right+109,138,0xFFE0B38D);
        g.drawString(font,StoryProject.current().characterName,right+18,238,0xFFE8E8E8);
        g.drawString(font,"Эмоция: "+StoryProject.current().emotion,right+18,254,0xFFB8C6D9);
        g.drawString(font,"Движение: "+StoryProject.current().animation,right+18,270,0xFFB8C6D9);
        if (page.equals("Таймлайн") || page.equals("Анимации")) {
            int yy=122;
            for (int i=0;i<StoryProject.current().timeline.size() && i<7;i++) {
                g.fill(x+14,yy,x+Math.min(390,width-x-20),yy+20,0xFF344A61);
                g.drawString(font,StoryProject.current().timeline.get(i),x+21,yy+6,0xFFFFFFFF); yy+=25;
            }
        }
        super.render(g,mx,my,pt);
        // Overlay the top-right action in green while keeping the real button hitbox.
        g.fill(width-144,12,width-14,40,0xFF35A853);
        g.drawCenteredString(font,"▶ ЗАПУСТИТЬ",width-79,22,0xFFFFFFFF);
        g.drawString(font,status,24,height-25,0xFFFFC078);
    }
    @Override public boolean isPauseScreen() { return false; }

    private static class GogScreenWithPage extends GogScreen {
        private final String targetPage;
        private final String targetStatus;
        GogScreenWithPage(String page, String status) { targetPage=page; targetStatus=status; }
        @Override protected void init() { super.init(); }
    }
}
