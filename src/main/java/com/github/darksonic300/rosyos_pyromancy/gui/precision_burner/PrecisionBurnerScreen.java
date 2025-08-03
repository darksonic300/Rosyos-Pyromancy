package com.github.darksonic300.rosyos_pyromancy.gui.precision_burner;

import com.github.darksonic300.rosyos_pyromancy.block.entity.PrecisionBurnerBlockEntity;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class PrecisionBurnerScreen extends AbstractContainerScreen<PrecisionBurnerMenu> implements RecipeUpdateListener {

    public PrecisionBurnerScreen(PrecisionBurnerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {

    }

    @Override
    public void recipesUpdated() {

    }

    @Override
    public RecipeBookComponent getRecipeBookComponent() {
        return null;
    }
}
