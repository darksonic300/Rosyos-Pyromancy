package com.github.darksonic300.rosyos_pyromancy;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class PyroDamageTypes {
    public static final DeferredRegister<DamageType> DAMAGE_TYPES = DeferredRegister.create(Registries.DAMAGE_TYPE, RosyosPyromancy.MODID);

    //public static DeferredHolder<DamageType, DamageType> NETHER_FIRE = DAMAGE_TYPES.register("nether_fire", () -> new DamageType());
    //public static DeferredHolder<DamageType, DamageType> MOLTEN_ROCK_FIRE = DAMAGE_TYPES.register("molten_rock_fire", () -> new DamageType());
}
