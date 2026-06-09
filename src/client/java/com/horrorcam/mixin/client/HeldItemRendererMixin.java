package com.horrorcam.mixin.client;

import com.horrorcam.client.CameraMotion;
import com.horrorcam.client.HorrorCamClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
            at = @At("HEAD"))
    private void horrorCam$matchHandsToCamera(float tickProgress, MatrixStack matrices,
                                              OrderedRenderCommandQueue commandQueue, ClientPlayerEntity player,
                                              int light, CallbackInfo ci) {
        if (HorrorCamClient.isActive()) {
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(CameraMotion.getRoll()));
        }
    }
}
