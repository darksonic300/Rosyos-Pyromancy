package com.github.darksonic300.rosyos_pyromancy.block;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PyroBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RosyosPyromancy.MODID);

    public static DeferredBlock<Block> PRECISION_BURNER = BLOCKS.register("precision_burner", () -> new PrecisionBurnerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE.defaultBlockState().getBlock())));
}
