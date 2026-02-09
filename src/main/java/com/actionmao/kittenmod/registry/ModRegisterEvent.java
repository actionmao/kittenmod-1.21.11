package com.actionmao.kittenmod.registry;

import com.actionmao.kittenmod.KittenMod;
import net.neoforged.bus.api.IEventBus;

public class ModRegisterEvent {
    public static void register(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeModTabs.CREATIVE_MODE_TABS.register(modEventBus);
        KittenMod.LOGGER.info("Finished Registry Statement");

    }
}
