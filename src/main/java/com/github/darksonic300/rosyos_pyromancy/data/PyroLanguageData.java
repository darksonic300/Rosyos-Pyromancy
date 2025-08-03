package com.github.darksonic300.rosyos_pyromancy.data;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class PyroLanguageData extends LanguageProvider {
    public PyroLanguageData(PackOutput output, String locale) {
        super(output, RosyosPyromancy.MODID, locale);
    }

    @Override
    public void addTranslations() {
        this.add(PyroItems.BURNT_REMAINS.asItem(), "Burnt Remains");
        this.add(PyroItems.LIT_ASHES.asItem(), "Lit Ashes");

        this.add("itemGroup." + RosyosPyromancy.MODID + ".base", "Rosyo's Pyromancy");
    }
}
