package com.github.darksonic300.rosyos_pyromancy.recipe;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

import java.util.List;

public record BurningRecipeInput(List<ItemStack> inputs, ItemStack item) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return index > this.size() - 1 ? item : this.inputs.get(index);
    }

    @Override
    public int size() {
        return this.inputs.size() + 1;
    }
}
