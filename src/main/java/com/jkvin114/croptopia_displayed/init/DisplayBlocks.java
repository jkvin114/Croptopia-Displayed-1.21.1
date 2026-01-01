package com.jkvin114.croptopia_displayed.init;

import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;
import com.jkvin114.croptopia_displayed.block.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DisplayBlocks {
    public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(CroptopiaDisplayed.MODID);

    public static final DeferredBlock<Block> PLATE = REGISTRY.register("food_plate",
            ()-> new EmptyPlateBlock(
            BlockBehaviour.Properties.of().noTerrainParticles().instabreak().pushReaction(PushReaction.DESTROY).mapColor(MapColor.COLOR_BROWN)
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SMALL_PLATE = REGISTRY.register("small_food_plate",
            ()-> new EmptySmallPlateBlock(
                    BlockBehaviour.Properties.of().noTerrainParticles().instabreak().pushReaction(PushReaction.DESTROY).mapColor(MapColor.COLOR_BROWN)
                            .sound(SoundType.WOOD)));

  //  public static final DeferredBlock<Block> GLOW_BERRY_CUSTARD = createDrinkFoodBlock("glow_berry_custard");
  public static final DeferredBlock<Block> APPLE_JUICE = createDrinkFoodBlock("apple_juice");
    public static final DeferredBlock<Block> CRANBERRY_JUICE = createDrinkFoodBlock("cranberry_juice");
    public static final DeferredBlock<Block> SOY_MILK = createDrinkFoodBlock("soy_milk");
    public static final DeferredBlock<Block> BLUEBERRY_JAM = createDrinkFoodBlock("blueberry_jam");
    public static final DeferredBlock<Block> CHERRY_JAM = createDrinkFoodBlock("cherry_jam");
    public static final DeferredBlock<Block> ELDERBERRY_JAM = createDrinkFoodBlock("elderberry_jam");
    public static final DeferredBlock<Block> PEACH_JAM = createDrinkFoodBlock("peach_jam");
    public static final DeferredBlock<Block> GRAPE_JUICE = createDrinkFoodBlock("grape_juice");
    public static final DeferredBlock<Block> MELON_JUICE = createDrinkFoodBlock("melon_juice");
    public static final DeferredBlock<Block> ORANGE_JUICE = createDrinkFoodBlock("orange_juice");
    public static final DeferredBlock<Block> PINEAPPLE_JUICE = createDrinkFoodBlock("pineapple_juice");
    public static final DeferredBlock<Block> SAGUARO_JUICE = createDrinkFoodBlock("saguaro_juice");
    public static final DeferredBlock<Block> TOMATO_JUICE = createDrinkFoodBlock("tomato_juice");
    public static final DeferredBlock<Block> LEMONADE = createDrinkFoodBlock("lemonade");
    public static final DeferredBlock<Block> LIMEADE = createDrinkFoodBlock("limeade");
    public static final DeferredBlock<Block> CHICKEN_AND_NOODLES = createFoodBlock("chicken_and_noodles");
    public static final DeferredBlock<Block> TRIFLE = createFoodBlock("trifle");
    public static final DeferredBlock<Block> CARNITAS = createFoodBlock("carnitas");
    public static final DeferredBlock<Block> ETON_MESS = createFoodBlock("eton_mess");
    public static final DeferredBlock<Block> SALSA = createFoodBlock("salsa");
    public static final DeferredBlock<Block> APRICOT_JAM = createDrinkFoodBlock("apricot_jam");
    public static final DeferredBlock<Block> BLACKBERRY_JAM = createDrinkFoodBlock("blackberry_jam");
    public static final DeferredBlock<Block> STRAWBERRY_JAM = createDrinkFoodBlock("strawberry_jam");
    public static final DeferredBlock<Block> BANANA_SMOOTHIE = createDrinkFoodBlock("banana_smoothie");
    public static final DeferredBlock<Block> BEER = createDrinkFoodBlock("beer");
    public static final DeferredBlock<Block> FRUIT_SMOOTHIE = createDrinkFoodBlock("fruit_smoothie");
    public static final DeferredBlock<Block> PUMPKIN_SPICE_LATTE = createDrinkFoodBlock("pumpkin_spice_latte");
    public static final DeferredBlock<Block> KALE_SMOOTHIE = createDrinkFoodBlock("kale_smoothie");
    public static final DeferredBlock<Block> HORCHATA = createDrinkFoodBlock("horchata");
    public static final DeferredBlock<Block> STRAWBERRY_SMOOTHIE = createDrinkFoodBlock("strawberry_smoothie");
    public static final DeferredBlock<Block> RASPBERRY_JAM = createDrinkFoodBlock("raspberry_jam");
    public static final DeferredBlock<Block> GRAPE_JAM = createDrinkFoodBlock("grape_jam");
    public static final DeferredBlock<Block> MANGO_ICE_CREAM = createFoodBlock("mango_ice_cream");
    public static final DeferredBlock<Block> RUM_RAISIN_ICE_CREAM = createFoodBlock("rum_raisin_ice_cream");
    public static final DeferredBlock<Block> STRAWBERRY_ICE_CREAM = createFoodBlock("strawberry_ice_cream");
    public static final DeferredBlock<Block> BEEF_STEW = createFoodBlock("beef_stew");
    public static final DeferredBlock<Block> ARTICHOKE_DIP = createFoodBlock("artichoke_dip");
    public static final DeferredBlock<Block> CHICKEN_AND_DUMPLINGS = createFoodBlock("chicken_and_dumplings");
    public static final DeferredBlock<Block> CHICKEN_AND_RICE = createFoodBlock("chicken_and_rice");
    public static final DeferredBlock<Block> TOFU_AND_DUMPLINGS = createFoodBlock("tofu_and_dumplings");
    public static final DeferredBlock<Block> PORK_AND_BEANS = createFoodBlock("pork_and_beans");
    public static final DeferredBlock<Block> COFFEE = createHotDrinkFoodBlock("coffee");
    public static final DeferredBlock<Block> MEAD = createDrinkFoodBlock("mead");
    public static final DeferredBlock<Block> RUM = createDrinkFoodBlock("rum");
    public static final DeferredBlock<Block> WINE = createDrinkFoodBlock("wine");
    public static final DeferredBlock<Block> CAESAR_SALAD = createFoodBlock("caesar_salad");
    public static final DeferredBlock<Block> POTATO_SOUP = createFoodBlock("potato_soup");
    public static final DeferredBlock<Block> REFRIED_BEANS = createFoodBlock("refried_beans");
    public static final DeferredBlock<Block> CHOCOLATE_ICE_CREAM = createFoodBlock("chocolate_ice_cream");
    public static final DeferredBlock<Block> BUTTERED_GREEN_BEANS = createFoodBlock("buttered_green_beans");
    public static final DeferredBlock<Block> FRUIT_SALAD = createFoodBlock("fruit_salad");
    public static final DeferredBlock<Block> GOULASH = createFoodBlock("goulash");
    public static final DeferredBlock<Block> ONION_RINGS = createFoodBlock("onion_rings");
    public static final DeferredBlock<Block> PEANUT_BUTTER = createFoodBlock("peanut_butter");
    public static final DeferredBlock<Block> VANILLA_ICE_CREAM = createFoodBlock("vanilla_ice_cream");
    public static final DeferredBlock<Block> SPAGHETTI_SQUASH = createFoodBlock("spaghetti_squash");
    public static final DeferredBlock<Block> YAM_JAM = createFoodBlock("yam_jam");
    public static final DeferredBlock<Block> YOGHURT = createFoodBlock("yoghurt");
    public static final DeferredBlock<Block> KIWI_SORBET = createFoodBlock("kiwi_sorbet");
    public static final DeferredBlock<Block> LEEK_SOUP = createFoodBlock("leek_soup");
    public static final DeferredBlock<Block> CHOCOLATE_MILKSHAKE = createDrinkFoodBlock("chocolate_milkshake");
    public static final DeferredBlock<Block> TEA = createHotDrinkFoodBlock("tea");
    public static final DeferredBlock<Block> BORSCHT = createFoodBlock("borscht");
    public static final DeferredBlock<Block> CASHEW_CHICKEN = createFoodBlock("cashew_chicken");
    public static final DeferredBlock<Block> PECAN_ICE_CREAM = createFoodBlock("pecan_ice_cream");
    public static final DeferredBlock<Block> PUMPKIN_SOUP = createFoodBlock("pumpkin_soup");
    public static final DeferredBlock<Block> AJVAR = createFoodBlock("ajvar");
    public static final DeferredBlock<Block> NETHER_WART_STEW = createFoodBlock("nether_wart_stew");
    public static final DeferredBlock<Block> RATATOUILLE = createFoodBlock("ratatouille");
    public static final DeferredBlock<Block> STEAMED_BROCCOLI = createFoodBlock("steamed_broccoli");
    public static final DeferredBlock<Block> BAKED_BEANS = createFoodBlock("baked_beans");
    public static final DeferredBlock<Block> OATMEAL = createFoodBlock("oatmeal");
    public static final DeferredBlock<Block> POPCORN = createFoodBlock("popcorn");
    public static final DeferredBlock<Block> SAUCY_CHIPS = createFoodBlock("saucy_chips");
    public static final DeferredBlock<Block> STEAMED_RICE = createFoodBlock("steamed_rice");
    public static final DeferredBlock<Block> CUCUMBER_SALAD = createFoodBlock("cucumber_salad");
    public static final DeferredBlock<Block> LEAFY_SALAD = createFoodBlock("leafy_salad");
    public static final DeferredBlock<Block> VEGGIE_SALAD = createFoodBlock("veggie_salad");
    public static final DeferredBlock<Block> BEETROOT_SALAD = createFoodBlock("beetroot_salad");
    public static final DeferredBlock<Block> STEAMED_GREEN_BEANS = createFoodBlock("steamed_green_beans");
    public static final DeferredBlock<Block> CREMA = createFoodBlock("crema");

    public static Block[] getAll() {
        return new Block[]{
                APPLE_JUICE.get(),CRANBERRY_JUICE.get(),SOY_MILK.get(),BLUEBERRY_JAM.get(),CHERRY_JAM.get(),ELDERBERRY_JAM.get(),
                PEACH_JAM.get(),GRAPE_JUICE.get(),MELON_JUICE.get(),ORANGE_JUICE.get(),PINEAPPLE_JUICE.get(),SAGUARO_JUICE.get(),
                TOMATO_JUICE.get(),LEMONADE.get(),LIMEADE.get(),CHICKEN_AND_NOODLES.get(),TRIFLE.get(),CARNITAS.get(),ETON_MESS.get()
                ,SALSA.get(),APRICOT_JAM.get(),BLACKBERRY_JAM.get(),STRAWBERRY_JAM.get(),BANANA_SMOOTHIE.get(),BEER.get(),FRUIT_SMOOTHIE.get()
                ,PUMPKIN_SPICE_LATTE.get(),KALE_SMOOTHIE.get(),HORCHATA.get(),STRAWBERRY_SMOOTHIE.get(),RASPBERRY_JAM.get(),GRAPE_JAM.get(),
                MANGO_ICE_CREAM.get(),RUM_RAISIN_ICE_CREAM.get(),STRAWBERRY_ICE_CREAM.get(),BEEF_STEW.get(),ARTICHOKE_DIP.get(),CHICKEN_AND_DUMPLINGS.get()
                ,CHICKEN_AND_RICE.get(),TOFU_AND_DUMPLINGS.get(),PORK_AND_BEANS.get(),COFFEE.get(),MEAD.get(),RUM.get(),WINE.get(),CAESAR_SALAD.get(),POTATO_SOUP.get()
                ,REFRIED_BEANS.get(),CHOCOLATE_ICE_CREAM.get(),BUTTERED_GREEN_BEANS.get(),FRUIT_SALAD.get(),GOULASH.get(),ONION_RINGS.get(),
                PEANUT_BUTTER.get(),VANILLA_ICE_CREAM.get(),SPAGHETTI_SQUASH.get(),YAM_JAM.get(),YOGHURT.get(),KIWI_SORBET.get(),LEEK_SOUP.get(),
                CHOCOLATE_MILKSHAKE.get(),TEA.get(),BORSCHT.get(),CASHEW_CHICKEN.get(),PECAN_ICE_CREAM.get(),PUMPKIN_SOUP.get(),AJVAR.get(),
                NETHER_WART_STEW.get(),RATATOUILLE.get(),STEAMED_BROCCOLI.get(),BAKED_BEANS.get(),OATMEAL.get(),POPCORN.get(),SAUCY_CHIPS.get(),
                STEAMED_RICE.get(),CUCUMBER_SALAD.get(),LEAFY_SALAD.get(),VEGGIE_SALAD.get(),BEETROOT_SALAD.get(),STEAMED_GREEN_BEANS.get(),CREMA.get()
        };
    }
    private  static BlockBehaviour.Properties baseProps(){
      return   BlockBehaviour.Properties.of().noOcclusion().noTerrainParticles().instabreak().pushReaction(PushReaction.DESTROY).mapColor(MapColor.NONE);
    }
    private static DeferredBlock<Block> createHotDrinkFoodBlock(String name){
        return  REGISTRY.register(name,
                ()->new HotDrinkBlock(baseProps()
                        .sound(SoundType.GLASS)));
    }
    private static DeferredBlock<Block> createDrinkFoodBlock(String name){
        return  REGISTRY.register(name,
                ()->new DrinkBlock(baseProps()
                        .sound(SoundType.GLASS)));
    }
    private static DeferredBlock<Block> createWideFoodBlock(String name){
        return  REGISTRY.register(name,
                ()->new WideFoodBlock(baseProps()
                        .sound(SoundType.WOOD)));
    }
    private static DeferredBlock<Block> createFoodBlock(String name){
        return  REGISTRY.register(name,
                ()->new FoodBlock(baseProps()
                        .sound(SoundType.WOOD)));
    }
}
