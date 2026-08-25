package com.takenokoshi.mekaddonlib.inventory.slot;

import java.util.function.Consumer;

import mekanism.common.inventory.warning.ISupportsWarning;

public interface IBasicInventorySlotAccess {
    int mek_addon_lib$getY();

    Consumer<ISupportsWarning<?>> mek_addon_lib$getWarningAdder();
}
