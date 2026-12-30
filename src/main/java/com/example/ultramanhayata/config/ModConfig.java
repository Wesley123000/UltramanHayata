package com.example.ultramanhayata.config;

import java.io.File;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

public final class ModConfig {

    public static boolean debugLogging;
    public static float modelHeight = 2.0F;

    private ModConfig() {
    }

    public static void load(File file) {
        Configuration config = new Configuration(file);
        try {
            config.load();

            debugLogging = config.get(
                Configuration.CATEGORY_GENERAL, "debugLogging", false,
                "Log extra startup information.").getBoolean(false);

            Property height = config.get(
                "client", "modelHeight", 2.0D,
                "Visual model height in blocks (2.0 to 3.0). Does not change the hitbox.");
            float value = (float) height.getDouble(2.0D);
            modelHeight = Math.max(2.0F, Math.min(3.0F, value));
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
}
