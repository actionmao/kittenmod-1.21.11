package com.actionmao.kittenmod.feature.freezing.block;

import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.PowderSnowBlock;


// Custom PowderSnowBlock with bucket interaction (for consistency with freezing snow block)
public class CustomPowderSnowBlock extends PowderSnowBlock implements BucketPickup {
    public CustomPowderSnowBlock(Properties properties) {
        super(properties);
    }


}
