package com.actionmao.kittenmod.datagen;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.registry.ModBlocks;
import com.actionmao.kittenmod.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModZHCNLanguageProvider extends LanguageProvider {
    public ModZHCNLanguageProvider(PackOutput output) {
        super(output, KittenMod.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        // Blocks
        add(ModBlocks.FREEZING_SNOW_BLOCK.get(), "霜冻雪块");
        // Items
        add(ModItems.ICE_POWDER.get(), "碎冰");
        add(ModItems.TINY_ICE_POWDER.get(), "碎冰冰");
        add(ModItems.POWDER_SNOWBALL.get(), "细雪球");
        add(ModItems.FREEZING_SNOWBALL.get(), "霜冻雪球");
        // Buckets
        add(ModItems.FREEZING_SNOW_BUCKET.get(), "霜冻雪桶");
        // Creative Tab
        add("itemGroup.kittenmod.freezing", "霜冻主题");
    }
}