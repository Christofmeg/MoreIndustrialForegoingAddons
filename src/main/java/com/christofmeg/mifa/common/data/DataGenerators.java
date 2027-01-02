package com.christofmeg.mifa.common.data;

import com.christofmeg.mifa.CommonConstants;
import com.christofmeg.mifa.client.ModItemModelProvider;
import com.christofmeg.mifa.client.ModLanguageProvider;
import com.christofmeg.mifa.common.provider.ModFluidTagsProvider;
import com.christofmeg.mifa.common.provider.ModItemTagsProvider;
import com.christofmeg.mifa.common.provider.ModRecipeProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.server.packs.PackType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = CommonConstants.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator gen = event.getGenerator();
        PackOutput packOutput = gen.getPackOutput();
        var lookupProvider = event.getLookupProvider();

        event.addProvider(new ModLanguageProvider(packOutput));
        event.addProvider(new ModItemModelProvider(packOutput));

        event.addProvider(ModRecipeProvider.runner(packOutput, lookupProvider, event.getResourceManager(PackType.SERVER_DATA)));
        event.addProvider(new ModItemTagsProvider(packOutput, lookupProvider));
        event.addProvider(new ModFluidTagsProvider(packOutput, lookupProvider));
    }

}