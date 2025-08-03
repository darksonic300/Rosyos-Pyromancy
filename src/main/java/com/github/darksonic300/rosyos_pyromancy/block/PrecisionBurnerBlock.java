package com.github.darksonic300.rosyos_pyromancy.block;

import com.github.darksonic300.rosyos_pyromancy.block.entity.PrecisionBurnerBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class PrecisionBurnerBlock extends AbstractFurnaceBlock {
    private MapCodec<PrecisionBurnerBlock> CODEC = simpleCodec(PrecisionBurnerBlock::new);

    public PrecisionBurnerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends AbstractFurnaceBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        //return new PrecisionBurnerBlockEntity(pos, state);
        return null;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        //return level.isClientSide ? null : createTickerHelper(blockEntityType, BlockEntityType.FURNACE, PrecisionBurnerBlockEntity::serverTick);
        return null;
    }

    @Override
    protected void openContainer(Level level, BlockPos pos, Player player) {
        BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity instanceof PrecisionBurnerBlockEntity) {
            player.openMenu((MenuProvider) blockentity);
        }
    }
}
