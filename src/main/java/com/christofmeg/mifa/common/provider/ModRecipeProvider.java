package com.christofmeg.mifa.common.provider;

import com.buuz135.industrial.module.ModuleCore;
import com.buuz135.industrial.recipe.DissolutionChamberRecipe;
import com.buuz135.industrial.utils.CraftingUtils;
import com.buuz135.industrial.utils.IndustrialTags;
import com.christofmeg.mifa.CommonConstants;
import com.christofmeg.mifa.common.registry.ItemRegistry;
import com.christofmeg.mifa.common.registry.TagRegistry;
import com.christofmeg.mifa.common.utils.Utils;
import com.hrznstudio.titanium.api.IRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentInitializers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.Util;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
        super(provider, output);
    }

    public static RecipeProvider.Runner runner(final PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries, final ResourceManager existingResources) {
        return new RecipeProvider.Runner(packOutput, registries) {

            @Override
            public @NotNull String getName() {
                return CommonConstants.MOD_ID + " - Recipes";
            }

            @Override
            protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider provider, @NotNull RecipeOutput output) {
                PackLocationInfo location = new PackLocationInfo(CommonConstants.MOD_ID, Component.empty(), PackSource.BUILT_IN, Optional.empty());
                PathPackResources generatedPack = new PathPackResources(location, packOutput.getOutputFolder());
                List<PackResources> packs = Stream.concat(existingResources.listPacks(), Stream.of(generatedPack)).toList();
                MultiPackResourceManager resources = new MultiPackResourceManager(PackType.SERVER_DATA, packs);
                RegistryAccess.Frozen staticRegistries = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
                List<Registry.PendingTags<?>> tags = TagLoader.loadTagsForExistingRegistries(resources, staticRegistries);
                tags.forEach(Registry.PendingTags::apply);
                RegistryAccess.Frozen registryData = RegistryDataLoader.load(resources, staticRegistries.listRegistries().toList(), RegistryDataLoader.WORLDGEN_REGISTRIES, Util.backgroundExecutor(), tags).join();
                HolderLookup.Provider componentsContext = HolderLookup.Provider.create(Stream.concat(staticRegistries.listRegistries(), registryData.listRegistries()));
                BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(componentsContext).forEach(DataComponentInitializers.PendingComponents::apply);
                return new ModRecipeProvider(provider, output);
            }
        };
    }

    @Override
    protected void buildRecipes() {

        DissolutionChamberRecipe.createRecipe(output, "efficiency_addon_2",
                new DissolutionChamberRecipe(List.of(
                        CraftingUtils.ingredient(Tags.Items.DUSTS_REDSTONE),
                        CraftingUtils.ingredient(Tags.Items.DUSTS_REDSTONE),
                        CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                        CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                        CraftingUtils.ingredient(IndustrialTags.Items.GEAR_DIAMOND),
                        CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_1),
                        CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                        CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                ),
                        new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.LATEX), 1000), 200,
                        Optional.of(ModuleCore.EFFICIENCY_ADDON_2.get().getDefaultInstance()),
                        Optional.empty()));


        ((IRecipeProvider) ItemRegistry.EFFICIENCY_ADDON_3.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.EFFICIENCY_ADDON_4.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.EFFICIENCY_ADDON_5.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.EFFICIENCY_ADDON_6.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.EFFICIENCY_ADDON_7.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.EFFICIENCY_ADDON_8.get()).registerRecipe(output);

        DissolutionChamberRecipe.createRecipe(output, "processing_addon_2",
                new DissolutionChamberRecipe(List.of(
                        CraftingUtils.ingredient(Tags.Items.DUSTS_REDSTONE),
                        CraftingUtils.ingredient(Tags.Items.DUSTS_REDSTONE),
                        CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                        CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                        CraftingUtils.ingredient(IndustrialTags.Items.GEAR_DIAMOND),
                        CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_1),
                        CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                        CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                ),
                        new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.LATEX), 1000), 200,
                        Optional.of(ModuleCore.PROCESSING_ADDON_2.get().getDefaultInstance()), Optional.empty()));
        ((IRecipeProvider) ItemRegistry.PROCESSING_ADDON_3.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.PROCESSING_ADDON_4.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.PROCESSING_ADDON_5.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.PROCESSING_ADDON_6.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.PROCESSING_ADDON_7.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.PROCESSING_ADDON_8.get()).registerRecipe(output);

        DissolutionChamberRecipe.createRecipe(output, "speed_addon_2",
                new DissolutionChamberRecipe(List.of(
                        CraftingUtils.ingredient(Tags.Items.DUSTS_REDSTONE),
                        CraftingUtils.ingredient(Tags.Items.DUSTS_REDSTONE),
                        CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                        CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                        CraftingUtils.ingredient(IndustrialTags.Items.GEAR_DIAMOND),
                        CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_1),
                        Ingredient.of(Items.SUGAR),
                        Ingredient.of(Items.SUGAR)
                ),
                        new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.LATEX), 1000), 200,
                        Optional.of(ModuleCore.SPEED_ADDON_2.get().getDefaultInstance()), Optional.empty()));
        ((IRecipeProvider) ItemRegistry.SPEED_ADDON_3.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.SPEED_ADDON_4.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.SPEED_ADDON_5.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.SPEED_ADDON_6.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.SPEED_ADDON_7.get()).registerRecipe(output);
        ((IRecipeProvider) ItemRegistry.SPEED_ADDON_8.get()).registerRecipe(output);

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        CraftingUtils.ingredient(IndustrialTags.Items.GEAR_DIAMOND),
                        CraftingUtils.ingredient(Tags.Items.INGOTS_NETHERITE),
                        RecipeCategory.MISC,
                        ItemRegistry.NETHERITE_GEAR.get())
                .unlocks("has_netherite_ingot",has(Tags.Items.INGOTS_NETHERITE))
                .save(output, getItemName(ItemRegistry.NETHERITE_GEAR.get()) + "_smithing");

    }

}
