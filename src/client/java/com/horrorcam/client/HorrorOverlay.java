package com.horrorcam.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.Random;

public final class HorrorOverlay {
    private static final Random RANDOM = new Random();

    private HorrorOverlay() {
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!HorrorCamClient.isActive()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        long time = System.currentTimeMillis();

        double colorCycle = Math.sin(time / 4100.0);
        int warmAlpha = 8 + (int) Math.max(0.0, colorCycle * 7.0);
        int coolAlpha = 7 + (int) Math.max(0.0, -colorCycle * 6.0);
        context.fill(0, 0, width, height, (warmAlpha << 24) | 0x5C351B);
        context.fill(0, 0, width, height, (coolAlpha << 24) | 0x163D46);
        context.fill(0, 0, width, height, 0x10050805);

        int bands = Math.max(10, Math.min(width, height) / 18);
        for (int i = 0; i < bands; i++) {
            int alpha = 10 + (int) (95.0 * (1.0 - i / (double) bands));
            int color = alpha << 24;
            context.fill(i, i, width - i, i + 1, color);
            context.fill(i, height - i - 1, width - i, height - i, color);
            context.fill(i, i, i + 1, height - i, color);
            context.fill(width - i - 1, i, width - i, height - i, color);
        }

        for (int y = (int) (time / 42L % 4L); y < height; y += 4) {
            context.fill(0, y, width, y + 1, 0x13000000);
        }

        RANDOM.setSeed(time / 80L);
        for (int i = 0; i < 12; i++) {
            int y = RANDOM.nextInt(Math.max(1, height));
            int x = RANDOM.nextInt(Math.max(1, width));
            int length = 3 + RANDOM.nextInt(Math.max(4, width / 9));
            int alpha = 10 + RANDOM.nextInt(18);
            context.fill(x, y, Math.min(width, x + length), y + 1, (alpha << 24) | 0xB7D3C0);
        }

        int trackingOffset = (int) (Math.sin(time / 730.0) * 3.0);
        context.fill(0, Math.max(0, height / 3 + trackingOffset), width, Math.max(1, height / 3 + trackingOffset + 1),
                0x16FF4A3A);
        context.fill(0, Math.max(0, height / 3 - trackingOffset + 1), width,
                Math.max(1, height / 3 - trackingOffset + 2), 0x12004AFF);

        if ((time / 110L) % 47L == 0L) {
            int y = RANDOM.nextInt(Math.max(1, height - 4));
            context.fill(0, y, width, y + 1 + RANDOM.nextInt(2), 0x32FFFFFF);
        }

        int textColor = ((time / 500L) % 2L == 0L) ? 0xFFFF3B30 : 0xFF8A201C;
        context.drawTextWithShadow(client.textRenderer, "REC", 10, 10, textColor);
        context.fill(5, 12, 8, 15, textColor);
        context.drawTextWithShadow(client.textRenderer, timestamp(time), width - 62, height - 18, 0xBBD6E0D8);
    }

    private static String timestamp(long millis) {
        long seconds = millis / 1000L;
        return String.format("%02d:%02d:%02d", seconds / 3600L % 100L, seconds / 60L % 60L, seconds % 60L);
    }
}
