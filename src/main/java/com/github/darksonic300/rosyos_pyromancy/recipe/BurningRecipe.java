package com.github.darksonic300.rosyos_pyromancy.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class BurningRecipe implements Recipe<BurningRecipeInput> {
    private final String group;
    private final PyroBookCategory category;
    public final NonNullList<Ingredient> inputItems = NonNullList.create();
    public final ItemStack output;
    protected final float experience;
    protected final int processingTime;

    public BurningRecipe(String group, PyroBookCategory category, List<Ingredient> inputItems, ItemStack output, float experience, int processingTime) {
        this.group = group;
        this.inputItems.addAll(inputItems);
        this.output = output;
        this.category = category;
        this.experience = experience;
        this.processingTime = processingTime;
    }
    
    @Override
    public boolean matches(BurningRecipeInput input, Level level) {
        return false;
    }

    @Override
    public ItemStack assemble(BurningRecipeInput input, HolderLookup.Provider registries) {
        return null;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return false;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return null;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return null;
    }

    @Override
    public RecipeType<?> getType() {
        return null;
    }

    public PyroBookCategory getCategory() {
        return category;
    }

    /**
     * Method that checks if the passed ingredient is present in only one of the
     * slots using the XOR operator. This enables "shapeless" recipes.
     */
    private boolean testEachSlot(BurningRecipeInput input, Ingredient ingredient) {
        return ingredient.test(input.getItem(0))
                ^ ingredient.test(input.getItem(1));
    }

    public int getProcessingTime() {
        return this.processingTime;
    }

    public static class Serializer implements RecipeSerializer<BurningRecipe> {

        private final MapCodec<BurningRecipe> codec;
        private final StreamCodec<RegistryFriendlyByteBuf, BurningRecipe> streamCodec;

        public Serializer(){
            this.codec = RecordCodecBuilder.mapCodec((instance) -> instance.group(
                    Codec.STRING.optionalFieldOf("group", "").forGetter(BurningRecipe::getGroup),
                    PyroBookCategory.CODEC.fieldOf("category").orElse(PyroBookCategory.FIRE).forGetter(BurningRecipe::getCategory),
                    Ingredient.LIST_CODEC_NONEMPTY
                            .fieldOf("ingredients")
                            .forGetter(recipe -> recipe.inputItems),
                    ItemStack.CODEC.fieldOf("output").forGetter(recipe -> recipe.output),
                    Codec.FLOAT.fieldOf("experience").orElse(0.0F).forGetter(recipe -> recipe.experience),
                    Codec.INT.fieldOf("processing_time").orElse(200).forGetter(recipe -> recipe.processingTime)
            ).apply(instance, BurningRecipe::new));

            this.streamCodec = StreamCodec.of(this::toNetwork, this::fromNetwork);
        }

        public BurningRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            String group = buffer.readUtf();
            PyroBookCategory PyroBookCategory = buffer.readEnum(PyroBookCategory.class);
            List<Ingredient> ingredients = new ArrayList<>();
            for(int i = 0; i < 3; i++) {
                ingredients.add(Ingredient.CONTENTS_STREAM_CODEC.decode(buffer));
            }

            ItemStack itemstack = ItemStack.STREAM_CODEC.decode(buffer);

            float experience = buffer.readFloat();
            int processTime = buffer.readInt();

            return new BurningRecipe(group, PyroBookCategory, ingredients, itemstack, experience, processTime);
        }

        public void toNetwork(RegistryFriendlyByteBuf buffer, BurningRecipe recipe) {
            buffer.writeUtf(recipe.getGroup());
            //buffer.writeEnum(recipe.daCategory());

            for (Ingredient ingredient : recipe.inputItems)
                Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, ingredient);

            //ItemStack.STREAM_CODEC.encode(buffer, recipe.getResult());

            //buffer.writeFloat(recipe.getExperience());
            //buffer.writeInt(recipe.getProcessingTime());
        }

        @Override
        public MapCodec<BurningRecipe> codec() {
            return this.codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, BurningRecipe> streamCodec() {
            return this.streamCodec;
        }
    }
}
