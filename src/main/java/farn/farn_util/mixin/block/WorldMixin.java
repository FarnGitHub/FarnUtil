package farn.farn_util.mixin.block;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import farn.farn_util.api.block.FarnUtilsBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = World.class, priority = Integer.MAX_VALUE)
public class WorldMixin {

    @Definition(id="SLAB", field="Lnet/minecraft/block/Block;SLAB:Lnet/minecraft/block/Block;")
    @Definition(id="id", field="Lnet/minecraft/block/Block;id:I")
    @Expression("? == SLAB.id")
    @WrapOperation(method="getLightLevel(IIIZ)I", at = @At("MIXINEXTRAS:EXPRESSION"))
    public boolean animatedChest_fixLighting(int id, int slabId, Operation<Boolean> original) {
        return FarnUtilsBlock.USE_NEIGHBORS_BRIGHTNESS[id] || original.call(id, slabId);
    }
}
