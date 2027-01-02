package com.christofmeg.mifa.client;

import com.christofmeg.mifa.common.registry.ItemRegistry;
import com.christofmeg.mifa.CommonConstants;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import org.jetbrains.annotations.NotNull;

public class ModItemModelProvider extends ModelProvider {

    public ModItemModelProvider(PackOutput output) {
        super(output, CommonConstants.MOD_ID);
    }

    @Override
    public @NotNull String getName() {
        return CommonConstants.MOD_ID + " - ItemModel";
    }

    @Override
    protected void registerModels(@NotNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
         itemModels.generateFlatItem(ItemRegistry.EFFICIENCY_ADDON_3.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.EFFICIENCY_ADDON_4.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.EFFICIENCY_ADDON_5.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.EFFICIENCY_ADDON_6.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.EFFICIENCY_ADDON_7.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.EFFICIENCY_ADDON_8.get(), ModelTemplates.FLAT_ITEM);

         itemModels.generateFlatItem(ItemRegistry.PROCESSING_ADDON_3.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.PROCESSING_ADDON_4.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.PROCESSING_ADDON_5.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.PROCESSING_ADDON_6.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.PROCESSING_ADDON_7.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.PROCESSING_ADDON_8.get(), ModelTemplates.FLAT_ITEM);

         itemModels.generateFlatItem(ItemRegistry.SPEED_ADDON_3.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.SPEED_ADDON_4.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.SPEED_ADDON_5.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.SPEED_ADDON_6.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.SPEED_ADDON_7.get(), ModelTemplates.FLAT_ITEM);
         itemModels.generateFlatItem(ItemRegistry.SPEED_ADDON_8.get(), ModelTemplates.FLAT_ITEM);

         itemModels.generateFlatItem(ItemRegistry.NETHERITE_GEAR.get(), ModelTemplates.FLAT_ITEM);
    }

}