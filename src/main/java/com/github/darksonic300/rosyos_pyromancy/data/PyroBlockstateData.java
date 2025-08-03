package com.github.darksonic300.rosyos_pyromancy.data;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class PyroBlockstateData extends BlockStateProvider {
    public PyroBlockstateData(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, RosyosPyromancy.MODID, exFileHelper);
    }

    @Override
    public void registerStatesAndModels() {
    }
}
