package com.github.darksonic300.rosyos_pyromancy.event;

import com.github.darksonic300.rosyos_pyromancy.RosyoPyromancy;
import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.util.Random;

@EventBusSubscriber(modid = RosyoPyromancy.MODID, bus = EventBusSubscriber.Bus.GAME)
public class PyroCommonGameEvents extends AbstractPyroEvents {
    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event)
    {
        LOGGER.info("HELLO from server starting");
    }

    /**
     * If an entity dies while on fire, randomly drop up to 2 Burnt Remains.
     */
    @SubscribeEvent
    public static void onDeathWhileBurning(LivingDeathEvent event) {
        var entity = event.getEntity();
        if(entity.isOnFire()) {
            var level = event.getEntity().level();
            level.addFreshEntity(new ItemEntity(
                    level,
                    entity.getX(),
                    entity.getY(),
                    entity.getZ(),
                    new ItemStack(PyroItems.BURNT_REMAINS.asItem(), new Random().nextInt(3))
            ));
        }
    }
}
