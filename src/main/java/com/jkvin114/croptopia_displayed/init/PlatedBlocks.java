package com.jkvin114.croptopia_displayed.init;

import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;

import com.jkvin114.croptopia_displayed.block.SimplePlatedFoodBlock;
import com.jkvin114.croptopia_displayed.block.StackablePlateFoodBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PlatedBlocks {
    public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(CroptopiaDisplayed.MODID);
    public static final DeferredBlock<Block> PLATED_BANANA_NUT_BREAD = createPlatedBlock("plated_banana_nut_bread");
    public static final DeferredBlock<Block> PLATED_TOFUBURGER = createPlatedBlock("plated_tofuburger");
    public static final DeferredBlock<Block> PLATED_PINEAPPLE_PEPPERONI_PIZZA = createPlatedBlock("plated_pineapple_pepperoni_pizza");
    public static final DeferredBlock<Block> PLATED_TACO = createPlatedBlock("plated_taco");
    public static final DeferredBlock<Block> PLATED_SHEPHERDS_PIE = createPlatedBlock("plated_shepherds_pie");
    public static final DeferredBlock<Block> PLATED_BROWNIES = createStackablePlatedBlock("plated_brownies",4);
    public static final DeferredBlock<Block> PLATED_CHEESE_PIZZA = createPlatedBlock("plated_cheese_pizza");
    public static final DeferredBlock<Block> PLATED_FISH_AND_CHIPS = createPlatedBlock("plated_fish_and_chips");
    public static final DeferredBlock<Block> PLATED_QUESADILLA = createPlatedBlock("plated_quesadilla");
    public static final DeferredBlock<Block> PLATED_SUPREME_PIZZA = createPlatedBlock("plated_supreme_pizza");
    public static final DeferredBlock<Block> PLATED_FAJITAS = createPlatedBlock("plated_fajitas");
    public static final DeferredBlock<Block> PLATED_BLT = createPlatedBlock("plated_blt");
    public static final DeferredBlock<Block> PLATED_FIGGY_PUDDING = createPlatedBlock("plated_figgy_pudding");
    public static final DeferredBlock<Block> PLATED_CHEESEBURGER = createPlatedBlock("plated_cheeseburger");
    public static final DeferredBlock<Block> PLATED_HAM_SANDWICH = createPlatedBlock("plated_ham_sandwich");
    public static final DeferredBlock<Block> PLATED_BEEF_WELLINGTON = createPlatedBlock("plated_beef_wellington");
    public static final DeferredBlock<Block> PLATED_CORNISH_PASTY = createPlatedBlock("plated_cornish_pasty");
    public static final DeferredBlock<Block> PLATED_STICKY_TOFFEE_PUDDING = createPlatedBlock("plated_sticky_toffee_pudding");
    public static final DeferredBlock<Block> PLATED_FRIED_CHICKEN = createPlatedBlock("plated_fried_chicken");
    public static final DeferredBlock<Block> PLATED_FRUIT_CAKE = createStackablePlatedBlock("plated_fruit_cake",4);
    public static final DeferredBlock<Block> PLATED_STUFFED_POBLANOS = createPlatedBlock("plated_stuffed_poblanos");
    public static final DeferredBlock<Block> PLATED_TAMALES = createStackablePlatedBlock("plated_tamales",2);
    public static final DeferredBlock<Block> PLATED_LEMON_CHICKEN = createPlatedBlock("plated_lemon_chicken");
    public static final DeferredBlock<Block> PLATED_BEEF_STIR_FRY = createPlatedBlock("plated_beef_stir_fry");
    public static final DeferredBlock<Block> PLATED_EGG_ROLL = createStackablePlatedBlock("plated_egg_roll",6);
    public static final DeferredBlock<Block> PLATED_PIZZA = createPlatedBlock("plated_pizza");
    public static final DeferredBlock<Block> PLATED_SNICKER_DOODLE = createStackablePlatedBlock("plated_snicker_doodle",5);
    public static final DeferredBlock<Block> PLATED_HAMBURGER = createPlatedBlock("plated_hamburger");
    public static final DeferredBlock<Block> PLATED_ENCHILADA = createPlatedBlock("plated_enchilada");
    public static final DeferredBlock<Block> PLATED_SCRAMBLED_EGGS = createPlatedBlock("plated_scrambled_eggs");
    public static final DeferredBlock<Block> PLATED_PORK_JERKY = createStackablePlatedBlock("plated_pork_jerky",4);
    public static final DeferredBlock<Block> PLATED_TUNA_SANDWICH = createPlatedBlock("plated_tuna_sandwich");
    public static final DeferredBlock<Block> PLATED_ANCHOVY_PIZZA = createPlatedBlock("plated_anchovy_pizza");
    public static final DeferredBlock<Block> PLATED_TOSTADA = createPlatedBlock("plated_tostada");
    public static final DeferredBlock<Block> PLATED_CRAB_LEGS = createStackablePlatedBlock("plated_crab_legs",2);
    public static final DeferredBlock<Block> PLATED_DEEP_FRIED_SHRIMP = createStackablePlatedBlock("plated_deep_fried_shrimp",4);
    public static final DeferredBlock<Block> PLATED_GRILLED_OYSTERS = createStackablePlatedBlock("plated_grilled_oysters",4);
    public static final DeferredBlock<Block> PLATED_STEAMED_CLAMS = createStackablePlatedBlock("plated_steamed_clams",4);
    public static final DeferredBlock<Block> PLATED_CHEESE_CAKE = createPlatedBlock("plated_cheese_cake");
    public static final DeferredBlock<Block> PLATED_BEEF_JERKY = createStackablePlatedBlock("plated_beef_jerky",4);
    public static final DeferredBlock<Block> PLATED_CHURROS = createStackablePlatedBlock("plated_churros",7);
    public static final DeferredBlock<Block> PLATED_TOAST_WITH_JAM = createPlatedBlock("plated_toast_with_jam");
    public static final DeferredBlock<Block> PLATED_TOAST_SANDWICH = createPlatedBlock("plated_toast_sandwich");
    public static final DeferredBlock<Block> PLATED_NOUGAT = createStackablePlatedBlock("plated_nougat",3);
    public static final DeferredBlock<Block> PLATED_PROTEIN_BAR = createStackablePlatedBlock("plated_protein_bar",3);
    public static final DeferredBlock<Block> PLATED_AJVAR_TOAST = createPlatedBlock("plated_ajvar_toast");
    public static final DeferredBlock<Block> PLATED_CHILI_RELLENO = createPlatedBlock("plated_chili_relleno");
    public static final DeferredBlock<Block> PLATED_ROASTED_ASPARAGUS = createPlatedBlock("plated_roasted_asparagus");
    public static final DeferredBlock<Block> PLATED_ROASTED_RADISHES = createStackablePlatedBlock("plated_roasted_radishes",2);
    public static final DeferredBlock<Block> PLATED_ROASTED_SQUASH = createPlatedBlock("plated_roasted_squash");
    public static final DeferredBlock<Block> PLATED_ROASTED_TURNIPS = createStackablePlatedBlock("plated_roasted_turnips",2);
    public static final DeferredBlock<Block> PLATED_STIR_FRY = createPlatedBlock("plated_stir_fry");
    public static final DeferredBlock<Block> PLATED_STUFFED_ARTICHOKE = createPlatedBlock("plated_stuffed_artichoke");
    public static final DeferredBlock<Block> PLATED_BUTTERED_TOAST = createPlatedBlock("plated_buttered_toast");
    public static final DeferredBlock<Block> PLATED_DOUGHNUT = createStackablePlatedBlock("plated_doughnut",5);
    public static final DeferredBlock<Block> PLATED_AVOCADO_TOAST = createPlatedBlock("plated_avocado_toast");
    public static final DeferredBlock<Block> PLATED_TOAST = createStackablePlatedBlock("plated_toast",4);
    public static final DeferredBlock<Block> PLATED_BURRITO = createStackablePlatedBlock("plated_burrito",2);
    public static final DeferredBlock<Block> PLATED_STEAMED_CRAB = createPlatedBlock("plated_steamed_crab");
    public static final DeferredBlock<Block> PLATED_CHIMICHANGA = createPlatedBlock("plated_chimichanga");
    public static final DeferredBlock<Block> PLATED_MASHED_POTATOES = createPlatedBlock("plated_mashed_potatoes");
    public static final DeferredBlock<Block> PLATED_NUTTY_COOKIE = createStackablePlatedBlock("plated_nutty_cookie",5);
    public static final DeferredBlock<Block> PLATED_RAISIN_OATMEAL_COOKIE = createStackablePlatedBlock("plated_raisin_oatmeal_cookie",5);
    public static final DeferredBlock<Block> PLATED_CHEESY_ASPARAGUS = createPlatedBlock("plated_cheesy_asparagus");
    public static final DeferredBlock<Block> PLATED_CROQUE_MADAME = createPlatedBlock("plated_croque_madame");
    public static final DeferredBlock<Block> PLATED_CROQUE_MONSIEUR = createPlatedBlock("plated_croque_monsieur");
    public static final DeferredBlock<Block> PLATED_THE_BIG_BREAKFAST = createPlatedBlock("plated_the_big_breakfast");
    public static final DeferredBlock<Block> PLATED_BAKED_CREPES = createPlatedBlock("plated_baked_crepes");
    public static final DeferredBlock<Block> PLATED_CINNAMON_ROLL = createStackablePlatedBlock("plated_cinnamon_roll",4);
    public static final DeferredBlock<Block> PLATED_DAUPHINE_POTATOES = createPlatedBlock("plated_dauphine_potatoes");
    public static final DeferredBlock<Block> PLATED_HASHED_BROWN = createStackablePlatedBlock("plated_hashed_brown",6);
    public static final DeferredBlock<Block> PLATED_MACARON = createPlatedBlock("plated_macaron");
    public static final DeferredBlock<Block> PLATED_SWEET_CREPES = createPlatedBlock("plated_sweet_crepes");


    private static BlockBehaviour.Properties baseProps(){
        return BlockBehaviour.Properties.of().noOcclusion()
                .noTerrainParticles().instabreak().pushReaction(PushReaction.DESTROY).mapColor(MapColor.COLOR_BROWN);
    }
    private static DeferredBlock<Block> createStackablePlatedBlock(String name,int maxStacks){
        return  REGISTRY.register(name,
                ()->new StackablePlateFoodBlock(baseProps()
                        .sound(SoundType.WOOD),maxStacks));
    }
    private static DeferredBlock<Block> createPlatedBlock(String name){
        return  REGISTRY.register(name,
                ()->new SimplePlatedFoodBlock(baseProps()
                        .sound(SoundType.WOOD)));
    }
    public static Block[] getAll() {
        return new Block[]{
                PLATED_BANANA_NUT_BREAD.get(),PLATED_TOFUBURGER.get(),PLATED_PINEAPPLE_PEPPERONI_PIZZA.get(),
                PLATED_TACO.get(),PLATED_SHEPHERDS_PIE.get(),PLATED_BROWNIES.get(),PLATED_CHEESE_PIZZA.get(),
                PLATED_FISH_AND_CHIPS.get(),PLATED_QUESADILLA.get(),PLATED_SUPREME_PIZZA.get(),PLATED_FAJITAS.get()
                ,PLATED_BLT.get(),PLATED_FIGGY_PUDDING.get(),PLATED_CHEESEBURGER.get(),PLATED_HAM_SANDWICH.get(),PLATED_BEEF_WELLINGTON.get()
                ,PLATED_CORNISH_PASTY.get(),PLATED_STICKY_TOFFEE_PUDDING.get(),PLATED_FRIED_CHICKEN.get(),PLATED_FRUIT_CAKE.get(),
                PLATED_STUFFED_POBLANOS.get(),PLATED_TAMALES.get(),PLATED_LEMON_CHICKEN.get(),PLATED_BEEF_STIR_FRY.get(),PLATED_EGG_ROLL.get(),
                PLATED_PIZZA.get(),PLATED_SNICKER_DOODLE.get(),PLATED_HAMBURGER.get(),PLATED_ENCHILADA.get(),PLATED_SCRAMBLED_EGGS.get(),
                PLATED_PORK_JERKY.get(),PLATED_TUNA_SANDWICH.get(),PLATED_ANCHOVY_PIZZA.get(),PLATED_TOSTADA.get(),PLATED_CRAB_LEGS.get(),
                PLATED_DEEP_FRIED_SHRIMP.get(),PLATED_GRILLED_OYSTERS.get(),PLATED_STEAMED_CLAMS.get(),PLATED_CHEESE_CAKE.get(),PLATED_BEEF_JERKY.get(),
                PLATED_CHURROS.get(),PLATED_TOAST_WITH_JAM.get(),PLATED_TOAST_SANDWICH.get(),PLATED_NOUGAT.get(),PLATED_PROTEIN_BAR.get(),
                PLATED_AJVAR_TOAST.get(),PLATED_CHILI_RELLENO.get(),PLATED_ROASTED_ASPARAGUS.get(),PLATED_ROASTED_RADISHES.get(),
                PLATED_ROASTED_SQUASH.get(),PLATED_ROASTED_TURNIPS.get(),PLATED_STIR_FRY.get(),PLATED_STUFFED_ARTICHOKE.get(),
                PLATED_BUTTERED_TOAST.get(),PLATED_DOUGHNUT.get(),PLATED_AVOCADO_TOAST.get(),PLATED_TOAST.get(),PLATED_BURRITO.get(),
                PLATED_STEAMED_CRAB.get(),PLATED_CHIMICHANGA.get(),PLATED_MASHED_POTATOES.get(),PLATED_NUTTY_COOKIE.get(),
                PLATED_RAISIN_OATMEAL_COOKIE.get(),PLATED_CHEESY_ASPARAGUS.get(),PLATED_CROQUE_MADAME.get(),PLATED_CROQUE_MONSIEUR.get(),
                PLATED_THE_BIG_BREAKFAST.get(),PLATED_BAKED_CREPES.get(),PLATED_CINNAMON_ROLL.get(),PLATED_DAUPHINE_POTATOES.get(),
                PLATED_HASHED_BROWN.get(),PLATED_MACARON.get(),PLATED_SWEET_CREPES.get(),
        };
    };

}
