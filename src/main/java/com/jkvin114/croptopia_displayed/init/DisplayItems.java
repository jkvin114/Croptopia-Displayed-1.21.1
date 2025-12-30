package com.jkvin114.croptopia_displayed.init;

import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;
import com.jkvin114.croptopia_displayed.item.FoodBlockItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

public class DisplayItems {
    public static List<DeferredHolder<Item, Item>> items = new ArrayList<>() ;

    public static final DeferredRegister<Item> REGISTRY= DeferredRegister.create(Registries.ITEM, CroptopiaDisplayed.MODID);;
    public static final DeferredHolder<Item, Item> PLATE = plateblock(DisplayBlocks.PLATE);;

    public static final DeferredHolder<Item,Item> SMALL_PLATE =  plateblock(DisplayBlocks.SMALL_PLATE);

   // public static final DeferredHolder<Item,Item> BEETROOT_STEW = block(DisplayBlocks.BEETROOT_STEW);
    
    private static DeferredHolder<Item, Item> plateblock(DeferredHolder<Block, Block> block) {
        DeferredHolder<Item, Item> item = REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
        items.add(item);
        return  item;

    }

    private static DeferredHolder<Item, Item> blockNoCreativeTab(DeferredHolder<Block, Block> block) {
        DeferredHolder<Item, Item> item = REGISTRY.register(block.getId().getPath(), () -> new FoodBlockItem(block.get(), new Item.Properties()));

        return  item;

    }
    private static DeferredHolder<Item, Item> block(DeferredHolder<Block, Block> block) {
        DeferredHolder<Item, Item> item = REGISTRY.register(block.getId().getPath(), () -> new FoodBlockItem(block.get(), new Item.Properties()));
        items.add(item);
        return  item;

    }
    private static DeferredHolder<Item, Item> drinkblock(DeferredHolder<Block, Block> block) {
        DeferredHolder<Item, Item> item = REGISTRY.register(block.getId().getPath(), () -> new FoodBlockItem(block.get(), new Item.Properties(),true));
        items.add(item);
        return  item;

    }
    public static Iterable<Item> GetAll(){
        return items.stream().map(DeferredHolder::get).toList();
    }


}
