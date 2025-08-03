package com.github.darksonic300.rosyos_pyromancy.block;

import com.github.darksonic300.rosyos_pyromancy.RosyoPyromancy;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PyroBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RosyoPyromancy.MODID);

    public static DeferredBlock<Block> PRECISION_BURNER = BLOCKS.registerSimpleBlock("precision_burner");
}
