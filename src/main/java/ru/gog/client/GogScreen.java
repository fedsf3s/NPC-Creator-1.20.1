package ru.gog.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class GogScreen extends Screen {
    public GogScreen() { super(Component.literal("GOG — Scene Editor")); }
    @Override protected void init() {
        int x=width/2-150, y=height/2-65;
        addRenderableWidget(Button.builder(Component.literal("Сцены и объекты"), b -> {}).bounds(x,y,145,22).build());
        addRenderableWidget(Button.builder(Component.literal("NPC / Персонажи"), b -> {}).bounds(x+155,y,145,22).build());
        addRenderableWidget(Button.builder(Component.literal("Визуальные скрипты"), b -> minecraft.setScreen(new VisualScriptScreen())).bounds(x,y+30,145,22).build());
        addRenderableWidget(Button.builder(Component.literal("Импорт моделей"), b -> {}).bounds(x+155,y+30,145,22).build());
        addRenderableWidget(Button.builder(Component.literal("Редактор кода (F)"), b -> minecraft.setScreen(new CodeScreen())).bounds(x,y+60,145,22).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose()).bounds(x+155,y+60,145,22).build());
    }
    @Override public void render(GuiGraphics g,int mx,int my,float pt) {
        renderBackground(g);
        g.drawCenteredString(font,"GOG",width/2,height/2-105,0x66D9A5);
        g.drawCenteredString(font,"Редактор игровых сцен внутри Minecraft",width/2,height/2-88,0xFFFFFF);
        super.render(g,mx,my,pt);
    }
    @Override public boolean isPauseScreen(){ return false; }
}
