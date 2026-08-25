package com.takenokoshi.mekaddonlib.mixin.mekanism;

import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import com.takenokoshi.mekaddonlib.inventory.slot.IBasicInventorySlotAccess;

import mekanism.common.inventory.slot.BasicInventorySlot;
import mekanism.common.inventory.warning.ISupportsWarning;

@Mixin(value = { BasicInventorySlot.class }, remap = false)
public class BasicInventorySlotMixin implements IBasicInventorySlotAccess {
    @Shadow
    @Final
    private int y;

    @Shadow
    private @Nullable Consumer<ISupportsWarning<?>> warningAdder;

    @Override
    public int mek_addon_lib$getY() {
        return y;
    }

    @Override
    public Consumer<ISupportsWarning<?>> mek_addon_lib$getWarningAdder() {
        return warningAdder;
    }

}
