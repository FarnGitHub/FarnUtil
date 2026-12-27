package farn.farn_util.api.block;

import net.minecraft.block.Block;
import net.modificationstation.stationapi.api.registry.BlockRegistry;
import net.modificationstation.stationapi.api.registry.sync.trackers.BooleanArrayTracker;

public class FarnUtilsBlock {
    public static boolean[] USE_NEIGHBORS_BRIGHTNESS = new boolean[Block.BLOCKS.length];

    static {
        BooleanArrayTracker.register(
            BlockRegistry.INSTANCE,
            () -> USE_NEIGHBORS_BRIGHTNESS,
            newArray -> USE_NEIGHBORS_BRIGHTNESS = newArray
        );
    }

    public static void setUseNeighboursBrightness(int blockId, boolean val) {
        USE_NEIGHBORS_BRIGHTNESS[blockId] = val;
    }
}
