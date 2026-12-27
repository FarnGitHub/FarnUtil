package farn.farn_util.mixin.animation_hook;

import farn.farn_util.FarnUtil;
import farn.farn_util.api.animation_hook.player_render.PlayerRenderEvent;
import farn.farn_util.api.animation_hook.player_render.ThirdPersonItemRotationEvent;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.modificationstation.stationapi.api.StationAPI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public class PlayerRendererMixin {

    @Inject(method="renderMore(Lnet/minecraft/entity/player/PlayerEntity;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/Item;isHandheldRod()Z", shift = At.Shift.BEFORE))
    public void applyThirdPersonRotation(PlayerEntity player, float tick, CallbackInfo ci) {
        StationAPI.EVENT_BUS.post(new ThirdPersonItemRotationEvent(
                (PlayerEntityRenderer) (Object) this,
                tick, player, player.getHand()
        ));
    }

    @Inject(method="render(Lnet/minecraft/entity/player/PlayerEntity;DDDFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;render(Lnet/minecraft/entity/LivingEntity;DDDFF)V", shift = At.Shift.BEFORE))
    public void beforeRenderEntity(PlayerEntity player, double x, double y, double z, float yaw, float pitch, CallbackInfo ci) {
        StationAPI.EVENT_BUS.post(new PlayerRenderEvent.Before(
             (PlayerEntityRenderer)(Object)this,
             player,player.getHand(),x,y,z,yaw,pitch
        ));
    }

    @Inject(method="render(Lnet/minecraft/entity/player/PlayerEntity;DDDFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;render(Lnet/minecraft/entity/LivingEntity;DDDFF)V", shift = At.Shift.AFTER))
    public void afterRenderEntity(PlayerEntity player, double x, double y, double z, float yaw, float pitch, CallbackInfo ci) {
        StationAPI.EVENT_BUS.post(new PlayerRenderEvent.After(
                (PlayerEntityRenderer)(Object)this,
                player,player.getHand(),x,y,z,yaw,pitch
        ));
    }
}
