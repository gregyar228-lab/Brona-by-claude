package com.militaryarmor.item;

import com.militaryarmor.MilitaryArmorMod;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * The three uniforms. All of them have exactly the values of leather armor:
 * defense 1 / 3 / 2 / 1 (helmet / chestplate / leggings / boots), durability factor 5, enchantability 15,
 * no toughness, no knockback resistance, repaired with leather.
 */
public enum SoldierArmorMaterial implements ArmorMaterial {
    SOVIET("soviet"),
    GERMAN("german"),
    AMERICAN("american");

    private final String name;

    SoldierArmorMaterial(String name) {
        this.name = name;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        int base = switch (type) {
            case BOOTS -> 13;
            case LEGGINGS -> 15;
            case CHESTPLATE -> 16;
            case HELMET -> 11;
        };
        return base * 5;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return switch (type) {
            case BOOTS -> 1;
            case LEGGINGS -> 2;
            case CHESTPLATE -> 3;
            case HELMET -> 1;
        };
    }

    @Override
    public int getEnchantmentValue() {
        return 15;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ARMOR_EQUIP_LEATHER;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(Items.LEATHER);
    }

    /** "militaryarmor:soviet" -> textures/models/armor/soviet_layer_1.png (and _layer_2.png for the leggings). */
    @Override
    public String getName() {
        return MilitaryArmorMod.MODID + ":" + this.name;
    }

    @Override
    public float getToughness() {
        return 0.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.0F;
    }
}
