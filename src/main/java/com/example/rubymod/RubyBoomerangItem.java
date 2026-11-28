package com.example.rubymod;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RubyBoomerangItem extends Item {
    public RubyBoomerangItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);

        if (!level.isClientSide) {
            // Каждый бросок стоит 1 прочности
            held.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
            if (!held.isEmpty()) {
                RubyBoomerangEntity boomerang = new RubyBoomerangEntity(level, player, held.copy());
                boomerang.setCreativeThrow(player.getAbilities().instabuild);
                boomerang.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0f, 1.6f, 0.5f);
                level.addFreshEntity(boomerang);
                if (!player.getAbilities().instabuild) {
                    held.shrink(1);
                }
            }
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TRIDENT_THROW.value(), SoundSource.PLAYERS, 0.8f, 1.2f);
        }
        player.getCooldowns().addCooldown(this, 15);
        return InteractionResultHolder.sidedSuccess(held, level.isClientSide());
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
        return repairCandidate.is(ModItems.RUBY);
    }
}
