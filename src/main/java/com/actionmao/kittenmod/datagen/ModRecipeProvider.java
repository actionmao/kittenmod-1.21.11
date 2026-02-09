package com.actionmao.kittenmod.datagen;

import com.actionmao.kittenmod.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

/**
 * Data generator for crafting recipes
 */
public class ModRecipeProvider extends RecipeProvider {
    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    /**
     * Builds all custom recipes for the mod (crafting).
     */
    @Override
    protected void buildRecipes() {
        // -------------------------- BLOCK CRAFTING RECIPES --------------------------
        // 1. Craft Powder Snow Bucket: 4x Powder Snowball + 1x Bucket
        ShapedRecipeBuilder.shaped(this.registries.lookupOrThrow(Registries.ITEM),
                        RecipeCategory.MISC,
                        Items.POWDER_SNOW_BUCKET,
                        1)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', ModItems.POWDER_SNOWBALL)
                .define('*', Items.BUCKET)
                .unlockedBy("has_powder_snowball", has(ModItems.POWDER_SNOWBALL))
                .save(this.output, "powder_snow_bucket_from_powder_snowball"); // Unique recipe ID

        // 2. Craft Freezing Snow Bucket: 4x Freezing Snowball + 1x Bucket
        ShapedRecipeBuilder.shaped(this.registries.lookupOrThrow(Registries.ITEM),
                        RecipeCategory.MISC,
                        ModItems.FREEZING_SNOW_BUCKET.get(),
                        1)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', ModItems.FREEZING_SNOWBALL)
                .define('*', Items.BUCKET)
                .unlockedBy("has_freezing_snowball", has(ModItems.FREEZING_SNOWBALL))
                .save(this.output, "freezing_snow_bucket"); // Unique recipe ID

        // -------------------------- ITEM CRAFTING RECIPES --------------------------
        // 1. Craft Freezing Snowball: Powder Snowball + Tiny Ice Powder (shapeless)
        ShapelessRecipeBuilder.shapeless(this.registries.lookupOrThrow(Registries.ITEM),
                        RecipeCategory.MISC,
                        ModItems.FREEZING_SNOWBALL,
                        1)
                .requires(ModItems.POWDER_SNOWBALL)
                .requires(ModItems.TINY_ICE_POWDER)
                .unlockedBy("has_tiny_ice_powder", has(ModItems.TINY_ICE_POWDER))
                .save(this.output, "freezing_snowball_from_powder"); // Unique recipe ID

        // 2. Reverse craft: Powder Snow Bucket → 4x Powder Snowball + 1x Bucket
        ShapelessRecipeBuilder.shapeless(this.registries.lookupOrThrow(Registries.ITEM),
                        RecipeCategory.MISC,
                        ModItems.POWDER_SNOWBALL,
                        4)
                .requires(Items.POWDER_SNOW_BUCKET)
                .unlockedBy("has_powder_snow_bucket", has(Items.POWDER_SNOW_BUCKET))
                .save(this.output, "powder_snowball_from_bucket"); // Unique recipe ID

        // 3. Reverse craft: Freezing Snow Bucket → 4x Freezing Snowball + 1x Bucket
        ShapelessRecipeBuilder.shapeless(this.registries.lookupOrThrow(Registries.ITEM),
                        RecipeCategory.MISC,
                        ModItems.FREEZING_SNOWBALL,
                        4)
                .requires(ModItems.FREEZING_SNOW_BUCKET.get())
                .unlockedBy("has_freezing_snow_bucket", has(ModItems.FREEZING_SNOW_BUCKET.get()))
                .save(this.output, "freezing_snowball_from_bucket"); // Unique recipe ID
    }

    /**
     * Runner class to execute recipe data generation.
     * Binds the recipe provider to the mod's data output pipeline.
     */
    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
            return new ModRecipeProvider(provider, recipeOutput);
        }

        @Override
        public String getName() {
            return "ModRecipeProvider"; // Name for Gradle task logging
        }
    }
}