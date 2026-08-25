package com.takenokoshi.mekaddonlib.inventory.slot;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.takenokoshi.mekaddonlib.inventory.container.slot.PageIndexedInventorySlot;

import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.common.inventory.slot.BasicInventorySlot;
import net.minecraft.world.item.ItemStack;

public class PadeIndexedBasicInventorySlot extends BasicInventorySlot {
    private final int page;
    private final int changedLimit;

    public PadeIndexedBasicInventorySlot(int limit, BiPredicate<@NotNull ItemStack, @NotNull AutomationType> canExtract,
            BiPredicate<@NotNull ItemStack, @NotNull AutomationType> canInsert, Predicate<@NotNull ItemStack> validator,
            @Nullable IContentsListener listener, int x, int y, int page, int changedLimit) {
        super(limit, canExtract, canInsert, validator, listener, x, y);
        this.page = page;
        this.changedLimit = changedLimit;
    }

    public PadeIndexedBasicInventorySlot(BiPredicate<@NotNull ItemStack, @NotNull AutomationType> canExtract,
            BiPredicate<@NotNull ItemStack, @NotNull AutomationType> canInsert, Predicate<@NotNull ItemStack> validator,
            @Nullable IContentsListener listener, int x, int y, int page, int changedLimit) {
        super(canExtract, canInsert, validator, listener, x, y);
        this.page = page;
        this.changedLimit = changedLimit;
    }

    public PadeIndexedBasicInventorySlot(Predicate<@NotNull ItemStack> canExtract,
            Predicate<@NotNull ItemStack> canInsert, Predicate<@NotNull ItemStack> validator,
            @Nullable IContentsListener listener, int x, int y, int page, int changedLimit) {
        super(canExtract, canInsert, validator, listener, x, y);
        this.page = page;
        this.changedLimit = changedLimit;
    }

    @Override
    public int getLimit(ItemStack stack) {
        return changedLimit;
    }

    @Override
    public PageIndexedInventorySlot createContainerSlot() {
        return new PageIndexedInventorySlot(this, getGuiX(), ((IBasicInventorySlotAccess) this).mek_addon_lib$getY(),
                getSlotType(), getSlotOverlay(),
                ((IBasicInventorySlotAccess) this).mek_addon_lib$getWarningAdder(), this::setStackUnchecked, page);
    }
}
