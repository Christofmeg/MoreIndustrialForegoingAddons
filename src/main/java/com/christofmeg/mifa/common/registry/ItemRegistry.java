package com.christofmeg.mifa.common.registry;

import com.buuz135.industrial.item.RecipelessCustomItem;
import com.buuz135.industrial.module.IModule;
import com.buuz135.industrial.recipe.DissolutionChamberRecipe;
import com.buuz135.industrial.utils.CraftingUtils;
import com.christofmeg.mifa.CommonConstants;
import com.christofmeg.mifa.common.item.ModEfficiencyAddonItem;
import com.christofmeg.mifa.common.item.ModProcessingAddonItem;
import com.christofmeg.mifa.common.item.ModSpeedAddonItem;
import com.christofmeg.mifa.common.utils.Utils;
import com.hrznstudio.titanium.module.DeferredRegistryHelper;
import com.hrznstudio.titanium.tab.TitaniumTab;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public class ItemRegistry implements IModule {

    public static TitaniumTab TAB_ADDONS = new TitaniumTab(Identifier.fromNamespaceAndPath(CommonConstants.MOD_ID, "addons"));

    public static DeferredHolder<Item, @NotNull Item> EFFICIENCY_ADDON_3;
    public static DeferredHolder<Item, @NotNull Item> EFFICIENCY_ADDON_4;
    public static DeferredHolder<Item, @NotNull Item> EFFICIENCY_ADDON_5;
    public static DeferredHolder<Item, @NotNull Item> EFFICIENCY_ADDON_6;
    public static DeferredHolder<Item, @NotNull Item> EFFICIENCY_ADDON_7;
    public static DeferredHolder<Item, @NotNull Item> EFFICIENCY_ADDON_8;

    public static DeferredHolder<Item, @NotNull Item> PROCESSING_ADDON_3;
    public static DeferredHolder<Item, @NotNull Item> PROCESSING_ADDON_4;
    public static DeferredHolder<Item, @NotNull Item> PROCESSING_ADDON_5;
    public static DeferredHolder<Item, @NotNull Item> PROCESSING_ADDON_6;
    public static DeferredHolder<Item, @NotNull Item> PROCESSING_ADDON_7;
    public static DeferredHolder<Item, @NotNull Item> PROCESSING_ADDON_8;

    public static DeferredHolder<Item, @NotNull Item> SPEED_ADDON_3;
    public static DeferredHolder<Item, @NotNull Item> SPEED_ADDON_4;
    public static DeferredHolder<Item, @NotNull Item> SPEED_ADDON_5;
    public static DeferredHolder<Item, @NotNull Item> SPEED_ADDON_6;
    public static DeferredHolder<Item, @NotNull Item> SPEED_ADDON_7;
    public static DeferredHolder<Item, @NotNull Item> SPEED_ADDON_8;

    public static DeferredHolder<Item, @NotNull Item> NETHERITE_GEAR;

    @Override
    public void generateFeatures(DeferredRegistryHelper helper) {

        EFFICIENCY_ADDON_3 = helper.registerGeneric(Registries.ITEM, "efficiency_addon_3", () -> new ModEfficiencyAddonItem(3, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "efficiency_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                CraftingUtils.ingredient(Tags.Items.ORES_NETHERITE_SCRAP),
                                Ingredient.of(Items.NETHERITE_SCRAP),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_2),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.PINK_SLIME), 3000), 600,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        EFFICIENCY_ADDON_4 = helper.registerGeneric(Registries.ITEM, "efficiency_addon_4", () -> new ModEfficiencyAddonItem(4, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "efficiency_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.SCULK),
                                Ingredient.of(Items.ECHO_SHARD),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_3),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.EXPERIENCE), 4000), 800,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        EFFICIENCY_ADDON_5 = helper.registerGeneric(Registries.ITEM, "efficiency_addon_5", () -> new ModEfficiencyAddonItem(5, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "efficiency_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                CraftingUtils.ingredient(Tags.Items.OBSIDIANS_CRYING),
                                Ingredient.of(Items.TOTEM_OF_UNDYING),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_4),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.SLUDGE), 5000), 1000,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        EFFICIENCY_ADDON_6 = helper.registerGeneric(Registries.ITEM, "efficiency_addon_6", () -> new ModEfficiencyAddonItem(6, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "efficiency_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.AMETHYST_BLOCK),
                                Ingredient.of(Items.SHULKER_SHELL),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_5),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.BIOFUEL), 6000), 1200,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        EFFICIENCY_ADDON_7 = helper.registerGeneric(Registries.ITEM, "efficiency_addon_7", () -> new ModEfficiencyAddonItem(7, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "efficiency_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.BEACON),
                                CraftingUtils.ingredient(Tags.Items.NETHER_STARS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_6),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.ETHER), 7000), 1400,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        EFFICIENCY_ADDON_8 = helper.registerGeneric(Registries.ITEM, "efficiency_addon_8", () -> new ModEfficiencyAddonItem(8, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "efficiency_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.DRAGON_HEAD),
                                Ingredient.of(Items.DRAGON_BREATH),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_EFFICIENCY_7),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE),
                                CraftingUtils.ingredient(Tags.Items.RODS_BLAZE)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.ETHER), 8000), 1600,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });

        PROCESSING_ADDON_3 = helper.registerGeneric(Registries.ITEM, "processing_addon_3", () -> new ModProcessingAddonItem(3, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "processing_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                CraftingUtils.ingredient(Tags.Items.ORES_NETHERITE_SCRAP),
                                Ingredient.of(Items.NETHERITE_SCRAP),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_2),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.PINK_SLIME), 3000), 600,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        PROCESSING_ADDON_4 = helper.registerGeneric(Registries.ITEM, "processing_addon_4", () -> new ModProcessingAddonItem(4, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "processing_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.SCULK),
                                Ingredient.of(Items.ECHO_SHARD),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_3),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.EXPERIENCE), 4000), 800,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        PROCESSING_ADDON_5 = helper.registerGeneric(Registries.ITEM, "processing_addon_5", () -> new ModProcessingAddonItem(5, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "processing_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                CraftingUtils.ingredient(Tags.Items.OBSIDIANS_CRYING),
                                Ingredient.of(Items.TOTEM_OF_UNDYING),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_4),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.SLUDGE), 5000), 1000,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        PROCESSING_ADDON_6 = helper.registerGeneric(Registries.ITEM, "processing_addon_6", () -> new ModProcessingAddonItem(6, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "processing_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.AMETHYST_BLOCK),
                                Ingredient.of(Items.SHULKER_SHELL),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_5),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.BIOFUEL), 6000), 1200,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        PROCESSING_ADDON_7 = helper.registerGeneric(Registries.ITEM, "processing_addon_7", () -> new ModProcessingAddonItem(7, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "processing_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.BEACON),
                                CraftingUtils.ingredient(Tags.Items.NETHER_STARS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_6),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.ETHER), 7000), 1400,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        PROCESSING_ADDON_8 = helper.registerGeneric(Registries.ITEM, "processing_addon_8", () -> new ModProcessingAddonItem(8, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "processing_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.DRAGON_HEAD),
                                Ingredient.of(Items.DRAGON_BREATH),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_PROCESSING_7),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_FURNACES),
                                CraftingUtils.ingredient(Tags.Items.PLAYER_WORKSTATIONS_CRAFTING_TABLES)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.ETHER), 8000), 1600,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });

        SPEED_ADDON_3 = helper.registerGeneric(Registries.ITEM, "speed_addon_3", () -> new ModSpeedAddonItem(3, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "speed_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                CraftingUtils.ingredient(Tags.Items.ORES_NETHERITE_SCRAP),
                                Ingredient.of(Items.NETHERITE_SCRAP),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_2),
                                Ingredient.of(Items.SUGAR),
                                Ingredient.of(Items.SUGAR)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.PINK_SLIME), 3000), 600,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        SPEED_ADDON_4 = helper.registerGeneric(Registries.ITEM, "speed_addon_4", () -> new ModSpeedAddonItem(4, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "speed_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.SCULK),
                                Ingredient.of(Items.ECHO_SHARD),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_3),
                                Ingredient.of(Items.SUGAR),
                                Ingredient.of(Items.SUGAR)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.EXPERIENCE), 4000), 800,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        SPEED_ADDON_5 = helper.registerGeneric(Registries.ITEM, "speed_addon_5", () -> new ModSpeedAddonItem(5, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "speed_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                CraftingUtils.ingredient(Tags.Items.OBSIDIANS_CRYING),
                                Ingredient.of(Items.TOTEM_OF_UNDYING),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_4),
                                Ingredient.of(Items.SUGAR),
                                Ingredient.of(Items.SUGAR)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.SLUDGE), 5000), 1000,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        SPEED_ADDON_6 = helper.registerGeneric(Registries.ITEM, "speed_addon_6", () -> new ModSpeedAddonItem(6, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "speed_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.AMETHYST_BLOCK),
                                Ingredient.of(Items.SHULKER_SHELL),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_5),
                                Ingredient.of(Items.SUGAR),
                                Ingredient.of(Items.SUGAR)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.BIOFUEL), 6000), 1200,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        SPEED_ADDON_7 = helper.registerGeneric(Registries.ITEM, "speed_addon_7", () -> new ModSpeedAddonItem(7, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "speed_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.BEACON),
                                CraftingUtils.ingredient(Tags.Items.NETHER_STARS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_6),
                                Ingredient.of(Items.SUGAR),
                                Ingredient.of(Items.SUGAR)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.ETHER), 7000), 1400,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        SPEED_ADDON_8 = helper.registerGeneric(Registries.ITEM, "speed_addon_8", () -> new ModSpeedAddonItem(8, TAB_ADDONS) {
            @Override
            public void registerRecipe(RecipeOutput consumer) {
                DissolutionChamberRecipe.createRecipe(consumer, "speed_addon_" + this.tier,
                        new DissolutionChamberRecipe(List.of(
                                Ingredient.of(Items.DRAGON_HEAD),
                                Ingredient.of(Items.DRAGON_BREATH),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(Tags.Items.GLASS_PANES_COLORLESS),
                                CraftingUtils.ingredient(TagRegistry.Items.GEARS_NETHERITE),
                                CraftingUtils.ingredient(TagRegistry.Items.ADDONS_SPEED_7),
                                Ingredient.of(Items.SUGAR),
                                Ingredient.of(Items.SUGAR)
                        ),
                                new SizedFluidIngredient(Utils.fluidIngredient(TagRegistry.Fluids.ETHER), 8000), 1600,
                                Optional.of(this.getDefaultInstance()), Optional.empty()));
            }
        });
        
        NETHERITE_GEAR = helper.registerGeneric(Registries.ITEM, "netherite_gear", () -> new RecipelessCustomItem("netherite_gear", TAB_ADDONS));
    }
}