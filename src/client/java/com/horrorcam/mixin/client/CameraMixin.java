package com.horrorcam.mixin.client;

import com.horrorcam.client.HorrorCamClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Shadow
    public abstract float getYaw();

    @Shadow
    public abstract float getPitch();

    @Inject(method = "update", at = @At("TAIL"))
    private void horrorCam$addCameraShake(World world, Entity focusedEntity, boolean thirdPerson,
                                          boolean inverseView, float tickProgress, CallbackInfo ci) {
        if (!thirdPerson && HorrorCamClient.isActive()) {
            double time = (world.getTime() + tickProgress) * 0.22;
            float yawShake = (float) (Math.sin(time * 1.7) * 0.32 + Math.sin(time * 5.1) * 0.07);
            float pitchShake = (float) (Math.cos(time * 1.25) * 0.24 + Math.sin(time * 4.3) * 0.06);
            setRotation(getYaw() + yawShake, getPitch() + pitchShake);
        }
    }
}
