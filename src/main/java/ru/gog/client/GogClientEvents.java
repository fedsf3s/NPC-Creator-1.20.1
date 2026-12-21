package ru.gog.client;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.gog.GogMod;
@Mod.EventBusSubscriber(modid=GogMod.MOD_ID, value=Dist.CLIENT)
public final class GogClientEvents {
    private GogClientEvents() {}
    @SubscribeEvent public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;
        while (GogKeys.OPEN_GOG.consumeClick()) mc.setScreen(new GogScreen());
        while (GogKeys.OPEN_CODE.consumeClick()) mc.setScreen(new CodeScreen());
    }
}
