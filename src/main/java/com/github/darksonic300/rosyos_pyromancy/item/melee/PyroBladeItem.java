package com.github.darksonic300.rosyos_pyromancy.item.melee;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

public class PyroBladeItem extends SwordItem {
    public PyroBladeItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource damageSource) {
        if (!target.isOnFire()) return super.getAttackDamageBonus(target, damage, damageSource);

        return switch (this.getTier()) {
            case Tiers.IRON -> 0.5F;
            case Tiers.DIAMOND -> 1.0F;
            case Tiers.NETHERITE -> 1.5F;
            default -> super.getAttackDamageBonus(target, damage, damageSource);
        };
    }
}
