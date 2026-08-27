package com.takenokoshi.mekaddonlib.gui;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.NotNull;

import com.takenokoshi.mekaddonlib.blockentity.interfaces.IHasGuiSizeOffset;
import com.takenokoshi.mekaddonlib.blockentity.interfaces.IMultiPageMachine;
import com.takenokoshi.mekaddonlib.gui.element.GuiMekALPageViewer;
import com.takenokoshi.mekaddonlib.gui.element.IPageIndexedGuiElement;
import com.takenokoshi.mekaddonlib.inventory.container.MekALMultiPageContainer;
import com.takenokoshi.mekaddonlib.network.to_server.PacketGuiMultiPageSync;

import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.button.MekanismButton;
import mekanism.client.render.IFancyFontRenderer;
import mekanism.common.network.PacketUtils;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.interfaces.ISideConfiguration;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class GuiMekALMultiPageMachine<BE extends TileEntityMekanism & IHasGuiSizeOffset & IMultiPageMachine & ISideConfiguration>
        extends GuiConfigurableTile<BE, MekALMultiPageContainer<BE>> {

    protected int page;
    protected final int totalPages;
    protected final List<IPageIndexedGuiElement> pagedElements;

    protected GuiMekALMultiPageMachine(MekALMultiPageContainer<BE> container, Inventory inv, Component title) {
        super(container, inv, title);
        dynamicSlots = true;
        imageWidth += tile.getExtraWidth();
        imageHeight += tile.getExtraHeight();
        inventoryLabelX += tile.getExtraWidth() / 2;
        inventoryLabelY += tile.getExtraHeight();
        this.totalPages = tile.getTotalPages();
        this.pagedElements = new ArrayList<>();
    }

    protected void changePage(int i) {
        page = Math.floorMod(page + i, totalPages);
        menu.setPage(page);
        PacketUtils.sendToServer(new PacketGuiMultiPageSync(page));
        pagedElements.forEach(p -> p.setPage(page));
    }

    protected boolean nextPage(GuiElement element, double mouseX, double mouseY) {
        changePage(1);
        return true;
    }

    protected boolean previousPage(GuiElement element, double mouseX, double mouseY) {
        changePage(-1);
        return true;
    }

    @Override
    protected <T extends GuiElement> T addRenderableWidget(T element) {
        if (element instanceof IPageIndexedGuiElement paged) {
            pagedElements.add(paged);
        }
        return super.addRenderableWidget(element);
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiMekALPageViewer(this));
        addRenderableWidget(new MekanismButton(this, 12, -22, 18, 18,
                Component.literal("<"), this::previousPage));
        addRenderableWidget(new MekanismButton(this, 138, -22, 18, 18,
                Component.literal(">"), this::nextPage));
    }

    @Override
    protected void drawForegroundText(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.drawForegroundText(guiGraphics, mouseX, mouseY);
        drawScrollingString(guiGraphics, Component.literal("Page:" + (page + 1) + "/" + totalPages), 34, -18,
                IFancyFontRenderer.TextAlignment.CENTER, titleTextColor(), 100, 0, false);
    }

}
