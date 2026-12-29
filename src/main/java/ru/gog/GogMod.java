package ru.gog;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import ru.gog.entity.StoryEntities;
import ru.gog.entity.StoryNpc;
import ru.gog.client.StoryNpcRenderer;

@Mod(GogMod.MOD_ID)
public class GogMod {
    public static final String MOD_ID = "gog";

    public GogMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        StoryEntities.TYPES.register(modBus);
        modBus.addListener(this::registerAttributes);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(StoryEntities.STORY_NPC.get(), StoryNpc.createAttributes().build());
    }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(StoryEntities.STORY_NPC.get(), StoryNpcRenderer::new);
        }
    }
}