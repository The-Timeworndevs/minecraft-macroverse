package net.tws.macroverse.common.events;

import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.tws.macroverse.common.init.MacroverseBlocks;

import javax.crypto.Mac;

public class MacroverseEvents {

    public static void init() {
        BlockTransformerHelper.registerStripping(BlockPredicate.matchesBlocks(MacroverseBlocks.UMBEROAK_LOG), BlockStateProvider.of(MacroverseBlocks.STRIPPED_UMBEROAK_LOG));
        BlockTransformerHelper.registerStripping(BlockPredicate.matchesBlocks(MacroverseBlocks.UMBEROAK_WOOD), BlockStateProvider.of(MacroverseBlocks.STRIPPED_UMBEROAK_WOOD));
    }
}
