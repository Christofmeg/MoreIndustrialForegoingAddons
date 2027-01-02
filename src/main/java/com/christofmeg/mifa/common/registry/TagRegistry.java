package com.christofmeg.mifa.common.registry;

import com.hrznstudio.titanium.util.TagUtil;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

public class TagRegistry {

    public static class Items {
        public static final TagKey<Item> GEARS_NETHERITE = TagUtil.getItemTag(Identifier.parse("c:gears/netherite"));
        public static final TagKey<Item> GEARS = TagUtil.getItemTag(Identifier.parse("c:gears"));

        public static final TagKey<Item> ADDONS_EFFICIENCY_1 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/1"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_2 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/2"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_3 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/3"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_4 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/4"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_5 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/5"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_6 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/6"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_7 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/7"));
        public static final TagKey<Item> ADDONS_EFFICIENCY_8 = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency/8"));
        public static final TagKey<Item> ADDONS_EFFICIENCY = TagUtil.getItemTag(Identifier.parse("c:addons/efficiency"));

        public static final TagKey<Item> ADDONS_PROCESSING_1 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/1"));
        public static final TagKey<Item> ADDONS_PROCESSING_2 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/2"));
        public static final TagKey<Item> ADDONS_PROCESSING_3 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/3"));
        public static final TagKey<Item> ADDONS_PROCESSING_4 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/4"));
        public static final TagKey<Item> ADDONS_PROCESSING_5 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/5"));
        public static final TagKey<Item> ADDONS_PROCESSING_6 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/6"));
        public static final TagKey<Item> ADDONS_PROCESSING_7 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/7"));
        public static final TagKey<Item> ADDONS_PROCESSING_8 = TagUtil.getItemTag(Identifier.parse("c:addons/processing/8"));
        public static final TagKey<Item> ADDONS_PROCESSING = TagUtil.getItemTag(Identifier.parse("c:addons/processing"));

        public static final TagKey<Item> ADDONS_SPEED_1 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/1"));
        public static final TagKey<Item> ADDONS_SPEED_2 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/2"));
        public static final TagKey<Item> ADDONS_SPEED_3 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/3"));
        public static final TagKey<Item> ADDONS_SPEED_4 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/4"));
        public static final TagKey<Item> ADDONS_SPEED_5 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/5"));
        public static final TagKey<Item> ADDONS_SPEED_6 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/6"));
        public static final TagKey<Item> ADDONS_SPEED_7 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/7"));
        public static final TagKey<Item> ADDONS_SPEED_8 = TagUtil.getItemTag(Identifier.parse("c:addons/speed/8"));
        public static final TagKey<Item> ADDONS_SPEED = TagUtil.getItemTag(Identifier.parse("c:addons/speed"));

        public static final TagKey<Item> ADDONS = TagUtil.getItemTag(Identifier.parse("c:addons"));
    }

    public static class Fluids {
        public static final TagKey<Fluid> LATEX = TagUtil.getFluidTag(Identifier.parse("c:latex"));
        public static final TagKey<Fluid> MEAT = TagUtil.getFluidTag(Identifier.parse("c:meat"));
        public static final TagKey<Fluid> SEWAGE = TagUtil.getFluidTag(Identifier.parse("c:sewage"));
        public static final TagKey<Fluid> EXPERIENCE = TagUtil.getFluidTag(Identifier.parse("c:experience"));
        public static final TagKey<Fluid> SLUDGE = TagUtil.getFluidTag(Identifier.parse("c:sludge"));
        public static final TagKey<Fluid> PINK_SLIME = TagUtil.getFluidTag(Identifier.parse("c:pink_slime"));
        public static final TagKey<Fluid> BIOFUEL = TagUtil.getFluidTag(Identifier.parse("c:biofuel"));
        public static final TagKey<Fluid> ETHER = TagUtil.getFluidTag(Identifier.parse("c:ether"));
    }

}
