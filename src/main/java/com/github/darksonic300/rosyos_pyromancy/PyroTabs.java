package com.github.darksonic300.rosyos_pyromancy;

import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PyroTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RosyosPyromancy.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BASE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + RosyosPyromancy.MODID + ".base")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> PyroItems.LIT_ASHES.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(PyroItems.LIT_ASHES.get());
                output.accept(PyroItems.BURNT_REMAINS.get());
                output.accept(PyroItems.SPARKING_BLADE.get());
                output.accept(PyroItems.SPARKING_WAND.get());
                output.accept(PyroItems.SCARRED_HELMET.get());
                output.accept(PyroItems.SCARRED_CHESTPLATE.get());
                output.accept(PyroItems.SCARRED_LEGGINGS.get());
                output.accept(PyroItems.SCARRED_BOOTS.get());
            }).build());
}
