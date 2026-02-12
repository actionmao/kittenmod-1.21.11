package com.actionmao.kittenmod.registry;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.feature.freezing.entity.projectile.PowderSnowball;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntityType {
    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(KittenMod.MODID);
    public static final Supplier<EntityType<PowderSnowball>> POWDER_SNOWBALL =
            ENTITY_TYPES.registerEntityType("powder_snowball",
                    PowderSnowball::new,
                    MobCategory.MISC,
                    builder ->
                            builder.noLootTable()
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(4)
                            .updateInterval(10));
}
