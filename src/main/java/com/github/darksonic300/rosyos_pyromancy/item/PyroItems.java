package com.github.darksonic300.rosyos_pyromancy.item;

import com.github.darksonic300.rosyos_pyromancy.RosyosPyromancy;
import com.github.darksonic300.rosyos_pyromancy.item.armor.PyroArmorMaterials;
import com.github.darksonic300.rosyos_pyromancy.item.melee.PyroBladeItem;
import com.github.darksonic300.rosyos_pyromancy.item.wand.BaseWandItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PyroItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RosyosPyromancy.MODID);

    // GENERAL

    public static DeferredItem<Item> BURNT_REMAINS = ITEMS.registerSimpleItem("burnt_remains");
    public static DeferredItem<Item> LIT_ASHES = ITEMS.registerSimpleItem("lit_ashes");


    // FIRE SCHOOL

    public static DeferredItem<Item> SPARKING_BLADE = ITEMS.register("sparking_blade", () -> new PyroBladeItem(Tiers.IRON, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.IRON, 3, -2.4F))));
    public static DeferredItem<Item> SPARKING_WAND = ITEMS.register("sparking_wand", () -> new BaseWandItem(new Item.Properties().stacksTo(1).durability(256)));

    public static DeferredItem<Item> SCARRED_HELMET = ITEMS.register("scarred_helmet", () -> new ArmorItem(PyroArmorMaterials.SCARRED, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)));
    public static DeferredItem<Item> SCARRED_CHESTPLATE = ITEMS.register("scarred_chestplate", () -> new ArmorItem(PyroArmorMaterials.SCARRED, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)));
    public static DeferredItem<Item> SCARRED_LEGGINGS = ITEMS.register("scarred_leggings", () -> new ArmorItem(PyroArmorMaterials.SCARRED, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)));
    public static DeferredItem<Item> SCARRED_BOOTS = ITEMS.register("scarred_boots", () -> new ArmorItem(PyroArmorMaterials.SCARRED, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)));

    // NETHER SCHOOL



    // MOLTEN ROCK SCHOOL


}
