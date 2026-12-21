package ru.gog.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class VisualScriptScreen extends Screen {
    public VisualScriptScreen(){ super(Component.literal("GOG — Visual Scripts")); }
    @Override protected void init(){
        addRenderableWidget(Button.builder(Component.literal("+ Событие: игрок рядом"),b->{}).bounds(12,40,190,22).build());
        addRenderableWidget(Button.builder(Component.literal("+ Действие: сказать фразу"),b->{}).bounds(12,68,190,22).build());
        addRenderableWidget(Button.builder(Component.literal("+ Условие: есть предмет"),b->{}).bounds(12,96,190,22).build());
        addRenderableWidget(Button.builder(Component.literal("Назад"),b->minecraft.setScreen(new GogScreen())).bounds(width-92,height-32,80,20).build());
    }
    @Override public void render(GuiGraphics g,int mx,int my,float pt){
        renderBackground(g);
        g.drawString(font,"ВИЗУАЛЬНЫЕ СКРИПТЫ",12,12,0x66D9A5);
        g.drawString(font,"Прототип редактора узлов: блоки пока демонстрационные.",12,25,0xFFFFFF);
        g.fill(225,40,width-12,height-42,0xCC202630);
        g.fill(245,70,420,105,0xFF245B9B); g.drawString(font,"СОБЫТИЕ",255,82,0xFFFFFF);
        g.fill(450,70,635,105,0xFF26734D); g.drawString(font,"ДЕЙСТВИЕ",460,82,0xFFFFFF);
        g.fill(420,83,450,91,0xFFFFC857);
        super.render(g,mx,my,pt);
    }
    @Override public boolean isPauseScreen(){ return false; }
}
