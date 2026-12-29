package ru.gog;

import net.minecraft.commands.Commands;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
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

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.FORGE)
    public static class CommandsHandler {
        @SubscribeEvent
        public static void registerCommands(RegisterCommandsEvent event) {
            event.getDispatcher().register(Commands.literal("storymaker")
                    .then(Commands.literal("npc")
                            .executes(context -> {
                                var player = context.getSource().getPlayerOrException();
                                StoryNpc npc = StoryEntities.STORY_NPC.get().create(player.level());
                                if (npc == null) return 0;
                                npc.moveTo(player.getX() + player.getLookAngle().x * 2.0D,
                                        player.getY(), player.getZ() + player.getLookAngle().z * 2.0D,
                                        player.getYRot(), 0.0F);
                                npc.setStoryName("Новый персонаж");
                                npc.setDialogue("Привет! Измени мой диалог в StoryMaker.");
                                player.level().addFreshEntity(npc);
                                context.getSource().sendSuccess(() ->
                                        net.minecraft.network.chat.Component.literal("NPC создан!"), false);
                                return 1;
                            })));
        }
    }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(StoryEntities.STORY_NPC.get(), StoryNpcRenderer::new);
        }
    }
}