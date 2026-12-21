package ru.gog.client;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;
import ru.gog.GogMod;
@Mod.EventBusSubscriber(modid=GogMod.MOD_ID, bus=Mod.EventBusSubscriber.Bus.MOD, value=net.minecraftforge.api.distmarker.Dist.CLIENT)
public final class GogKeys {
    public static final KeyMapping OPEN_GOG = new KeyMapping("key.gog.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "key.categories.gog");
    public static final KeyMapping OPEN_CODE = new KeyMapping("key.gog.code", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F, "key.categories.gog");
    private GogKeys() {}
    @SubscribeEvent public static void register(RegisterKeyMappingsEvent event) {
        event.register(OPEN_GOG);
        event.register(OPEN_CODE);
    }
}
