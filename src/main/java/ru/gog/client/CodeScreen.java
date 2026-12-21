package ru.gog.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class CodeScreen extends Screen {
    private EditBox code;
    public CodeScreen(){ super(Component.literal("GOG — Code")); }
    @Override protected void init(){
        code=new EditBox(font,12,45,width-24,height-100,Component.literal("GOG script"));
        code.setValue("// GOG script editor prototype\n// Script execution is not available yet.");
        code.setMaxLength(20000);
        addRenderableWidget(code);
        addRenderableWidget(Button.builder(Component.literal("Назад"),b->minecraft.setScreen(new GogScreen())).bounds(width-92,height-32,80,20).build());
    }
    @Override public void render(GuiGraphics g,int mx,int my,float pt){
        renderBackground(g);
        g.drawString(font,"GOG CODE — F",12,18,0x66D9A5);
        g.drawString(font,"Текстовый редактор-заготовка; выполнение кода пока отключено.",12,32,0xFFFFFF);
        super.render(g,mx,my,pt);
    }
    @Override public boolean isPauseScreen(){ return false; }
}
