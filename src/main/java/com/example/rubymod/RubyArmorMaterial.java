package com.example.rubymod;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;

public final class RubyArmorMaterial {
    private RubyArmorMaterial() {}

    /** Алмаз: 3/6/8/3, твёрдость 2.0.  Незерит: 3/6/8/3, твёрдость 3.0, отбрасывание 0.1. */
    public static final Holder<ArmorMaterial> RUBY = register();

    private static Holder<ArmorMaterial> register() {
        EnumMap<ArmorItem.Type, Integer> defense = Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 3);
            map.put(ArmorItem.Type.LEGGINGS, 6);
            map.put(ArmorItem.Type.CHESTPLATE, 8);
            map.put(ArmorItem.Type.HELMET, 3);
            map.put(ArmorItem.Type.BODY, 11);
        });
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(RubyMod.id("ruby")));
        ArmorMaterial material = new ArmorMaterial(
                defense, 12, SoundEvents.ARMOR_EQUIP_DIAMOND,
                () -> Ingredient.of(ModItems.RUBY),
                layers, 2.5f, 0.05f);
        return Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, RubyMod.id("ruby"), material);
    }
}
