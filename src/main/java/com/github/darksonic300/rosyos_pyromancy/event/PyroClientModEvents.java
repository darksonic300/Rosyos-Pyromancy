package com.github.darksonic300.rosyos_pyromancy.event;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = RosyosPyromancy.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class PyroClientModEvents extends AbstractPyroEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event)
    {
        // Some client setup code
        LOGGER.info("HELLO FROM CLIENT SETUP");
        LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
