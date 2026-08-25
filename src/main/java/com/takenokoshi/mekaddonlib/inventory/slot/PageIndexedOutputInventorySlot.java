package com.takenokoshi.mekaddonlib.inventory.slot;

import org.jetbrains.annotations.Nullable;

import com.takenokoshi.mekaddonlib.inventory.container.slot.PageIndexedInventorySlot;

import mekanism.api.IContentsListener;

public class PageIndexedOutputInventorySlot extends LimitChangedOutputInventorySlot {
    private final int page;

    protected PageIndexedOutputInventorySlot(@Nullable IContentsListener listener, int x, int y, int limit, int page) {
        super(listener, x, y, limit);
        this.page = page;
    }

    @Override
    public PageIndexedInventorySlot createContainerSlot() {
        return new PageIndexedInventorySlot(this, getGuiX(), ((IBasicInventorySlotAccess) this).mek_addon_lib$getY(),
                getSlotType(), getSlotOverlay(),
                ((IBasicInventorySlotAccess) this).mek_addon_lib$getWarningAdder(), this::setStackUnchecked, page);
    }

    public static PageIndexedOutputInventorySlot at(@Nullable IContentsListener listener, int x, int y, int limit, int page) {
        return new PageIndexedOutputInventorySlot(listener, x, y, limit, page);
    }

}
