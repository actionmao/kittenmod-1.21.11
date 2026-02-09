package com.actionmao.kittenmod.tags;

import com.actionmao.kittenmod.KittenMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags{
    // Offer custom item tags according to features.
    public static final TagKey<Item> FREEZING_TAG = TagKey.create(
            // The registry key. The type of the registry must match the generic type of the tag.
            Registries.ITEM,
            // The location of the tag. This example will put our tag at data/examplemod/tags/blocks/example_tag.json.
            Identifier.fromNamespaceAndPath(KittenMod.MODID, "freezing_tag")
    );
}
