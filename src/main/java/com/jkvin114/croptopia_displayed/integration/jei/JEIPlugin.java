package com.jkvin114.croptopia_displayed.integration.jei;

import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;
import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;
import com.jkvin114.croptopia_displayed.init.DisplayItems;
import com.jkvin114.croptopia_displayed.item.FoodBlockItem;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.*;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class JEIPlugin implements IModPlugin{
    private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(CroptopiaDisplayed.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return ID;
    }



    @Override
    public void registerRecipes(IRecipeRegistration registration) {

        List<ItemStack> stacks = new ArrayList<>();
        for (Item item : DisplayItems.GetAll()) {
            if(item instanceof FoodBlockItem)
                stacks.add(new ItemStack(item));
        }
        registration.addIngredientInfo(stacks, VanillaTypes.ITEM_STACK, Component.translatable(CroptopiaDisplayed.MODID + ".jei.info.foodblockitems"));
        registration.addIngredientInfo(new ItemStack(DisplayItems.PLATE), VanillaTypes.ITEM_STACK, Component.translatable(CroptopiaDisplayed.MODID + ".jei.info.food_plate"));
        registration.addIngredientInfo(new ItemStack(DisplayItems.SMALL_PLATE), VanillaTypes.ITEM_STACK, Component.translatable(CroptopiaDisplayed.MODID + ".jei.info.small_food_plate"));
    }
}
