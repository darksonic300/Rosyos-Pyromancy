package com.github.darksonic300.rosyos_pyromancy.recipe;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PyroRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(BuiltInRegistries.RECIPE_TYPE, RosyosPyromancy.MODID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<BurningRecipe>> BURNING = RECIPE_TYPES.register("burning", () ->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(RosyosPyromancy.MODID, "burning")));

}
