package com.github.darksonic300.rosyos_pyromancy.block;

import com.github.darksonic300.rosyos_pyromancy.block.entity.PrecisionBurnerBlockEntity;
import com.github.darksonic300.rosyos_pyromancy.entity.PyroBlockEntityTypes;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.Nullable;

public class PrecisionBurnerBlock extends AbstractFurnaceBlock {
    private MapCodec<PrecisionBurnerBlock> CODEC = simpleCodec(PrecisionBurnerBlock::new);
    public static final BooleanProperty CHARGING = PyroBlockStateProperties.BURNER_CHARGING;
    public static final BooleanProperty BURNING = PyroBlockStateProperties.BURNER_BURNING;

    public PrecisionBurnerBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(CHARGING, false).setValue(BURNING, false));
    }

    @Override
    protected MapCodec<PrecisionBurnerBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CHARGING, BURNING);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PrecisionBurnerBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return createTicker(level, blockEntityType, PyroBlockEntityTypes.PRECISION_BURNER.get());
    }

    @Nullable
    protected static <T extends BlockEntity> BlockEntityTicker<T> createTicker(Level level, BlockEntityType<T> serverType, BlockEntityType<? extends PrecisionBurnerBlockEntity> clientType) {
        return level.isClientSide() ? null : createTickerHelper(serverType, clientType, PrecisionBurnerBlockEntity::serverTick);
    }

    @Override
    protected void openContainer(Level level, BlockPos pos, Player player) {
        BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity instanceof PrecisionBurnerBlockEntity) {
            player.openMenu((PrecisionBurnerBlockEntity) blockentity);
        }
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (pState.getBlock() != pNewState.getBlock()) {
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if (blockEntity instanceof PrecisionBurnerBlockEntity) {
                ((PrecisionBurnerBlockEntity) blockEntity).drops();
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }
}
