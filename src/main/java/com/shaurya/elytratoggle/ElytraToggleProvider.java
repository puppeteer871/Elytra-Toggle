package com.shaurya.elytratoggle;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class ElytraToggleProvider implements ICapabilitySerializable<CompoundTag> {
    public static final Capability<IElytraToggle> ELYTRA_TOGGLE = CapabilityManager.get(new CapabilityToken<>(){});

    private final IElytraToggle instance = new ElytraToggle();
    private final LazyOptional<IElytraToggle> optional = LazyOptional.of(() -> instance);

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        return cap == ELYTRA_TOGGLE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        nbt.putBoolean("ElytraEnabled", instance.isEnabled());
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        instance.setEnabled(nbt.getBoolean("ElytraEnabled"));
    }
}
