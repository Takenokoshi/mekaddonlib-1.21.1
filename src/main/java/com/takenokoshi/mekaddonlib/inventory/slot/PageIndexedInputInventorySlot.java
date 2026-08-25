package com.takenokoshi.mekaddonlib.inventory.slot;

import java.util.function.Predicate;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.takenokoshi.mekaddonlib.inventory.container.slot.PageIndexedInventorySlot;

import mekanism.api.IContentsListener;
import net.minecraft.world.item.ItemStack;

public class PageIndexedInputInventorySlot extends LimitChangedInputInventorySlot {
    private final int page;

    protected PageIndexedInputInventorySlot(Predicate<@NotNull ItemStack> insertPredicate,
            Predicate<@NotNull ItemStack> isItemValid, @Nullable IContentsListener listener, int x, int y, int limit,
            int page) {
        super(insertPredicate, isItemValid, listener, x, y, limit);
        this.page = page;
    }

    @Override
    public PageIndexedInventorySlot createContainerSlot() {
        return new PageIndexedInventorySlot(this, getGuiX(), ((IBasicInventorySlotAccess) this).mek_addon_lib$getY(),
                getSlotType(), getSlotOverlay(),
                ((IBasicInventorySlotAccess) this).mek_addon_lib$getWarningAdder(), this::setStackUnchecked, page);
    }

    public static LimitChangedInputInventorySlot at(Predicate<@NotNull ItemStack> insertPredicate,
            Predicate<@NotNull ItemStack> isItemValid, @Nullable IContentsListener listener, int x, int y, int limit,
            int page) {
        return new PageIndexedInputInventorySlot(insertPredicate, isItemValid, listener, x, y, limit, page);
    }

    public static LimitChangedInputInventorySlot at(
            Predicate<@NotNull ItemStack> isItemValid, @Nullable IContentsListener listener, int x, int y, int limit,
            int page) {
        return new PageIndexedInputInventorySlot(isItemValid, isItemValid, listener, x, y, limit, page);
    }

}
