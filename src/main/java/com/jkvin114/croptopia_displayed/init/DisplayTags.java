package com.jkvin114.croptopia_displayed.init;

import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class DisplayTags {
    public static final TagKey<Item> PLATE_DISPLAYABLE = ItemTags.create(ResourceLocation.fromNamespaceAndPath(CroptopiaDisplayed.MODID, "plate_displayable"));
    public static final TagKey<Item> SMALL_PLATE_DISPLAYABLE = ItemTags.create(ResourceLocation.fromNamespaceAndPath(CroptopiaDisplayed.MODID, "small_plate_displayable"));



    public static final TagKey<Item> DISPLAYABLE = ItemTags.create(ResourceLocation.fromNamespaceAndPath(CroptopiaDisplayed.MODID, "displayable"));

    public static final TagKey<Block> FOOD_DISPLAY_PLATES = commonBlockTag("food_display_plate");
    public static final TagKey<Block> SMALL_FOOD_DISPLAY_PLATES = commonBlockTag("small_food_display_plate");

    private static TagKey<Item> commonItemTag(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Block> commonBlockTag(String path) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

}