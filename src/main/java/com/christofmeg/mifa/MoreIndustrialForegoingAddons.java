package com.christofmeg.mifa;

import com.christofmeg.mifa.common.registry.ItemRegistry;
import com.hrznstudio.titanium.module.ModuleController;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(CommonConstants.MOD_ID)
public class MoreIndustrialForegoingAddons extends ModuleController {

    public MoreIndustrialForegoingAddons(ModContainer container) {
        super(container);
    }

    @Override
    protected void initModules() {
        new ItemRegistry().generateFeatures(getRegistries());
        this.addCreativeTab("addons", () ->  new ItemStack(ItemRegistry.SPEED_ADDON_3.get()), CommonConstants.MOD_ID + "_addons", ItemRegistry.TAB_ADDONS);
    }

}