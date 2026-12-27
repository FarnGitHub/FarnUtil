package farn.farn_util.impl.block;

import farn.farn_util.api.block.FarnUtilsBlock;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;

@SuppressWarnings("unused")
public class DefaultBlockListener {

    @EventListener
    public void initBlock(BlockRegistryEvent event) {
        FarnUtilsBlock.setUseNeighboursBrightness(Block.SLAB.id, true);
        FarnUtilsBlock.setUseNeighboursBrightness(Block.FARMLAND.id, true);
        FarnUtilsBlock.setUseNeighboursBrightness(Block.COBBLESTONE_STAIRS.id, true);
        FarnUtilsBlock.setUseNeighboursBrightness(Block.WOODEN_STAIRS.id, true);
    }
}
