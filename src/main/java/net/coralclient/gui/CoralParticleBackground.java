package net.coralclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.coralclient.util.CoralColors;

import java.util.Random;

/**
 * Animated geometric coral particles drifting over the matte-black main menu
 * background. A single shared instance keeps motion continuous across screen
 * re-creations.
 */
public final class CoralParticleBackground {

    private static final CoralParticleBackground INSTANCE = new CoralParticleBackground();
    private static final int COUNT = 40;

    private final float[] x = new float[COUNT];
    private final float[] y = new float[COUNT];
    private final float[] vx = new float[COUNT];
    private final float[] vy = new float[COUNT];
    private final int[] size = new int[COUNT];
    private final float[] alpha = new float[COUNT];

    private boolean initialized;
    private long lastNanos = System.nanoTime();

    private CoralParticleBackground() {
    }

    public static CoralParticleBackground get() {
        return INSTANCE;
    }

    private void initialize(int width, int height) {
        Random random = new Random(0xC0FFEE);
        for (int i = 0; i < COUNT; i++) {
            x[i] = random.nextFloat() * width;
            y[i] = random.nextFloat() * height;
            vx[i] = (random.nextFloat() - 0.5f) * 12.0f;
            vy[i] = (random.nextFloat() - 0.5f) * 12.0f;
            size[i] = 2 + random.nextInt(4);
            alpha[i] = 0.15f + random.nextFloat() * 0.35f;
        }
        initialized = true;
    }

    public void render(DrawContext context, int width, int height) {
        if (!initialized) {
            initialize(width, height);
        }

        long now = System.nanoTime();
        float dt = Math.min((now - lastNanos) / 1_000_000_000.0f, 0.1f);
        lastNanos = now;

        for (int i = 0; i < COUNT; i++) {
            x[i] += vx[i] * dt;
            y[i] += vy[i] * dt;

            // Wrap around screen edges.
            if (x[i] < -8) x[i] = width + 8;
            if (x[i] > width + 8) x[i] = -8;
            if (y[i] < -8) y[i] = height + 8;
            if (y[i] > height + 8) y[i] = -8;

            int color = CoralColors.withAlpha(CoralColors.PRIMARY_CORAL, (int) (alpha[i] * 255));
            int px = (int) x[i];
            int py = (int) y[i];
            context.fill(px, py, px + size[i], py + size[i], color);
        }
    }
}
