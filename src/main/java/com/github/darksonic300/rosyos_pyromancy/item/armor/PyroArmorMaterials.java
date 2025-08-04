package com.github.darksonic300.rosyos_pyromancy.item.armor;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class PyroArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(BuiltInRegistries.ARMOR_MATERIAL, RosyosPyromancy.MODID);

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCARRED = ARMOR_MATERIALS.register("scarred", () -> new ArmorMaterial(
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 2);
                map.put(ArmorItem.Type.LEGGINGS, 5);
                map.put(ArmorItem.Type.CHESTPLATE, 6);
                map.put(ArmorItem.Type.HELMET, 2);
                map.put(ArmorItem.Type.BODY, 5);
            }), 9, SoundEvents.ARMOR_EQUIP_IRON, ()-> Ingredient.of(Items.IRON_INGOT.asItem()),
            List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(RosyosPyromancy.MODID, "scarred"))),
            0.0F, 0.0F
    ));
}
