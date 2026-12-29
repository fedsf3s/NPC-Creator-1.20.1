package ru.gog.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.DistExecutor;
import ru.gog.client.ClientDialogue;

public class StoryNpc extends PathfinderMob {
    private static final EntityDataAccessor<String> DIALOGUE =
            SynchedEntityData.defineId(StoryNpc.class, EntityDataSerializers.STRING);

    public StoryNpc(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.0D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DIALOGUE, "Привет! Это мой первый диалог.");
    }

    public String getDialogue() { return entityData.get(DIALOGUE); }
    public void setDialogue(String value) {
        entityData.set(DIALOGUE, value == null || value.isBlank() ? "..." : value);
    }

    public void setStoryName(String value) {
        setCustomName(Component.literal(value == null || value.isBlank() ? "Персонаж" : value));
        setCustomNameVisible(true);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (level().isClientSide) {
            String name = getCustomName() == null ? "Персонаж" : getCustomName().getString();
            DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
                    () -> () -> ClientDialogue.open(name, getDialogue()));
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public boolean isPersistenceRequired() { return true; }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("StoryDialogue", getDialogue());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("StoryDialogue")) setDialogue(tag.getString("StoryDialogue"));
        if (getCustomName() != null) setCustomNameVisible(true);
    }
}
