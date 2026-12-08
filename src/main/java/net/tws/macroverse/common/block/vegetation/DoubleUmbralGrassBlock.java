package net.tws.macroverse.common.block.vegetation;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.tws.macroverse.common.block.tags.MacroverseBlockTags;

public class DoubleUmbralGrassBlock extends DoublePlantBlock {
    public DoubleUmbralGrassBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(MacroverseBlockTags.SUPPORTS_UMBRAL_VEGETATION);
    }
}
