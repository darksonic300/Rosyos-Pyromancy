package com.github.darksonic300.rosyos_pyromancy;

import com.github.darksonic300.rosyos_pyromancy.block.PyroBlocks;
import com.github.darksonic300.rosyos_pyromancy.data.PyroItemModelData;
import com.github.darksonic300.rosyos_pyromancy.data.PyroLanguageData;
import com.github.darksonic300.rosyos_pyromancy.entity.PyroBlockEntityTypes;
import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import com.github.darksonic300.rosyos_pyromancy.item.armor.PyroArmorMaterials;
import com.github.darksonic300.rosyos_pyromancy.recipe.PyroRecipeTypes;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(RosyosPyromancy.MODID)
public class RosyosPyromancy
{
    public static final String MODID = "rosyos_pyromancy";
    private static final Logger LOGGER = LogUtils.getLogger();

    public RosyosPyromancy(IEventBus modEventBus, ModContainer modContainer)
    {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::dataSetup);

        PyroBlocks.BLOCKS.register(modEventBus);
        PyroItems.ITEMS.register(modEventBus);
        PyroTabs.CREATIVE_MODE_TABS.register(modEventBus);
        PyroArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
        PyroDamageTypes.DAMAGE_TYPES.register(modEventBus);
        PyroRecipeTypes.RECIPE_TYPES.register(modEventBus);
        PyroBlockEntityTypes.BLOCK_ENTITY_TYPES.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    public void dataSetup(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper fileHelper = event.getExistingFileHelper();
        PackOutput packOutput = generator.getPackOutput();

        // Client Data
        generator.addProvider(event.includeClient(), new PyroItemModelData(packOutput, fileHelper));
        generator.addProvider(event.includeClient(), new PyroLanguageData(packOutput, "en_us"));

        // Server Data
    }
}
