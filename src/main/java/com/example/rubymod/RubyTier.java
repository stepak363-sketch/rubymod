package com.example.rubymod;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

/** Рубин: между алмазом (1561 / 8.0 / 3.0) и незеритом (2031 / 9.0 / 4.0). */
public enum RubyTier implements Tier {
    RUBY;

    @Override public int getUses() { return 1800; }
    @Override public float getSpeed() { return 8.5f; }
    @Override public float getAttackDamageBonus() { return 3.5f; }
    @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.INCORRECT_FOR_DIAMOND_TOOL; }
    @Override public int getEnchantmentValue() { return 12; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.RUBY); }
}
