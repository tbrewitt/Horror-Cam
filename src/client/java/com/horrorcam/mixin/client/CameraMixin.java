package com.horrorcam.mixin.client;

import com.horrorcam.client.HorrorCamClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.joml.Quaternionf;
import org.joml.Math;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    private float horrorCam$lean;

    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Shadow
    public abstract float getYaw();

    @Shadow
    public abstract float getPitch();

    @Shadow
    public abstract Quaternionf getRotation();

    @Inject(method = "update", at = @At("TAIL"))
    private void horrorCam$addCameraShake(World world, Entity focusedEntity, boolean thirdPerson,
                                          boolean inverseView, float tickProgress, CallbackInfo ci) {
        if (!thirdPerson && HorrorCamClient.isActive()) {
            double time = (world.getTime() + tickProgress) * 0.3;
            double speed = focusedEntity.getVelocity().horizontalLength();
            float movementShake = (float) Math.min(speed * 1.8, 0.75);

            float yawShake = (float) (Math.sin(time * 1.7) * 0.72
                    + Math.sin(time * 5.8) * (0.18 + movementShake));
            float pitchShake = (float) (Math.cos(time * 1.3) * 0.5
                    + Math.sin(time * 4.9) * (0.14 + movementShake * 0.7));
            setRotation(getYaw() + yawShake, getPitch() + pitchShake);

            MinecraftClient client = MinecraftClient.getInstance();
            float sidewaysInput = client.player == null ? 0.0F : client.player.input.getMovementInput().x;
            float targetLean = sidewaysInput * 5.5F;
            horrorCam$lean += (targetLean - horrorCam$lean) * 0.16F;

            float rollShake = (float) (Math.sin(time * 2.15) * 0.45
                    + Math.sin(time * 7.3) * (0.12 + movementShake * 0.35));
            getRotation().rotateZ(Math.toRadians(horrorCam$lean + rollShake));
        } else {
            horrorCam$lean = 0.0F;
        }
    }
}
