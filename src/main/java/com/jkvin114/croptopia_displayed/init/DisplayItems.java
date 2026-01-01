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

    public static final DeferredHolder<Item,Item> APPLE_JUICE = drinkblock(DisplayBlocks.APPLE_JUICE);
    public static final DeferredHolder<Item,Item> CRANBERRY_JUICE = drinkblock(DisplayBlocks.CRANBERRY_JUICE);
    public static final DeferredHolder<Item,Item> SOY_MILK = drinkblock(DisplayBlocks.SOY_MILK);
    public static final DeferredHolder<Item,Item> BLUEBERRY_JAM = drinkblock(DisplayBlocks.BLUEBERRY_JAM);
    public static final DeferredHolder<Item,Item> CHERRY_JAM = drinkblock(DisplayBlocks.CHERRY_JAM);
    public static final DeferredHolder<Item,Item> ELDERBERRY_JAM = drinkblock(DisplayBlocks.ELDERBERRY_JAM);
    public static final DeferredHolder<Item,Item> PEACH_JAM = drinkblock(DisplayBlocks.PEACH_JAM);
    public static final DeferredHolder<Item,Item> GRAPE_JUICE = drinkblock(DisplayBlocks.GRAPE_JUICE);
    public static final DeferredHolder<Item,Item> MELON_JUICE = drinkblock(DisplayBlocks.MELON_JUICE);
    public static final DeferredHolder<Item,Item> ORANGE_JUICE = drinkblock(DisplayBlocks.ORANGE_JUICE);
    public static final DeferredHolder<Item,Item> PINEAPPLE_JUICE = drinkblock(DisplayBlocks.PINEAPPLE_JUICE);
    public static final DeferredHolder<Item,Item> SAGUARO_JUICE = drinkblock(DisplayBlocks.SAGUARO_JUICE);
    public static final DeferredHolder<Item,Item> TOMATO_JUICE = drinkblock(DisplayBlocks.TOMATO_JUICE);
    public static final DeferredHolder<Item,Item> LEMONADE = drinkblock(DisplayBlocks.LEMONADE);
    public static final DeferredHolder<Item,Item> LIMEADE = drinkblock(DisplayBlocks.LIMEADE);
    public static final DeferredHolder<Item,Item> CHICKEN_AND_NOODLES = block(DisplayBlocks.CHICKEN_AND_NOODLES);
    public static final DeferredHolder<Item,Item> TRIFLE = block(DisplayBlocks.TRIFLE);
    public static final DeferredHolder<Item,Item> CARNITAS = block(DisplayBlocks.CARNITAS);
    public static final DeferredHolder<Item,Item> ETON_MESS = block(DisplayBlocks.ETON_MESS);
    public static final DeferredHolder<Item,Item> SALSA = block(DisplayBlocks.SALSA);
    public static final DeferredHolder<Item,Item> APRICOT_JAM = drinkblock(DisplayBlocks.APRICOT_JAM);
    public static final DeferredHolder<Item,Item> BLACKBERRY_JAM = drinkblock(DisplayBlocks.BLACKBERRY_JAM);
    public static final DeferredHolder<Item,Item> STRAWBERRY_JAM = drinkblock(DisplayBlocks.STRAWBERRY_JAM);
    public static final DeferredHolder<Item,Item> BANANA_SMOOTHIE = drinkblock(DisplayBlocks.BANANA_SMOOTHIE);
    public static final DeferredHolder<Item,Item> BEER = drinkblock(DisplayBlocks.BEER);
    public static final DeferredHolder<Item,Item> FRUIT_SMOOTHIE = drinkblock(DisplayBlocks.FRUIT_SMOOTHIE);
    public static final DeferredHolder<Item,Item> PUMPKIN_SPICE_LATTE = drinkblock(DisplayBlocks.PUMPKIN_SPICE_LATTE);
    public static final DeferredHolder<Item,Item> KALE_SMOOTHIE = drinkblock(DisplayBlocks.KALE_SMOOTHIE);
    public static final DeferredHolder<Item,Item> HORCHATA = drinkblock(DisplayBlocks.HORCHATA);
    public static final DeferredHolder<Item,Item> STRAWBERRY_SMOOTHIE = drinkblock(DisplayBlocks.STRAWBERRY_SMOOTHIE);
    public static final DeferredHolder<Item,Item> RASPBERRY_JAM = drinkblock(DisplayBlocks.RASPBERRY_JAM);
    public static final DeferredHolder<Item,Item> GRAPE_JAM = drinkblock(DisplayBlocks.GRAPE_JAM);
    public static final DeferredHolder<Item,Item> MANGO_ICE_CREAM = block(DisplayBlocks.MANGO_ICE_CREAM);
    public static final DeferredHolder<Item,Item> RUM_RAISIN_ICE_CREAM = block(DisplayBlocks.RUM_RAISIN_ICE_CREAM);
    public static final DeferredHolder<Item,Item> STRAWBERRY_ICE_CREAM = block(DisplayBlocks.STRAWBERRY_ICE_CREAM);
    public static final DeferredHolder<Item,Item> BEEF_STEW = block(DisplayBlocks.BEEF_STEW);
    public static final DeferredHolder<Item,Item> ARTICHOKE_DIP = block(DisplayBlocks.ARTICHOKE_DIP);
    public static final DeferredHolder<Item,Item> CHICKEN_AND_DUMPLINGS = block(DisplayBlocks.CHICKEN_AND_DUMPLINGS);
    public static final DeferredHolder<Item,Item> CHICKEN_AND_RICE = block(DisplayBlocks.CHICKEN_AND_RICE);
    public static final DeferredHolder<Item,Item> TOFU_AND_DUMPLINGS = block(DisplayBlocks.TOFU_AND_DUMPLINGS);
    public static final DeferredHolder<Item,Item> PORK_AND_BEANS = block(DisplayBlocks.PORK_AND_BEANS);
    public static final DeferredHolder<Item,Item> COFFEE = drinkblock(DisplayBlocks.COFFEE);
    public static final DeferredHolder<Item,Item> MEAD = block(DisplayBlocks.MEAD);
    public static final DeferredHolder<Item,Item> RUM = drinkblock(DisplayBlocks.RUM);
    public static final DeferredHolder<Item,Item> WINE = drinkblock(DisplayBlocks.WINE);
    public static final DeferredHolder<Item,Item> CAESAR_SALAD = block(DisplayBlocks.CAESAR_SALAD);
    public static final DeferredHolder<Item,Item> POTATO_SOUP = block(DisplayBlocks.POTATO_SOUP);
    public static final DeferredHolder<Item,Item> REFRIED_BEANS = block(DisplayBlocks.REFRIED_BEANS);
    public static final DeferredHolder<Item,Item> CHOCOLATE_ICE_CREAM = block(DisplayBlocks.CHOCOLATE_ICE_CREAM);
    public static final DeferredHolder<Item,Item> BUTTERED_GREEN_BEANS = block(DisplayBlocks.BUTTERED_GREEN_BEANS);
    public static final DeferredHolder<Item,Item> FRUIT_SALAD = block(DisplayBlocks.FRUIT_SALAD);
    public static final DeferredHolder<Item,Item> GOULASH = block(DisplayBlocks.GOULASH);
    public static final DeferredHolder<Item,Item> ONION_RINGS = block(DisplayBlocks.ONION_RINGS);
    public static final DeferredHolder<Item,Item> PEANUT_BUTTER = block(DisplayBlocks.PEANUT_BUTTER);
    public static final DeferredHolder<Item,Item> VANILLA_ICE_CREAM = block(DisplayBlocks.VANILLA_ICE_CREAM);
    public static final DeferredHolder<Item,Item> SPAGHETTI_SQUASH = block(DisplayBlocks.SPAGHETTI_SQUASH);
    public static final DeferredHolder<Item,Item> YAM_JAM = block(DisplayBlocks.YAM_JAM);
    public static final DeferredHolder<Item,Item> YOGHURT = block(DisplayBlocks.YOGHURT);
    public static final DeferredHolder<Item,Item> KIWI_SORBET = block(DisplayBlocks.KIWI_SORBET);
    public static final DeferredHolder<Item,Item> LEEK_SOUP = block(DisplayBlocks.LEEK_SOUP);
    public static final DeferredHolder<Item,Item> CHOCOLATE_MILKSHAKE = drinkblock(DisplayBlocks.CHOCOLATE_MILKSHAKE);
    public static final DeferredHolder<Item,Item> TEA = drinkblock(DisplayBlocks.TEA);
    public static final DeferredHolder<Item,Item> BORSCHT = block(DisplayBlocks.BORSCHT);
    public static final DeferredHolder<Item,Item> CASHEW_CHICKEN = block(DisplayBlocks.CASHEW_CHICKEN);
    public static final DeferredHolder<Item,Item> PECAN_ICE_CREAM = block(DisplayBlocks.PECAN_ICE_CREAM);
    public static final DeferredHolder<Item,Item> PUMPKIN_SOUP = block(DisplayBlocks.PUMPKIN_SOUP);
    public static final DeferredHolder<Item,Item> AJVAR = block(DisplayBlocks.AJVAR);
    public static final DeferredHolder<Item,Item> NETHER_WART_STEW = block(DisplayBlocks.NETHER_WART_STEW);
    public static final DeferredHolder<Item,Item> RATATOUILLE = block(DisplayBlocks.RATATOUILLE);
    public static final DeferredHolder<Item,Item> STEAMED_BROCCOLI = block(DisplayBlocks.STEAMED_BROCCOLI);
    public static final DeferredHolder<Item,Item> BAKED_BEANS = block(DisplayBlocks.BAKED_BEANS);
    public static final DeferredHolder<Item,Item> OATMEAL = block(DisplayBlocks.OATMEAL);
    public static final DeferredHolder<Item,Item> POPCORN = block(DisplayBlocks.POPCORN);
    public static final DeferredHolder<Item,Item> SAUCY_CHIPS = block(DisplayBlocks.SAUCY_CHIPS);
    public static final DeferredHolder<Item,Item> STEAMED_RICE = block(DisplayBlocks.STEAMED_RICE);
    public static final DeferredHolder<Item,Item> CUCUMBER_SALAD = block(DisplayBlocks.CUCUMBER_SALAD);
    public static final DeferredHolder<Item,Item> LEAFY_SALAD = block(DisplayBlocks.LEAFY_SALAD);
    public static final DeferredHolder<Item,Item> VEGGIE_SALAD = block(DisplayBlocks.VEGGIE_SALAD);
    public static final DeferredHolder<Item,Item> BEETROOT_SALAD = block(DisplayBlocks.BEETROOT_SALAD);
    public static final DeferredHolder<Item,Item> STEAMED_GREEN_BEANS = block(DisplayBlocks.STEAMED_GREEN_BEANS);
    public static final DeferredHolder<Item,Item> CREMA = block(DisplayBlocks.CREMA);


    public static final DeferredHolder<Item,Item> PLATED_BANANA_NUT_BREAD = block(PlatedBlocks.PLATED_BANANA_NUT_BREAD);
    public static final DeferredHolder<Item,Item> PLATED_TOFUBURGER = block(PlatedBlocks.PLATED_TOFUBURGER);
    public static final DeferredHolder<Item,Item> PLATED_PINEAPPLE_PEPPERONI_PIZZA = block(PlatedBlocks.PLATED_PINEAPPLE_PEPPERONI_PIZZA);
    public static final DeferredHolder<Item,Item> PLATED_TACO = block(PlatedBlocks.PLATED_TACO);
    public static final DeferredHolder<Item,Item> PLATED_SHEPHERDS_PIE = block(PlatedBlocks.PLATED_SHEPHERDS_PIE);
    public static final DeferredHolder<Item,Item> PLATED_BROWNIES = block(PlatedBlocks.PLATED_BROWNIES);
    public static final DeferredHolder<Item,Item> PLATED_CHEESE_PIZZA = block(PlatedBlocks.PLATED_CHEESE_PIZZA);
    public static final DeferredHolder<Item,Item> PLATED_FISH_AND_CHIPS = block(PlatedBlocks.PLATED_FISH_AND_CHIPS);
    public static final DeferredHolder<Item,Item> PLATED_QUESADILLA = block(PlatedBlocks.PLATED_QUESADILLA);
    public static final DeferredHolder<Item,Item> PLATED_SUPREME_PIZZA = block(PlatedBlocks.PLATED_SUPREME_PIZZA);
    public static final DeferredHolder<Item,Item> PLATED_FAJITAS = block(PlatedBlocks.PLATED_FAJITAS);
    public static final DeferredHolder<Item,Item> PLATED_BLT = block(PlatedBlocks.PLATED_BLT);
    public static final DeferredHolder<Item,Item> PLATED_FIGGY_PUDDING = block(PlatedBlocks.PLATED_FIGGY_PUDDING);
    public static final DeferredHolder<Item,Item> PLATED_CHEESEBURGER = block(PlatedBlocks.PLATED_CHEESEBURGER);
    public static final DeferredHolder<Item,Item> PLATED_HAM_SANDWICH = block(PlatedBlocks.PLATED_HAM_SANDWICH);
    public static final DeferredHolder<Item,Item> PLATED_BEEF_WELLINGTON = block(PlatedBlocks.PLATED_BEEF_WELLINGTON);
    public static final DeferredHolder<Item,Item> PLATED_CORNISH_PASTY = block(PlatedBlocks.PLATED_CORNISH_PASTY);
    public static final DeferredHolder<Item,Item> PLATED_STICKY_TOFFEE_PUDDING = block(PlatedBlocks.PLATED_STICKY_TOFFEE_PUDDING);
    public static final DeferredHolder<Item,Item> PLATED_FRIED_CHICKEN = block(PlatedBlocks.PLATED_FRIED_CHICKEN);
    public static final DeferredHolder<Item,Item> PLATED_FRUIT_CAKE = block(PlatedBlocks.PLATED_FRUIT_CAKE);
    public static final DeferredHolder<Item,Item> PLATED_STUFFED_POBLANOS = block(PlatedBlocks.PLATED_STUFFED_POBLANOS);
    public static final DeferredHolder<Item,Item> PLATED_TAMALES = block(PlatedBlocks.PLATED_TAMALES);
    public static final DeferredHolder<Item,Item> PLATED_LEMON_CHICKEN = block(PlatedBlocks.PLATED_LEMON_CHICKEN);
    public static final DeferredHolder<Item,Item> PLATED_BEEF_STIR_FRY = block(PlatedBlocks.PLATED_BEEF_STIR_FRY);
    public static final DeferredHolder<Item,Item> PLATED_EGG_ROLL = block(PlatedBlocks.PLATED_EGG_ROLL);
    public static final DeferredHolder<Item,Item> PLATED_PIZZA = block(PlatedBlocks.PLATED_PIZZA);
    public static final DeferredHolder<Item,Item> PLATED_SNICKER_DOODLE = block(PlatedBlocks.PLATED_SNICKER_DOODLE);
    public static final DeferredHolder<Item,Item> PLATED_HAMBURGER = block(PlatedBlocks.PLATED_HAMBURGER);
    public static final DeferredHolder<Item,Item> PLATED_ENCHILADA = block(PlatedBlocks.PLATED_ENCHILADA);
    public static final DeferredHolder<Item,Item> PLATED_SCRAMBLED_EGGS = block(PlatedBlocks.PLATED_SCRAMBLED_EGGS);
    public static final DeferredHolder<Item,Item> PLATED_PORK_JERKY = block(PlatedBlocks.PLATED_PORK_JERKY);
    public static final DeferredHolder<Item,Item> PLATED_TUNA_SANDWICH = block(PlatedBlocks.PLATED_TUNA_SANDWICH);
    public static final DeferredHolder<Item,Item> PLATED_ANCHOVY_PIZZA = block(PlatedBlocks.PLATED_ANCHOVY_PIZZA);
    public static final DeferredHolder<Item,Item> PLATED_TOSTADA = block(PlatedBlocks.PLATED_TOSTADA);
    public static final DeferredHolder<Item,Item> PLATED_CRAB_LEGS = block(PlatedBlocks.PLATED_CRAB_LEGS);
    public static final DeferredHolder<Item,Item> PLATED_DEEP_FRIED_SHRIMP = block(PlatedBlocks.PLATED_DEEP_FRIED_SHRIMP);
    public static final DeferredHolder<Item,Item> PLATED_GRILLED_OYSTERS = block(PlatedBlocks.PLATED_GRILLED_OYSTERS);
    public static final DeferredHolder<Item,Item> PLATED_STEAMED_CLAMS = block(PlatedBlocks.PLATED_STEAMED_CLAMS);
    public static final DeferredHolder<Item,Item> PLATED_CHEESE_CAKE = block(PlatedBlocks.PLATED_CHEESE_CAKE);
    public static final DeferredHolder<Item,Item> PLATED_BEEF_JERKY = block(PlatedBlocks.PLATED_BEEF_JERKY);
    public static final DeferredHolder<Item,Item> PLATED_CHURROS = block(PlatedBlocks.PLATED_CHURROS);
    public static final DeferredHolder<Item,Item> PLATED_TOAST_WITH_JAM = block(PlatedBlocks.PLATED_TOAST_WITH_JAM);
    public static final DeferredHolder<Item,Item> PLATED_TOAST_SANDWICH = block(PlatedBlocks.PLATED_TOAST_SANDWICH);
    public static final DeferredHolder<Item,Item> PLATED_NOUGAT = block(PlatedBlocks.PLATED_NOUGAT);
    public static final DeferredHolder<Item,Item> PLATED_PROTEIN_BAR = block(PlatedBlocks.PLATED_PROTEIN_BAR);
    public static final DeferredHolder<Item,Item> PLATED_AJVAR_TOAST = block(PlatedBlocks.PLATED_AJVAR_TOAST);
    public static final DeferredHolder<Item,Item> PLATED_CHILI_RELLENO = block(PlatedBlocks.PLATED_CHILI_RELLENO);
    public static final DeferredHolder<Item,Item> PLATED_ROASTED_ASPARAGUS = block(PlatedBlocks.PLATED_ROASTED_ASPARAGUS);
    public static final DeferredHolder<Item,Item> PLATED_ROASTED_RADISHES = block(PlatedBlocks.PLATED_ROASTED_RADISHES);
    public static final DeferredHolder<Item,Item> PLATED_ROASTED_SQUASH = block(PlatedBlocks.PLATED_ROASTED_SQUASH);
    public static final DeferredHolder<Item,Item> PLATED_ROASTED_TURNIPS = block(PlatedBlocks.PLATED_ROASTED_TURNIPS);
    public static final DeferredHolder<Item,Item> PLATED_STIR_FRY = block(PlatedBlocks.PLATED_STIR_FRY);
    public static final DeferredHolder<Item,Item> PLATED_STUFFED_ARTICHOKE = block(PlatedBlocks.PLATED_STUFFED_ARTICHOKE);
    public static final DeferredHolder<Item,Item> PLATED_BUTTERED_TOAST = block(PlatedBlocks.PLATED_BUTTERED_TOAST);
    public static final DeferredHolder<Item,Item> PLATED_DOUGHNUT = block(PlatedBlocks.PLATED_DOUGHNUT);
    public static final DeferredHolder<Item,Item> PLATED_AVOCADO_TOAST = block(PlatedBlocks.PLATED_AVOCADO_TOAST);
    public static final DeferredHolder<Item,Item> PLATED_TOAST = block(PlatedBlocks.PLATED_TOAST);
    public static final DeferredHolder<Item,Item> PLATED_BURRITO = block(PlatedBlocks.PLATED_BURRITO);
    public static final DeferredHolder<Item,Item> PLATED_STEAMED_CRAB = block(PlatedBlocks.PLATED_STEAMED_CRAB);
    public static final DeferredHolder<Item,Item> PLATED_CHIMICHANGA = block(PlatedBlocks.PLATED_CHIMICHANGA);
    public static final DeferredHolder<Item,Item> PLATED_MASHED_POTATOES = block(PlatedBlocks.PLATED_MASHED_POTATOES);
    public static final DeferredHolder<Item,Item> PLATED_NUTTY_COOKIE = block(PlatedBlocks.PLATED_NUTTY_COOKIE);
    public static final DeferredHolder<Item,Item> PLATED_RAISIN_OATMEAL_COOKIE = block(PlatedBlocks.PLATED_RAISIN_OATMEAL_COOKIE);
    public static final DeferredHolder<Item,Item> PLATED_CHEESY_ASPARAGUS = block(PlatedBlocks.PLATED_CHEESY_ASPARAGUS);
    public static final DeferredHolder<Item,Item> PLATED_CROQUE_MADAME = block(PlatedBlocks.PLATED_CROQUE_MADAME);
    public static final DeferredHolder<Item,Item> PLATED_CROQUE_MONSIEUR = block(PlatedBlocks.PLATED_CROQUE_MONSIEUR);
    public static final DeferredHolder<Item,Item> PLATED_THE_BIG_BREAKFAST = block(PlatedBlocks.PLATED_THE_BIG_BREAKFAST);
    public static final DeferredHolder<Item,Item> PLATED_BAKED_CREPES = block(PlatedBlocks.PLATED_BAKED_CREPES);
    public static final DeferredHolder<Item,Item> PLATED_CINNAMON_ROLL = block(PlatedBlocks.PLATED_CINNAMON_ROLL);
    public static final DeferredHolder<Item,Item> PLATED_DAUPHINE_POTATOES = block(PlatedBlocks.PLATED_DAUPHINE_POTATOES);
    public static final DeferredHolder<Item,Item> PLATED_HASHED_BROWN = block(PlatedBlocks.PLATED_HASHED_BROWN);
    public static final DeferredHolder<Item,Item> PLATED_MACARON = block(PlatedBlocks.PLATED_MACARON);
    public static final DeferredHolder<Item,Item> PLATED_SWEET_CREPES = block(PlatedBlocks.PLATED_SWEET_CREPES);


    public static final DeferredHolder<Item,Item> SMALL_PLATED_TOFU = block(SmallPlatedBlocks.SMALL_PLATED_TOFU);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_APPLE_PIE = block(SmallPlatedBlocks.SMALL_PLATED_APPLE_PIE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CHERRY_PIE = block(SmallPlatedBlocks.SMALL_PLATED_CHERRY_PIE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_SCONES = block(SmallPlatedBlocks.SMALL_PLATED_SCONES);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_BANANA_CREAM_PIE = block(SmallPlatedBlocks.SMALL_PLATED_BANANA_CREAM_PIE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_TREACLE_TART = block(SmallPlatedBlocks.SMALL_PLATED_TREACLE_TART);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_TRES_LECHE_CAKE = block(SmallPlatedBlocks.SMALL_PLATED_TRES_LECHE_CAKE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_EGGPLANT_PARMESAN = block(SmallPlatedBlocks.SMALL_PLATED_EGGPLANT_PARMESAN);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_COOKED_BACON = block(SmallPlatedBlocks.SMALL_PLATED_COOKED_BACON);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_SUSHI = block(SmallPlatedBlocks.SMALL_PLATED_SUSHI);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_LEMON_COCONUT_BAR = block(SmallPlatedBlocks.SMALL_PLATED_LEMON_COCONUT_BAR);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CANDY_CORN = block(SmallPlatedBlocks.SMALL_PLATED_CANDY_CORN);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_FRENCH_FRIES = block(SmallPlatedBlocks.SMALL_PLATED_FRENCH_FRIES);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_SWEET_POTATO_FRIES = block(SmallPlatedBlocks.SMALL_PLATED_SWEET_POTATO_FRIES);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CHEESE = block(SmallPlatedBlocks.SMALL_PLATED_CHEESE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CHOCOLATE = block(SmallPlatedBlocks.SMALL_PLATED_CHOCOLATE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CABBAGE_ROLL = block(SmallPlatedBlocks.SMALL_PLATED_CABBAGE_ROLL);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CANDIED_KUMQUATS = block(SmallPlatedBlocks.SMALL_PLATED_CANDIED_KUMQUATS);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_PECAN_PIE = block(SmallPlatedBlocks.SMALL_PLATED_PECAN_PIE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_PUMPKIN_BARS = block(SmallPlatedBlocks.SMALL_PLATED_PUMPKIN_BARS);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_TRAIL_MIX = block(SmallPlatedBlocks.SMALL_PLATED_TRAIL_MIX);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_BAKED_SWEET_POTATO = block(SmallPlatedBlocks.SMALL_PLATED_BAKED_SWEET_POTATO);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_BAKED_YAM = block(SmallPlatedBlocks.SMALL_PLATED_BAKED_YAM);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_BUTTER = block(SmallPlatedBlocks.SMALL_PLATED_BUTTER);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_COOKED_CALAMARI = block(SmallPlatedBlocks.SMALL_PLATED_COOKED_CALAMARI);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_COOKED_SHRIMP = block(SmallPlatedBlocks.SMALL_PLATED_COOKED_SHRIMP);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_COOKED_TUNA = block(SmallPlatedBlocks.SMALL_PLATED_COOKED_TUNA);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_FRIED_CALAMARI = block(SmallPlatedBlocks.SMALL_PLATED_FRIED_CALAMARI);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_RHUBARB_CRISP = block(SmallPlatedBlocks.SMALL_PLATED_RHUBARB_CRISP);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_ALMOND_BRITTLE = block(SmallPlatedBlocks.SMALL_PLATED_ALMOND_BRITTLE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CANDIED_NUTS = block(SmallPlatedBlocks.SMALL_PLATED_CANDIED_NUTS);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CORN_BREAD = block(SmallPlatedBlocks.SMALL_PLATED_CORN_BREAD);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_MERINGUE = block(SmallPlatedBlocks.SMALL_PLATED_MERINGUE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_COOKED_ANCHOVY = block(SmallPlatedBlocks.SMALL_PLATED_COOKED_ANCHOVY);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_FRIED_FROG_LEGS = block(SmallPlatedBlocks.SMALL_PLATED_FRIED_FROG_LEGS);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_SAUSAGE = block(SmallPlatedBlocks.SMALL_PLATED_SAUSAGE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_SUNNY_SIDE_EGGS = block(SmallPlatedBlocks.SMALL_PLATED_SUNNY_SIDE_EGGS);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_TUNA_ROLL = block(SmallPlatedBlocks.SMALL_PLATED_TUNA_ROLL);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_CINNAMON_ROLL = block(SmallPlatedBlocks.SMALL_PLATED_CINNAMON_ROLL);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_QUICHE = block(SmallPlatedBlocks.SMALL_PLATED_QUICHE);
    public static final DeferredHolder<Item,Item> SMALL_PLATED_RHUBARB_PIE = block(SmallPlatedBlocks.SMALL_PLATED_RHUBARB_PIE);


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
