package com.actionmao.kittenmod.registry;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.feature.freezing.item.FreezingSnowballItem;
import com.actionmao.kittenmod.feature.freezing.item.PowderSnowballItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    // 1. Create DeferredRegister to manage item registration (contains a map for registered items)
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KittenMod.MODID);

    // 2. Create corresponding item of each block
    public static final DeferredItem<BlockItem> FREEZING_SNOW_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.FREEZING_SNOW_BLOCK);
    public static final DeferredItem<Item> POWDER_SNOWBALL = ITEMS.register("powder_snowball", registryName ->
            new PowderSnowballItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, registryName))
                    .stacksTo(16)));
    public static final DeferredItem<Item> FREEZING_SNOWBALL = ITEMS.register("freezing_snowball", registryName -> new FreezingSnowballItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName))));
    public static final DeferredItem<Item> ICE_POWDER = ITEMS.register("ice_powder", registryName -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName))));
    public static final DeferredItem<Item> TINY_ICE_POWDER = ITEMS.register("tiny_ice_powder", registryName -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName))));
    public static final DeferredHolder<Item, SolidBucketItem> FREEZING_SNOW_BUCKET = ITEMS.register(
            "freezing_snow_bucket",
            registryName -> new SolidBucketItem(
                    ModBlocks.FREEZING_SNOW_BLOCK.get(),
                    SoundEvents.BUCKET_EMPTY_POWDER_SNOW,
                    new Item.Properties()
                            .stacksTo(1)
                            .setId(ResourceKey.create(Registries.ITEM, registryName))
                            .useItemDescriptionPrefix()

            ));
}