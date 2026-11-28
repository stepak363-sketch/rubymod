package com.example.rubymod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.*;

public final class ModItems {
    private ModItems() {}

    /** Рубин блестит (как зачарованный предмет). */
    public static final Item RUBY = register("ruby", new Item(new Item.Properties()) {
        @Override
        public boolean isFoil(ItemStack stack) {
            return true;
        }
    });

    public static final Item RUBY_SWORD = register("ruby_sword",
            new SwordItem(RubyTier.RUBY, new Item.Properties()
                    .attributes(SwordItem.createAttributes(RubyTier.RUBY, 3, -2.4f))));
    public static final Item RUBY_PICKAXE = register("ruby_pickaxe",
            new PickaxeItem(RubyTier.RUBY, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(RubyTier.RUBY, 1.0f, -2.8f))));
    public static final Item RUBY_AXE = register("ruby_axe",
            new AxeItem(RubyTier.RUBY, new Item.Properties()
                    .attributes(AxeItem.createAttributes(RubyTier.RUBY, 5.0f, -3.0f))));
    public static final Item RUBY_SHOVEL = register("ruby_shovel",
            new ShovelItem(RubyTier.RUBY, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(RubyTier.RUBY, 1.5f, -3.0f))));
    public static final Item RUBY_HOE = register("ruby_hoe",
            new HoeItem(RubyTier.RUBY, new Item.Properties()
                    .attributes(HoeItem.createAttributes(RubyTier.RUBY, -3.0f, 0.0f))));

    public static final Item RUBY_BOOMERANG = register("ruby_boomerang",
            new RubyBoomerangItem(new Item.Properties().durability(1200)));

    // Множитель прочности брони: алмаз 33, незерит 37 -> рубин 35
    public static final Item RUBY_HELMET = register("ruby_helmet", armor(ArmorItem.Type.HELMET));
    public static final Item RUBY_CHESTPLATE = register("ruby_chestplate", armor(ArmorItem.Type.CHESTPLATE));
    public static final Item RUBY_LEGGINGS = register("ruby_leggings", armor(ArmorItem.Type.LEGGINGS));
    public static final Item RUBY_BOOTS = register("ruby_boots", armor(ArmorItem.Type.BOOTS));

    private static Item armor(ArmorItem.Type type) {
        return new ArmorItem(RubyArmorMaterial.RUBY, type,
                new Item.Properties().durability(type.getDurability(35)));
    }

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, RubyMod.id(name), item);
    }

    public static void init() {}
}
