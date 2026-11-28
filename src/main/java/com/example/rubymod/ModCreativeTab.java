package com.example.rubymod;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTab {
    private ModCreativeTab() {}

    public static final CreativeModeTab RUBY_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB, RubyMod.id("ruby"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.rubymod.ruby"))
                    .icon(() -> new ItemStack(ModItems.RUBY))
                    .displayItems((params, out) -> {
                        out.accept(ModItems.RUBY);
                        out.accept(ModBlocks.RUBY_ORE);
                        out.accept(ModBlocks.DEEPSLATE_RUBY_ORE);
                        out.accept(ModBlocks.RUBY_BLOCK);
                        out.accept(ModBlocks.RUBY_STAIRS);
                        out.accept(ModBlocks.RUBY_SLAB);
                        out.accept(ModBlocks.RUBY_DOOR);
                        out.accept(ModBlocks.RUBY_TRAPDOOR);
                        out.accept(ModBlocks.RUBY_BUTTON);
                        out.accept(ModBlocks.RUBY_PRESSURE_PLATE);
                        out.accept(ModItems.RUBY_SWORD);
                        out.accept(ModItems.RUBY_PICKAXE);
                        out.accept(ModItems.RUBY_AXE);
                        out.accept(ModItems.RUBY_SHOVEL);
                        out.accept(ModItems.RUBY_HOE);
                        out.accept(ModItems.RUBY_BOOMERANG);
                        out.accept(ModItems.RUBY_HELMET);
                        out.accept(ModItems.RUBY_CHESTPLATE);
                        out.accept(ModItems.RUBY_LEGGINGS);
                        out.accept(ModItems.RUBY_BOOTS);
                    })
                    .build());

    public static void init() {}
}
