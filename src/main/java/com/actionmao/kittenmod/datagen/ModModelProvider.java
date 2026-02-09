package com.actionmao.kittenmod.datagen;

import com.actionmao.kittenmod.KittenMod;
import com.actionmao.kittenmod.registry.ModBlocks;
import com.actionmao.kittenmod.registry.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;

/**
 * Provides model generation logic for all custom blocks/items in the KittenMod freezing feature.
 * Generates both block state models and item models, following vanilla Minecraft's data generation patterns.
 */
public class ModModelProvider extends ModelProvider {

    /**
     * Initialize the model provider with output destination and mod ID.
     * @param output PackOutput instance for writing generated model files to the correct directory
     */
    public ModModelProvider(PackOutput output) {
        super(output, KittenMod.MODID);
    }

    /**
     * Register all custom block and item models for the mod.
     * This method is called automatically during data generation.
     * @param blockModels Generator for block state/models (handles cube/texture mapping for blocks)
     * @param itemModels Generator for item models (handles flat/sprite-based models for items)
     */
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // ========== 方块模型：生成立方体模型（6面同纹理） ==========
        Block freezingSnowBlock = ModBlocks.FREEZING_SNOW_BLOCK.get();
        blockModels.createTrivialCube(freezingSnowBlock);

        // ========== 物品模型：生成扁平物品模型（适配雪球、粉末、桶类） ==========
        // 冰冻雪桶
        itemModels.generateFlatItem(ModItems.FREEZING_SNOW_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        // 细雪球
        itemModels.generateFlatItem(ModItems.POWDER_SNOWBALL.get(), ModelTemplates.FLAT_ITEM);
        // 冰冻雪球
        itemModels.generateFlatItem(ModItems.FREEZING_SNOWBALL.get(), ModelTemplates.FLAT_ITEM);
        // 冰晶粉末
        itemModels.generateFlatItem(ModItems.ICE_POWDER.get(), ModelTemplates.FLAT_ITEM);
        // 微冰晶粉末
        itemModels.generateFlatItem(ModItems.TINY_ICE_POWDER.get(), ModelTemplates.FLAT_ITEM);


    }
}