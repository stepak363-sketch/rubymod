package com.example.rubymod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    private ModEntities() {}

    public static final EntityType<RubyBoomerangEntity> RUBY_BOOMERANG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, RubyMod.id("ruby_boomerang"),
            EntityType.Builder.<RubyBoomerangEntity>of(RubyBoomerangEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("ruby_boomerang"));

    public static void init() {}
}
