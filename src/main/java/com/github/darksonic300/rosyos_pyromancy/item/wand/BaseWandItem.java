package com.github.darksonic300.rosyos_pyromancy.item.wand;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.function.Predicate;

public class BaseWandItem extends AbstractWandItem {
    public BaseWandItem(Properties properties) {
        super(properties);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return (itemStack ->  itemStack.is(Items.FIRE_CHARGE));
    }

    @Override
    public int getDefaultProjectileRange() {
        return 10;
    }
}
