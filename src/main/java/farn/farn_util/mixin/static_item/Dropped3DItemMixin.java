package farn.farn_util.mixin.static_item;

import farn.farn_util.api.static_item.StaticItemRendererAPI;
import farn.threeD_item.handler.StapiItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(StapiItemRenderer.class)
public class Dropped3DItemMixin {

    @ModifyArg(method="onRenderLoop", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glRotatef(FFFF)V", ordinal = 0), index = 0)
    private static float disableRotation(float angle) {
        return StaticItemRendererAPI.isStaticItemRender() ? 180F : angle;
    }
}
