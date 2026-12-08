package de.plushduck;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class PlushDuckEntity extends Entity {
    public PlushDuckEntity(EntityType<? extends PlushDuckEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    @Override
    public void tick() {
        super.tick();
        this.noPhysics = true;
        if (this.getVehicle() == null && !this.level().isClientSide()) {
            this.discard();
        }
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        // Position just above the player's head. The helmet remains equipped and visible below it.
        return passenger.position().add(0.0, passenger.getBbHeight() + 0.22, 0.0);
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) {}
}
