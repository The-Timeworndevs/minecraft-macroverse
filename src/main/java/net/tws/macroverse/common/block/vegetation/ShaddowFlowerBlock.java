package net.tws.macroverse.common.block.vegetation;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tws.macroverse.common.block.tags.MacroverseBlockTags;

public class ShaddowFlowerBlock extends VegetationBlock {
    private static final VoxelShape SHAPE = Block.column(6.0, 0.0, 10.0);

    public ShaddowFlowerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(MacroverseBlockTags.SUPPORTS_UMBRAL_VEGETATION);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE.move(state.getOffset(pos));
    }
}
