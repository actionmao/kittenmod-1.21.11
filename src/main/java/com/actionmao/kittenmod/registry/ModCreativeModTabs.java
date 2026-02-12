package com.actionmao.kittenmod.registry;

import com.actionmao.kittenmod.KittenMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModTabs {
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "kittenmod" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KittenMod.MODID);
    // Creates a creative tab with the id "kittenmod:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FREEZING_TAB = CREATIVE_MODE_TABS.register("freezing_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.kittenmod.freezing")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModItems.FREEZING_SNOWBALL.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.POWDER_SNOWBALL.get());
                //output.accept(ModItems.FREEZING_SNOWBALL.get());
                //output.accept(ModItems.ICE_POWDER);
                //output.accept(ModItems.TINY_ICE_POWDER);
            }).build());



}
