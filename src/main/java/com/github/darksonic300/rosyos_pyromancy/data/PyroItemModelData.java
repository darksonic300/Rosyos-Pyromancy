package com.github.darksonic300.rosyos_pyromancy.data;

import com.github.darksonic300.rosyos_pyromancy.RosyoPyromancy;
import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class PyroItemModelData extends ItemModelProvider {
    public PyroItemModelData(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, RosyoPyromancy.MODID, existingFileHelper);
    }

    @Override
    public void registerModels() {
        this.basicItem(PyroItems.BURNT_REMAINS.asItem());
        this.basicItem(PyroItems.LIT_ASHES.asItem());
    }
}
