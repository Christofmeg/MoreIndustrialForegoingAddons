package com.christofmeg.mifa.common.utils;

import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Utils {

    public static FluidIngredient fluidIngredient(TagKey<Fluid> tag) {
        DefaultedRegistry<Fluid> fluids = BuiltInRegistries.FLUID;
        return FluidIngredient.of(fluids.get(tag).orElseGet(() -> HolderSet.emptyNamed(fluids, tag)));
    }

    public static List<Block> getDatagenBlocks() {
        return (List)BuiltInRegistries.BLOCK.stream().filter((block) -> !block.getClass().equals(LiquidBlock.class)).filter((block) -> Optional.ofNullable(BuiltInRegistries.BLOCK.getKey(block)).map(Identifier::getNamespace).filter("industrialforegoing"::equalsIgnoreCase).isPresent()).collect(Collectors.toList());
    }
    
}
