package com.jkvin114.croptopia_displayed.init;

import com.jkvin114.croptopia_displayed.CroptopiaDisplayed;
import com.jkvin114.croptopia_displayed.block.SmallPlatedFoodBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SmallPlatedBlocks {
    public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(CroptopiaDisplayed.MODID);


    public static final DeferredBlock<Block> SMALL_PLATED_TOFU = createPlatedBlock("small_plated_tofu");
    public static final DeferredBlock<Block> SMALL_PLATED_APPLE_PIE = createPlatedBlock("small_plated_apple_pie");
    public static final DeferredBlock<Block> SMALL_PLATED_CHERRY_PIE = createPlatedBlock("small_plated_cherry_pie");
    public static final DeferredBlock<Block> SMALL_PLATED_SCONES = createPlatedBlock("small_plated_scones");
    public static final DeferredBlock<Block> SMALL_PLATED_BANANA_CREAM_PIE = createPlatedBlock("small_plated_banana_cream_pie");
    public static final DeferredBlock<Block> SMALL_PLATED_TREACLE_TART = createPlatedBlock("small_plated_treacle_tart");
    public static final DeferredBlock<Block> SMALL_PLATED_TRES_LECHE_CAKE = createPlatedBlock("small_plated_tres_leche_cake");
    public static final DeferredBlock<Block> SMALL_PLATED_EGGPLANT_PARMESAN = createPlatedBlock("small_plated_eggplant_parmesan");
    public static final DeferredBlock<Block> SMALL_PLATED_COOKED_BACON = createPlatedBlock("small_plated_cooked_bacon");
    public static final DeferredBlock<Block> SMALL_PLATED_SUSHI = createPlatedBlock("small_plated_sushi");
    public static final DeferredBlock<Block> SMALL_PLATED_LEMON_COCONUT_BAR = createPlatedBlock("small_plated_lemon_coconut_bar");
    public static final DeferredBlock<Block> SMALL_PLATED_CANDY_CORN = createPlatedBlock("small_plated_candy_corn");
    public static final DeferredBlock<Block> SMALL_PLATED_FRENCH_FRIES = createPlatedBlock("small_plated_french_fries");
    public static final DeferredBlock<Block> SMALL_PLATED_SWEET_POTATO_FRIES = createPlatedBlock("small_plated_sweet_potato_fries");
    public static final DeferredBlock<Block> SMALL_PLATED_CHEESE = createPlatedBlock("small_plated_cheese");
    public static final DeferredBlock<Block> SMALL_PLATED_CHOCOLATE = createPlatedBlock("small_plated_chocolate");
    public static final DeferredBlock<Block> SMALL_PLATED_CABBAGE_ROLL = createPlatedBlock("small_plated_cabbage_roll");
    public static final DeferredBlock<Block> SMALL_PLATED_CANDIED_KUMQUATS = createPlatedBlock("small_plated_candied_kumquats");
    public static final DeferredBlock<Block> SMALL_PLATED_PECAN_PIE = createPlatedBlock("small_plated_pecan_pie");
    public static final DeferredBlock<Block> SMALL_PLATED_PUMPKIN_BARS = createPlatedBlock("small_plated_pumpkin_bars");
    public static final DeferredBlock<Block> SMALL_PLATED_TRAIL_MIX = createPlatedBlock("small_plated_trail_mix");
    public static final DeferredBlock<Block> SMALL_PLATED_BAKED_SWEET_POTATO = createPlatedBlock("small_plated_baked_sweet_potato");
    public static final DeferredBlock<Block> SMALL_PLATED_BAKED_YAM = createPlatedBlock("small_plated_baked_yam");
    public static final DeferredBlock<Block> SMALL_PLATED_BUTTER = createPlatedBlock("small_plated_butter");
    public static final DeferredBlock<Block> SMALL_PLATED_COOKED_CALAMARI = createPlatedBlock("small_plated_cooked_calamari");
    public static final DeferredBlock<Block> SMALL_PLATED_COOKED_SHRIMP = createPlatedBlock("small_plated_cooked_shrimp");
    public static final DeferredBlock<Block> SMALL_PLATED_COOKED_TUNA = createPlatedBlock("small_plated_cooked_tuna");
    public static final DeferredBlock<Block> SMALL_PLATED_FRIED_CALAMARI = createPlatedBlock("small_plated_fried_calamari");
    public static final DeferredBlock<Block> SMALL_PLATED_RHUBARB_CRISP = createPlatedBlock("small_plated_rhubarb_crisp");
    public static final DeferredBlock<Block> SMALL_PLATED_ALMOND_BRITTLE = createPlatedBlock("small_plated_almond_brittle");
    public static final DeferredBlock<Block> SMALL_PLATED_CANDIED_NUTS = createPlatedBlock("small_plated_candied_nuts");
    public static final DeferredBlock<Block> SMALL_PLATED_CORN_BREAD = createPlatedBlock("small_plated_corn_bread");
    public static final DeferredBlock<Block> SMALL_PLATED_MERINGUE = createPlatedBlock("small_plated_meringue");
    public static final DeferredBlock<Block> SMALL_PLATED_COOKED_ANCHOVY = createPlatedBlock("small_plated_cooked_anchovy");
    public static final DeferredBlock<Block> SMALL_PLATED_FRIED_FROG_LEGS = createPlatedBlock("small_plated_fried_frog_legs");
    public static final DeferredBlock<Block> SMALL_PLATED_SAUSAGE = createPlatedBlock("small_plated_sausage");
    public static final DeferredBlock<Block> SMALL_PLATED_SUNNY_SIDE_EGGS = createPlatedBlock("small_plated_sunny_side_eggs");
    public static final DeferredBlock<Block> SMALL_PLATED_TUNA_ROLL = createPlatedBlock("small_plated_tuna_roll");
    public static final DeferredBlock<Block> SMALL_PLATED_CINNAMON_ROLL = createPlatedBlock("small_plated_cinnamon_roll");
    public static final DeferredBlock<Block> SMALL_PLATED_QUICHE = createPlatedBlock("small_plated_quiche");
    public static final DeferredBlock<Block> SMALL_PLATED_RHUBARB_PIE = createPlatedBlock("small_plated_rhubarb_pie");

    private static BlockBehaviour.Properties baseProps() {
        return BlockBehaviour.Properties.of().noOcclusion()
                .noTerrainParticles().instabreak().pushReaction(PushReaction.DESTROY).mapColor(MapColor.COLOR_BROWN);
    }

    private static DeferredBlock<Block> createPlatedBlock(String name) {
        return REGISTRY.register(name,
                () -> new SmallPlatedFoodBlock(baseProps()
                        .sound(SoundType.WOOD)));
    }

    public static Block[] getAll() {
        return new Block[]{SMALL_PLATED_TOFU.get(),SMALL_PLATED_APPLE_PIE.get(),
                SMALL_PLATED_CHERRY_PIE.get(),SMALL_PLATED_SCONES.get(),
                SMALL_PLATED_BANANA_CREAM_PIE.get(),SMALL_PLATED_TREACLE_TART.get(),
                SMALL_PLATED_TRES_LECHE_CAKE.get(),SMALL_PLATED_EGGPLANT_PARMESAN.get(),
                SMALL_PLATED_COOKED_BACON.get(),SMALL_PLATED_SUSHI.get(),SMALL_PLATED_LEMON_COCONUT_BAR.get(),
                SMALL_PLATED_CANDY_CORN.get(),SMALL_PLATED_FRENCH_FRIES.get(),SMALL_PLATED_SWEET_POTATO_FRIES.get(),
                SMALL_PLATED_CHEESE.get(),SMALL_PLATED_CHOCOLATE.get(),SMALL_PLATED_CABBAGE_ROLL.get(),
                SMALL_PLATED_CANDIED_KUMQUATS.get(),SMALL_PLATED_PECAN_PIE.get(),SMALL_PLATED_PUMPKIN_BARS.get(),
                SMALL_PLATED_TRAIL_MIX.get(),SMALL_PLATED_BAKED_SWEET_POTATO.get(),SMALL_PLATED_BAKED_YAM.get(),
                SMALL_PLATED_BUTTER.get(),SMALL_PLATED_COOKED_CALAMARI.get(),SMALL_PLATED_COOKED_SHRIMP.get(),
                SMALL_PLATED_COOKED_TUNA.get(),SMALL_PLATED_FRIED_CALAMARI.get(),SMALL_PLATED_RHUBARB_CRISP.get(),
                SMALL_PLATED_ALMOND_BRITTLE.get(),SMALL_PLATED_CANDIED_NUTS.get(),SMALL_PLATED_CORN_BREAD.get(),
                SMALL_PLATED_MERINGUE.get(),SMALL_PLATED_COOKED_ANCHOVY.get(),SMALL_PLATED_FRIED_FROG_LEGS.get(),
                SMALL_PLATED_SAUSAGE.get(),SMALL_PLATED_SUNNY_SIDE_EGGS.get(),SMALL_PLATED_TUNA_ROLL.get(),
                SMALL_PLATED_CINNAMON_ROLL.get(),SMALL_PLATED_QUICHE.get(),SMALL_PLATED_RHUBARB_PIE.get(),};
    }
}
