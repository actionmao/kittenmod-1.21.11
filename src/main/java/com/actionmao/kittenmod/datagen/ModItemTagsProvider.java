package com.actionmao.kittenmod.datagen;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.registry.ModItems;
import com.actionmao.kittenmod.tags.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, KittenMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        ModItems.ITEMS.getEntries().forEach(itemDeferredHolder -> tag(ModItemTags.FREEZING_TAG).add(itemDeferredHolder.get()));

    }
}
