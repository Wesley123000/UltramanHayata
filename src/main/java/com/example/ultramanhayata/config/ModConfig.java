package com.example.ultramanhayata.config;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public final class ModConfig {

    public static int transformTicks = 40;
    public static float modelHeight = 2.0F;

    private ModConfig() {
    }

    public static void load(File file) {
        Configuration config = new Configuration(file);
        try {
            config.load();
            int ticks = config.get("gameplay", "transformTicks", 40,
                "Transformation length in ticks (20 = 1 second).").getInt(40);
            transformTicks = Math.max(1, Math.min(200, ticks));
            float height = (float) config.get("client", "modelHeight", 2.0D,
                "Visual model height in blocks (2.0 to 3.0).").getDouble(2.0D);
            modelHeight = Math.max(2.0F, Math.min(3.0F, height));
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
}
