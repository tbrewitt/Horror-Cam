package com.horrorcam.client;

public final class CameraMotion {
    private static float roll;

    private CameraMotion() {
    }

    public static float getRoll() {
        return roll;
    }

    public static void setRoll(float roll) {
        CameraMotion.roll = roll;
    }
}
