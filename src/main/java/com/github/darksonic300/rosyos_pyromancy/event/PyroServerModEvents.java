package com.github.darksonic300.rosyos_pyromancy.event;

import com.github.darksonic300.rosyos_pyromancy.RosyoPyromancy;
import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

import java.util.Random;

//@EventBusSubscriber(modid = RosyoPyromancy.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.DEDICATED_SERVER)
public class PyroServerModEvents extends AbstractPyroEvents {

}
