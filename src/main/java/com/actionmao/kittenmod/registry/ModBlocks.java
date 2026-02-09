package com.actionmao.kittenmod.registry;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.feature.freezing.block.FreezingSnowBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, KittenMod.MODID);
    public static final DeferredHolder<Block, FreezingSnowBlock> FREEZING_SNOW_BLOCK = BLOCKS.register(
            "freezing_snow_block",
            registryName -> new FreezingSnowBlock(BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, registryName))
                    .mapColor(MapColor.SNOW)
                    .strength(0.30F)
                    .sound(SoundType.POWDER_SNOW)
                    .dynamicShape()
                    .noOcclusion())

    );

}