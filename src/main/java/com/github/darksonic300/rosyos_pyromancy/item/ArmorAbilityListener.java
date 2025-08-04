package com.github.darksonic300.rosyos_pyromancy.item;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import com.github.darksonic300.rosyos_pyromancy.item.armor.ScarredArmorAbility;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = RosyosPyromancy.MODID)
public class ArmorAbilityListener {
    @SubscribeEvent
    public static void onDamageTaken(LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;
        ScarredArmorAbility.fieryThorns(event.getEntity(), attacker);
    }
}
