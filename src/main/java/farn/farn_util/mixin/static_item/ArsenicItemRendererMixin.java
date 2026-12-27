package farn.farn_util.mixin.static_item;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import farn.farn_util.api.static_item.StaticItemRendererAPI;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.client.texture.SpriteAtlasTexture;
import net.modificationstation.stationapi.impl.client.arsenic.renderer.render.ArsenicItemRenderer;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ArsenicItemRenderer.class)
public class ArsenicItemRendererMixin {

    @Inject(method={"renderVanilla", "renderModel"}, at = @At("HEAD"))
    void farnUtil_noBopping(CallbackInfo ci, @Local(argsOnly = true, ordinal = 4)LocalFloatRef bop) {
        if(StaticItemRendererAPI.isStaticItemRender()) bop.set(0F);
    }

    @WrapWithCondition(method={"renderVanilla", "renderModel"}, at = {@At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glRotatef(FFFF)V", ordinal = 0),@At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glRotatef(FFFF)V", ordinal = 1) })
    boolean farnutil_dontRotate(float angle, float x, float y, float z) {
        return !StaticItemRendererAPI.isStaticItemRender();
    }

    @Inject(method="renderVanilla", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScalef(FFF)V", ordinal = 0, shift = At.Shift.AFTER))
    void farnutil_staticBlockOffset(ItemEntity item, float x, float y, float z, float delta, ItemStack var10, float var11, float var12, byte renderedAmount, SpriteAtlasTexture atlas, CallbackInfo ci) {
        if(StaticItemRendererAPI.isStaticItemRender()) {
            GL11.glScalef(1.25F, 1.25F, 1.25F);
            GL11.glTranslatef(0.0F, 0.05F, 0.0F);
            GL11.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
        }
    }

    @WrapWithCondition(method="renderVanilla", at = {@At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glTranslatef(FFF)V", ordinal = 1), @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glTranslatef(FFF)V", ordinal = 2)})
    boolean farnutil_disableOffsetVanilla(float x, float y, float z) {
        return !StaticItemRendererAPI.isStaticItemRender();
    }

    @WrapWithCondition(method="renderModel", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glTranslatef(FFF)V", ordinal = 1))
    boolean farnutil_disableOffsetJson(float x, float y, float z) {
        return !StaticItemRendererAPI.isStaticItemRender();
    }

    @WrapOperation(method="renderVanilla", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScalef(FFF)V", ordinal = 1))
    void farnutil_scaleStaticItemImpl(float x, float y, float z, Operation<Void> original) {
        if(StaticItemRendererAPI.isStaticItemRender()) {
            original.call(x + 0.0128205F, y + 0.0128205F, z + 0.0128205F);
            GL11.glTranslatef(0.0F, -0.05F, 0.0F);
        } else {
            original.call(x, y, z);
        }
    }

}
