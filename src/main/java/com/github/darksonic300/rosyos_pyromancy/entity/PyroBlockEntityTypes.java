package com.github.darksonic300.rosyos_pyromancy.entity;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import com.github.darksonic300.rosyos_pyromancy.block.PyroBlocks;
import com.github.darksonic300.rosyos_pyromancy.block.entity.PrecisionBurnerBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PyroBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, RosyosPyromancy.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PrecisionBurnerBlockEntity>> PRECISION_BURNER =
            BLOCK_ENTITY_TYPES.register("precision_burner", () -> BlockEntityType.Builder.of(PrecisionBurnerBlockEntity::new,
                    PyroBlocks.PRECISION_BURNER.get()).build(null));

}
