package farn.farn_util.mixin.item_usage.server;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerPlayNetworkHandler.class)
public class ServerNetworkHandlerMixin {

    @WrapOperation(method="onPlayerInteractBlock", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/ServerPlayerEntity;skipPacketSlotUpdates:Z", opcode = Opcodes.PUTFIELD, ordinal = 0))
    public void farnutil_cancelSlotUpdate(ServerPlayerEntity player, boolean value, Operation<Void> original, @Local(type= ItemStack.class) ItemStack stack, @Share(value="shouldUpdateItem", namespace = "farn_util") LocalBooleanRef ref) {
        ref.set(stack == null || stack.getItem().farnutil_getMaxDuration(stack) == 0);
        original.call(player, ref.get());
    }

    @WrapOperation(method="onPlayerInteractBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;clone(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;"))
    public ItemStack farnutil_cancelCloning(ItemStack stack, Operation<ItemStack> original, @Share(value="shouldUpdateItem", namespace = "farn_util") LocalBooleanRef ref) {
        return ref.get() ? original.call(stack) : stack;
    }

    @WrapWithCondition(method="onPlayerInteractBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/screen/ScreenHandler;sendContentUpdates()V"))
    public boolean farnutil_cancelContentUpdate(ScreenHandler instance, @Share(value="shouldUpdateItem", namespace = "farn_util") LocalBooleanRef ref) {
        return ref.get();
    }

    @WrapOperation(method="onPlayerInteractBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;areEqual(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z"))
    public boolean farnutil_dontSendUpdateToClient(ItemStack currentStack, ItemStack newStack, Operation<Boolean> original, @Share(value="shouldUpdateItem", namespace = "farn_util") LocalBooleanRef ref) {
        return ref.get() || original.call(currentStack, newStack);
    }
}
