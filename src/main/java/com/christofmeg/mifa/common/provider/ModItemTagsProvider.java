package com.christofmeg.mifa.common.provider;

import com.buuz135.industrial.module.ModuleCore;
import com.buuz135.industrial.utils.IndustrialTags;
import com.christofmeg.mifa.common.registry.ItemRegistry;
import com.christofmeg.mifa.CommonConstants;
import com.christofmeg.mifa.common.registry.TagRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.yxiao233.industrialforegoingextra.common.registry.IFEItems;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, CommonConstants.MOD_ID);
    }

    @Override
    public @NotNull String getName() {
        return CommonConstants.MOD_NAME + " - Item Tags";
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        tag(TagRegistry.Items.GEARS_NETHERITE).add(ItemRegistry.NETHERITE_GEAR.get()).addOptional(IFEItems.NETHERITE_GEAR.get());
        tag(IndustrialTags.Items.GEAR_DIAMOND).add(ModuleCore.DIAMOND_GEAR.get());
        tag(IndustrialTags.Items.GEAR_GOLD).add(ModuleCore.GOLD_GEAR.get());
        tag(IndustrialTags.Items.GEAR_IRON).add(ModuleCore.IRON_GEAR.get());

        tag(TagRegistry.Items.GEARS)
                .addTag(IndustrialTags.Items.GEAR_IRON)
                .addTag(IndustrialTags.Items.GEAR_GOLD)
                .addTag(IndustrialTags.Items.GEAR_DIAMOND)
                .addTag(TagRegistry.Items.GEARS_NETHERITE);

        tag(TagRegistry.Items.ADDONS_EFFICIENCY_1).add(ModuleCore.EFFICIENCY_ADDON_1.get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_2).add(ModuleCore.EFFICIENCY_ADDON_2.get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_3).add(ItemRegistry.EFFICIENCY_ADDON_3.get()).addOptional(IFEItems.EFFICIENCY_ADDONS.getAddonItem(3).get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_4).add(ItemRegistry.EFFICIENCY_ADDON_4.get()).addOptional(IFEItems.EFFICIENCY_ADDONS.getAddonItem(4).get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_5).add(ItemRegistry.EFFICIENCY_ADDON_5.get()).addOptional(IFEItems.EFFICIENCY_ADDONS.getAddonItem(5).get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_6).add(ItemRegistry.EFFICIENCY_ADDON_6.get()).addOptional(IFEItems.EFFICIENCY_ADDONS.getAddonItem(6).get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_7).add(ItemRegistry.EFFICIENCY_ADDON_7.get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY_8).add(ItemRegistry.EFFICIENCY_ADDON_8.get());
        tag(TagRegistry.Items.ADDONS_EFFICIENCY)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_1)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_2)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_3)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_4)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_5)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_6)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_7)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY_8);

        tag(TagRegistry.Items.ADDONS_PROCESSING_1).add(ModuleCore.PROCESSING_ADDON_1.get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_2).add(ModuleCore.PROCESSING_ADDON_2.get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_3).add(ItemRegistry.PROCESSING_ADDON_3.get()).addOptional(IFEItems.PROCESSING_ADDONS.getAddonItem(3).get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_4).add(ItemRegistry.PROCESSING_ADDON_4.get()).addOptional(IFEItems.PROCESSING_ADDONS.getAddonItem(4).get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_5).add(ItemRegistry.PROCESSING_ADDON_5.get()).addOptional(IFEItems.PROCESSING_ADDONS.getAddonItem(5).get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_6).add(ItemRegistry.PROCESSING_ADDON_6.get()).addOptional(IFEItems.PROCESSING_ADDONS.getAddonItem(6).get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_7).add(ItemRegistry.PROCESSING_ADDON_7.get());
        tag(TagRegistry.Items.ADDONS_PROCESSING_8).add(ItemRegistry.PROCESSING_ADDON_8.get());
        tag(TagRegistry.Items.ADDONS_PROCESSING)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_1)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_2)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_3)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_4)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_5)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_6)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_7)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING_8);

        tag(TagRegistry.Items.ADDONS_SPEED_1).add(ModuleCore.SPEED_ADDON_1.get());
        tag(TagRegistry.Items.ADDONS_SPEED_2).add(ModuleCore.SPEED_ADDON_2.get());
        tag(TagRegistry.Items.ADDONS_SPEED_3).add(ItemRegistry.SPEED_ADDON_3.get()).addOptional(IFEItems.SPEED_ADDONS.getAddonItem(3).get());
        tag(TagRegistry.Items.ADDONS_SPEED_4).add(ItemRegistry.SPEED_ADDON_4.get()).addOptional(IFEItems.SPEED_ADDONS.getAddonItem(4).get());
        tag(TagRegistry.Items.ADDONS_SPEED_5).add(ItemRegistry.SPEED_ADDON_5.get()).addOptional(IFEItems.SPEED_ADDONS.getAddonItem(5).get());
        tag(TagRegistry.Items.ADDONS_SPEED_6).add(ItemRegistry.SPEED_ADDON_6.get()).addOptional(IFEItems.SPEED_ADDONS.getAddonItem(6).get());
        tag(TagRegistry.Items.ADDONS_SPEED_7).add(ItemRegistry.SPEED_ADDON_7.get());
        tag(TagRegistry.Items.ADDONS_SPEED_8).add(ItemRegistry.SPEED_ADDON_8.get());
        tag(TagRegistry.Items.ADDONS_SPEED)
                .addTag(TagRegistry.Items.ADDONS_SPEED_1)
                .addTag(TagRegistry.Items.ADDONS_SPEED_2)
                .addTag(TagRegistry.Items.ADDONS_SPEED_3)
                .addTag(TagRegistry.Items.ADDONS_SPEED_4)
                .addTag(TagRegistry.Items.ADDONS_SPEED_5)
                .addTag(TagRegistry.Items.ADDONS_SPEED_6)
                .addTag(TagRegistry.Items.ADDONS_SPEED_7)
                .addTag(TagRegistry.Items.ADDONS_SPEED_8);

        tag(TagRegistry.Items.ADDONS)
                .addTag(TagRegistry.Items.ADDONS_EFFICIENCY)
                .addTag(TagRegistry.Items.ADDONS_PROCESSING)
                .addTag(TagRegistry.Items.ADDONS_SPEED);
    }

}
