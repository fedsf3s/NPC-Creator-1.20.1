package ru.gog.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.gog.GogMod;

public final class StoryEntities {
    public static final DeferredRegister<EntityType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GogMod.MOD_ID);

    public static final RegistryObject<EntityType<StoryNpc>> STORY_NPC = TYPES.register("story_npc",
            () -> EntityType.Builder.<StoryNpc>of(StoryNpc::new, MobCategory.MISC)
                    .sized(0.6F, 1.8F).clientTrackingRange(8).updateInterval(3)
                    .build("story_npc"));

    private StoryEntities() {}
}
