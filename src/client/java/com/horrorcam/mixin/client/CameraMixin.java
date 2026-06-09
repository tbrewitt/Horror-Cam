package com.horrorcam.mixin.client;

import com.horrorcam.client.HorrorCamClient;
import com.horrorcam.client.CameraMotion;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    private float horrorCam$lean;
    private float horrorCam$movementAmount;
    private float horrorCam$turnLean;
    private float horrorCam$lastYaw;
    private boolean horrorCam$hasLastYaw;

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
            double time = world.getTime() + tickProgress;
            float speed = (float) focusedEntity.getVelocity().horizontalLength();
            float targetMovement = MathHelper.clamp(speed * 4.5F, 0.0F, 1.0F);
            horrorCam$movementAmount += (targetMovement - horrorCam$movementAmount) * 0.12F;

            float currentYaw = getYaw();
            float yawDelta = horrorCam$hasLastYaw ? MathHelper.wrapDegrees(currentYaw - horrorCam$lastYaw) : 0.0F;
            horrorCam$lastYaw = currentYaw;
            horrorCam$hasLastYaw = true;
            float targetTurnLean = MathHelper.clamp(-yawDelta * 0.55F, -4.0F, 4.0F);
            horrorCam$turnLean += (targetTurnLean - horrorCam$turnLean) * 0.13F;

            double step = time * (0.72 + horrorCam$movementAmount * 0.7);
            float idleYaw = (float) Math.sin(time * 0.055) * 0.075F;
            float idlePitch = (float) Math.cos(time * 0.043) * 0.055F;
            float yawShake = idleYaw + (float) Math.sin(step * 2.0) * 0.42F * horrorCam$movementAmount;
            float pitchShake = idlePitch + (float) Math.abs(Math.cos(step * 2.0)) * 0.55F * horrorCam$movementAmount;
            setRotation(getYaw() + yawShake, getPitch() + pitchShake);

            MinecraftClient client = MinecraftClient.getInstance();
            float sidewaysInput = client.player == null ? 0.0F : client.player.input.getMovementInput().x;
            float targetLean = sidewaysInput * 4.8F;
            horrorCam$lean += (targetLean - horrorCam$lean) * 0.12F;

            float stepRoll = (float) Math.sin(step) * 0.65F * horrorCam$movementAmount;
            float roll = horrorCam$lean + horrorCam$turnLean + stepRoll;
            CameraMotion.setRoll(roll);
            getRotation().rotateZ((float) Math.toRadians(roll));
        } else {
            horrorCam$lean = 0.0F;
            horrorCam$movementAmount = 0.0F;
            horrorCam$turnLean = 0.0F;
            horrorCam$hasLastYaw = false;
            CameraMotion.setRoll(0.0F);
        }
    }
}
