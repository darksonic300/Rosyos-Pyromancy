package com.github.darksonic300.rosyos_pyromancy.block.entity;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import com.github.darksonic300.rosyos_pyromancy.block.PrecisionBurnerBlock;
import com.github.darksonic300.rosyos_pyromancy.entity.PyroBlockEntityTypes;
import com.github.darksonic300.rosyos_pyromancy.recipe.BurningRecipe;
import com.github.darksonic300.rosyos_pyromancy.recipe.BurningRecipeInput;
import com.github.darksonic300.rosyos_pyromancy.recipe.PyroRecipeTypes;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeCraftingHolder;
import net.minecraft.world.inventory.StackedContentsCompatible;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class PrecisionBurnerBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer, RecipeCraftingHolder, StackedContentsCompatible {
    public static final int FUEL_SLOT = 0;
    public static final int[] INGREDIENT_INPUT_SLOTS = new int[]{1,2};
    public static final int INPUT_SLOT = 3;
    public static final int OUTPUT_SLOT = 4;

    public static final int SIZE = 5;

    private NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
    private int litTime;
    private int litDuration;
    private int heatingProgress;
    private int heatingTotalTime;
    private boolean heating;

    private final Object2IntOpenHashMap<ResourceLocation> recipesUsed = new Object2IntOpenHashMap<>();
    private final RecipeManager.CachedCheck<BurningRecipeInput, BurningRecipe> quickCheck;

    protected final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int index) {
            switch (index) {
                case 0:
                    if (litDuration > Short.MAX_VALUE) {
                        // Neo: preserve litTime / litDuration ratio on the client as data slots are synced as shorts.
                        return net.minecraft.util.Mth.floor(((double) litTime / litDuration) * Short.MAX_VALUE);
                    }

                    return PrecisionBurnerBlockEntity.this.litTime;
                case 1:
                    return Math.min(PrecisionBurnerBlockEntity.this.litDuration, Short.MAX_VALUE);
                case 2:
                    return PrecisionBurnerBlockEntity.this.heatingProgress;
                case 3:
                    return PrecisionBurnerBlockEntity.this.heatingTotalTime;
                default:
                    return 0;
            }
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0:
                    PrecisionBurnerBlockEntity.this.litTime = value;
                    break;
                case 1:
                    PrecisionBurnerBlockEntity.this.litDuration = value;
                    break;
                case 2:
                    PrecisionBurnerBlockEntity.this.heatingProgress = value;
                    break;
                case 3:
                    PrecisionBurnerBlockEntity.this.heatingTotalTime = value;
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public PrecisionBurnerBlockEntity(BlockPos pPos, BlockState pBlockState) {
        this(PyroBlockEntityTypes.PRECISION_BURNER.get(), pPos, pBlockState);
    }

    public PrecisionBurnerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
        this.quickCheck = RecipeManager.createCheck(PyroRecipeTypes.BURNING.get());
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return switch (side) {
            case UP -> new int[]{INPUT_SLOT};
            case NORTH -> new int[]{FUEL_SLOT};
            case DOWN ->  new int[]{OUTPUT_SLOT};
            default -> INGREDIENT_INPUT_SLOTS;
        };
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack itemStack, @Nullable Direction direction) {
        return true;
    }

    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return true;
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container." + RosyosPyromancy.MODID + ".precision_burner");
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        if(items.size() <= SIZE) {
            this.items = items;
        } else {
            this.items = (NonNullList<ItemStack>) items.subList(0, 7);
        }
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
        return null;
    }

    @Override
    public int getContainerSize() {
        return SIZE;
    }

    @Override
    public void setRecipeUsed(@Nullable RecipeHolder<?> recipeHolder) {
        if (recipeHolder != null) {
            ResourceLocation location = recipeHolder.id();
            this.recipesUsed.addTo(location, 1);
        }
    }

    @Override
    public @Nullable RecipeHolder<?> getRecipeUsed() {
        return null;
    }

    @Override
    public void fillStackedContents(StackedContents contents) {
        for (ItemStack itemstack : this.items) {
            contents.accountStack(itemstack);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, this.items, registries);
        CompoundTag compoundtag = tag.getCompound("RecipesUsed");

        for (String s : compoundtag.getAllKeys()) {
            this.recipesUsed.put(ResourceLocation.parse(s), compoundtag.getInt(s));
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, this.items, registries);
        CompoundTag compoundtag = new CompoundTag();
        this.recipesUsed.forEach((resourceLocation, integer) -> compoundtag.putInt(resourceLocation.toString(), integer));
        tag.put("RecipesUsed", compoundtag);
    }

    public NonNullList<ItemStack> getSideIngredients() {
        return NonNullList.of(ItemStack.EMPTY, items.get(1), items.get(2));
    }

    public ItemStack getMainIngredient() {
        return items.get(INPUT_SLOT);
    }

    public NonNullList<ItemStack> getAllIngredients() {
        var list = NonNullList.of(ItemStack.EMPTY, this.getMainIngredient());
        list.addAll(this.getSideIngredients());
        return list;
    }

    public ItemStack getFuel() {
        return items.getFirst();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PrecisionBurnerBlockEntity blockEntity) {
        boolean changed = false;

        RecipeHolder<BurningRecipe> recipeHolder = blockEntity.quickCheck.getRecipeFor(new BurningRecipeInput(blockEntity.getSideIngredients(), blockEntity.getMainIngredient()), level).orElse(null);
        int i = blockEntity.getMaxStackSize();
        boolean isCharging = false;

        if (blockEntity.canBurn(level.registryAccess(), recipeHolder, blockEntity.items, i, blockEntity)) {
            changed = true;
            ++blockEntity.heatingProgress;
            isCharging = true;
            if (blockEntity.heatingProgress == blockEntity.heatingTotalTime) {
                blockEntity.heatingProgress = 0;
                blockEntity.heatingTotalTime = getTotalProcessingTime(level, blockEntity);
                if (blockEntity.burn(level.registryAccess(), recipeHolder, blockEntity.items, i, blockEntity)) {
                    blockEntity.setRecipeUsed(recipeHolder);
                }
                isCharging = false;
                blockEntity.heating = true;
            }
        } else {
            blockEntity.heatingProgress = 0;
        }

        if (state.getValue(PrecisionBurnerBlock.CHARGING) != isCharging) {
            changed = true;
            state = state.setValue(PrecisionBurnerBlock.CHARGING, isCharging);
            level.setBlock(pos, state, 1 | 2);
        }

        if (state.getValue(PrecisionBurnerBlock.BURNING) != blockEntity.heating) {
            changed = true;
            state = state.setValue(PrecisionBurnerBlock.BURNING, blockEntity.heating);
            level.setBlock(pos, state, 1 | 2);
        }

        if (changed) {
            setChanged(level, pos, state);
        }
    }

    private static boolean canBurn(RegistryAccess registryAccess, RecipeHolder<BurningRecipe> recipe, NonNullList<ItemStack> inventory, int maxStackSize, PrecisionBurnerBlockEntity burnerBlockEntity) {
        ItemStack left = inventory.getFirst();
        ItemStack right = inventory.get(1);
        ItemStack middle = inventory.get(2);
        if (!left.isEmpty() && !middle.isEmpty() && !right.isEmpty() && recipe != null) {
            ItemStack itemstack = recipe.value().assemble(new BurningRecipeInput(burnerBlockEntity.getSideIngredients(), burnerBlockEntity.getMainIngredient()), registryAccess);
            if (itemstack.isEmpty()) {
                return false;
            } else {
                ItemStack inResultSlot = inventory.get(OUTPUT_SLOT);
                if (inResultSlot.isEmpty()) {
                    return true;
                } else if (!ItemStack.isSameItemSameComponents(inResultSlot, itemstack)) {
                    return false;
                } else {
                    // Neo fix: make furnace respect stack sizes in furnace recipes
                    return inResultSlot.getCount() + itemstack.getCount() <= maxStackSize && inResultSlot.getCount() + itemstack.getCount() <= inResultSlot.getMaxStackSize() || inResultSlot.getCount() + itemstack.getCount() <= itemstack.getMaxStackSize(); // Neo fix: make furnace respect stack sizes in furnace recipes
                }
            }
        } else {
            return false;
        }
    }

    private static boolean burn(RegistryAccess registryAccess, RecipeHolder<BurningRecipe> recipe, NonNullList<ItemStack> inventory, int maxStackSize, PrecisionBurnerBlockEntity burnerBlockEntity) {
        if (recipe != null && canBurn(registryAccess, recipe, inventory, maxStackSize, burnerBlockEntity)) {
            ItemStack itemstack = inventory.get(0);
            ItemStack itemstack1 = recipe.value().assemble(new BurningRecipeInput(burnerBlockEntity.getSideIngredients(), burnerBlockEntity.getMainIngredient()), registryAccess);
            ItemStack itemstack2 = inventory.get(2);
            if (itemstack2.isEmpty()) {
                inventory.set(2, itemstack1.copy());
            } else if (ItemStack.isSameItemSameComponents(itemstack2, itemstack1)) {
                itemstack2.grow(itemstack1.getCount());
            }

            itemstack.shrink(1);
            return true;
        } else {
            return false;
        }
    }


    private static int getTotalProcessingTime(Level level, PrecisionBurnerBlockEntity blockEntity) {
        return blockEntity.quickCheck.getRecipeFor(new BurningRecipeInput(blockEntity.getSideIngredients(), blockEntity.getMainIngredient()), level).map(recipeHolder -> recipeHolder.value().getProcessingTime()).orElse(200);
    }

    public void drops() {
        if(this.level != null)
            Containers.dropContents(this.level, this.worldPosition, this.items);
    }
}
