package com.actionmao.kittenmod.datagen;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.registry.ModBlocks;
import com.actionmao.kittenmod.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModENUSLanguageProvider extends LanguageProvider {
    public ModENUSLanguageProvider(PackOutput output) {
        super(output, KittenMod.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        // Blocks
        add(ModBlocks.FREEZING_SNOW_BLOCK.get(), "Freezing Snow Block");
        // Items
        add(ModItems.ICE_POWDER.get(), "Ice Powder");
        add(ModItems.TINY_ICE_POWDER.get(), "Tiny Ice Powder");
        add(ModItems.POWDER_SNOWBALL.get(), "Powder Snowball");
        add(ModItems.FREEZING_SNOWBALL.get(), "Freezing Snowball");
        // Buckets
        add(ModItems.FREEZING_SNOW_BUCKET.get(), "Freezing Snow Bucket");
        // Creative Tab
        add("itemGroup.kittenmod.freezing", "Freezing Theme");
    }
}