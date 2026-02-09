package com.actionmao.kittenmod.datagen;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.registry.ModBlocks;
import com.actionmao.kittenmod.tags.ModBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, KittenMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        ModBlocks.BLOCKS.getEntries().forEach(blockDeferredHolder -> tag(ModBlockTags.FREEZING_BLOCK_TAG).add(blockDeferredHolder.get()));

    }
}
