package com.example.rubymod;

import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public final class ModBlocks {
    private ModBlocks() {}

    /** Тип "материала" для двери/люка/кнопки/плиты: открывается рукой, кнопку активируют стрелы. */
    public static final BlockSetType RUBY_SET = BlockSetTypeBuilder.copyOf(BlockSetType.IRON)
            .canOpenByHand(true)
            .canButtonBeActivatedByArrows(true)
            .register(RubyMod.id("ruby"));

    // Прочность между алмазом (3 / 5) и незеритом (30 / 50)
    public static final Block RUBY_ORE = register("ruby_ore",
            new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_ORE).strength(4.0f, 6.0f)));

    public static final Block DEEPSLATE_RUBY_ORE = register("deepslate_ruby_ore",
            new DropExperienceBlock(UniformInt.of(4, 8),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_DIAMOND_ORE).strength(6.0f, 6.0f)));

    public static final Block RUBY_BLOCK = register("ruby_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK).strength(8.0f, 12.0f)));

    public static final Block RUBY_STAIRS = register("ruby_stairs",
            new StairBlock(RUBY_BLOCK.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(RUBY_BLOCK)));

    public static final Block RUBY_SLAB = register("ruby_slab",
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(RUBY_BLOCK)));

    public static final Block RUBY_DOOR = register("ruby_door",
            new DoorBlock(RUBY_SET, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).strength(6.0f, 8.0f)));

    public static final Block RUBY_TRAPDOOR = register("ruby_trapdoor",
            new TrapDoorBlock(RUBY_SET, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_TRAPDOOR).strength(6.0f, 8.0f)));

    public static final Block RUBY_BUTTON = register("ruby_button",
            new ButtonBlock(RUBY_SET, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON)));

    public static final Block RUBY_PRESSURE_PLATE = register("ruby_pressure_plate",
            new PressurePlateBlock(RUBY_SET, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)));

    private static Block register(String name, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, RubyMod.id(name), block);
        Item.Properties props = new Item.Properties();
        BlockItem item = (block instanceof DoorBlock)
                ? new DoubleHighBlockItem(block, props)
                : new BlockItem(block, props);
        Registry.register(BuiltInRegistries.ITEM, RubyMod.id(name), item);
        return block;
    }

    public static void init() {}
}
