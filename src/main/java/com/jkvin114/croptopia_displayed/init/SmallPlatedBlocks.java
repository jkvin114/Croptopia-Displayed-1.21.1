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

    public static final DeferredBlock<Block> PLATED_CAKE_SLICE = createPlatedBlock("small_plated_cake_slice");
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
        return new Block[]{PLATED_CAKE_SLICE.get()};
    }
}
