package com.christofmeg.mifa.common.provider;

import com.buuz135.industrial.module.ModuleCore;
import com.christofmeg.mifa.CommonConstants;
import com.christofmeg.mifa.common.registry.TagRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModFluidTagsProvider extends FluidTagsProvider {

    public ModFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, CommonConstants.MOD_ID);
    }

    @Override
    public @NotNull String getName() {
        return CommonConstants.MOD_NAME + " - Fluid Tags";
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        tag(TagRegistry.Fluids.LATEX).add(ModuleCore.LATEX.getSourceFluid().get());
        tag(TagRegistry.Fluids.MEAT).add(ModuleCore.MEAT.getSourceFluid().get());
        tag(TagRegistry.Fluids.SEWAGE).add(ModuleCore.SEWAGE.getSourceFluid().get());
        tag(TagRegistry.Fluids.EXPERIENCE).add(ModuleCore.ESSENCE.getSourceFluid().get());
        tag(TagRegistry.Fluids.SLUDGE).add(ModuleCore.SLUDGE.getSourceFluid().get());
        tag(TagRegistry.Fluids.PINK_SLIME).add(ModuleCore.PINK_SLIME.getSourceFluid().get());
        tag(TagRegistry.Fluids.BIOFUEL).add(ModuleCore.BIOFUEL.getSourceFluid().get());
        tag(TagRegistry.Fluids.ETHER).add(ModuleCore.ETHER.getSourceFluid().get());
    }

}
