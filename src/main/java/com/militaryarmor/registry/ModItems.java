package com.militaryarmor.registry;

import com.militaryarmor.MilitaryArmorMod;
import com.militaryarmor.item.SoldierArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MilitaryArmorMod.MODID);

    /** Every armor piece, in the order of the creative tab. */
    public static final List<RegistryObject<Item>> ALL = new ArrayList<>();

    public static final RegistryObject<Item> SOVIET_HELMET = piece("soviet_helmet", SoldierArmorMaterial.SOVIET, ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> SOVIET_CHESTPLATE = piece("soviet_chestplate", SoldierArmorMaterial.SOVIET, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> SOVIET_LEGGINGS = piece("soviet_leggings", SoldierArmorMaterial.SOVIET, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> SOVIET_BOOTS = piece("soviet_boots", SoldierArmorMaterial.SOVIET, ArmorItem.Type.BOOTS);

    public static final RegistryObject<Item> GERMAN_HELMET = piece("german_helmet", SoldierArmorMaterial.GERMAN, ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> GERMAN_CHESTPLATE = piece("german_chestplate", SoldierArmorMaterial.GERMAN, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> GERMAN_LEGGINGS = piece("german_leggings", SoldierArmorMaterial.GERMAN, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> GERMAN_BOOTS = piece("german_boots", SoldierArmorMaterial.GERMAN, ArmorItem.Type.BOOTS);

    public static final RegistryObject<Item> AMERICAN_HELMET = piece("american_helmet", SoldierArmorMaterial.AMERICAN, ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> AMERICAN_CHESTPLATE = piece("american_chestplate", SoldierArmorMaterial.AMERICAN, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> AMERICAN_LEGGINGS = piece("american_leggings", SoldierArmorMaterial.AMERICAN, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> AMERICAN_BOOTS = piece("american_boots", SoldierArmorMaterial.AMERICAN, ArmorItem.Type.BOOTS);

    private static RegistryObject<Item> piece(String name, SoldierArmorMaterial material, ArmorItem.Type type) {
        RegistryObject<Item> object = ITEMS.register(name, () -> new ArmorItem(material, type, new Item.Properties()));
        ALL.add(object);
        return object;
    }
}
