package com.example.rubymod;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/** Летит вперёд, затем возвращается к владельцу. Попадание в моба/блок разворачивает его. */
public class RubyBoomerangEntity extends ThrowableItemProjectile {
    private static final int OUTBOUND_TICKS = 16;
    private static final int MAX_LIFETIME = 300;
    private static final float DAMAGE = 8.0f;

    private boolean returning = false;
    private boolean creativeThrow = false;

    public RubyBoomerangEntity(EntityType<? extends RubyBoomerangEntity> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    public RubyBoomerangEntity(Level level, LivingEntity owner, ItemStack stack) {
        super(ModEntities.RUBY_BOOMERANG, owner, level);
        this.setItem(stack);
        this.setNoGravity(true);
    }

    public void setCreativeThrow(boolean value) {
        this.creativeThrow = value;
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.RUBY_BOOMERANG;
    }

    @Override
    public void tick() {
        if (!level().isClientSide) {
            Entity owner = getOwner();
            if (!returning && tickCount > OUTBOUND_TICKS) {
                returning = true;
            }
            if (tickCount > MAX_LIFETIME) {
                finish(owner);
                return;
            }
            if (returning) {
                if (owner == null || !owner.isAlive()) {
                    finish(null);
                    return;
                }
                Vec3 toOwner = owner.getBoundingBox().getCenter().subtract(position());
                if (toOwner.length() < 1.5) {
                    finish(owner);
                    return;
                }
                setDeltaMovement(toOwner.normalize().scale(1.5));
            }
        }
        super.tick();
    }

    private void finish(Entity owner) {
        if (!creativeThrow) {
            ItemStack stack = getItem().copy();
            if (owner instanceof Player player) {
                if (!player.getInventory().add(stack)) {
                    player.drop(stack, false);
                }
                level().playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.4f, 1.3f);
            } else {
                spawnAtLocation(stack);
            }
        }
        discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return !returning && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (returning) return;
        Entity target = result.getEntity();
        Entity owner = getOwner();
        DamageSource source = damageSources().thrown(this, owner == null ? this : owner);
        target.hurt(source, DAMAGE);
        playSound(SoundEvents.TRIDENT_HIT, 1.0f, 1.2f);
        returning = true;
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (returning) return;
        playSound(SoundEvents.AMETHYST_BLOCK_HIT, 1.0f, 1.0f);
        returning = true;
    }
}
