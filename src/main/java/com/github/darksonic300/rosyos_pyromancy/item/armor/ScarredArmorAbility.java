package com.github.darksonic300.rosyos_pyromancy.item.armor;

import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.world.entity.LivingEntity;

import java.util.Random;

public class ScarredArmorAbility {

    /**
     * Checking how many pieces of specific armor the entity is wearing.
     * Wearing only one equals to wearing none.
     *
     * @param entity Entity wearing the armor
     * @return Multiplier of Ability effectiveness
     */
    public static float getArmorSetMultiplier(LivingEntity entity) {
        float armorSetMultiplier = 0.0F;
        for (var slot : entity.getArmorSlots()) {
            if (slot.is(PyroItems.SCARRED_HELMET.asItem()) || slot.is(PyroItems.SCARRED_CHESTPLATE.asItem())
                    || slot.is(PyroItems.SCARRED_LEGGINGS.asItem()) || slot.is(PyroItems.SCARRED_BOOTS.asItem())) {
                armorSetMultiplier += 0.5f;
            }
        }

        return armorSetMultiplier < 1.0F ? 0.0F : armorSetMultiplier;
    }

    public static void fieryThorns(LivingEntity entity, LivingEntity attacker) {
        var armorSetMultiplier = getArmorSetMultiplier(entity);
        if (armorSetMultiplier == 0.0) return;

        if(new Random().nextInt(10) < 3) {
            attacker.igniteForSeconds(armorSetMultiplier * 3);
            attacker.knockback(armorSetMultiplier * 0.3, entity.getX() - attacker.getX(), entity.getZ() - attacker.getZ());
        }
    }
}
