package ru.gog.client;

import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import ru.gog.GogMod;
import ru.gog.entity.StoryNpc;

public class StoryNpcRenderer extends MobRenderer<StoryNpc, ZombieModel<StoryNpc>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(GogMod.MOD_ID, "textures/entity/story_npc.png");

    public StoryNpcRenderer(EntityRendererProvider.Context context) {
        super(context, new ZombieModel<>(context.bakeLayer(net.minecraft.client.model.geom.ModelLayers.ZOMBIE)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(StoryNpc entity) { return TEXTURE; }
}
