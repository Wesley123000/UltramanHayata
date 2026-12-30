package com.example.ultramanhayata.config;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public final class ModConfig {

    public static boolean debugLogging = false;
    public static float modelHeight = 2.0F;

    private ModConfig() {
    }

    public static void load(File file) {
        Configuration config = new Configuration(file);

        try {
            config.load();

            debugLogging = config.get(
                "general",
                "debugLogging",
                false,
                "Enable debug logging."
            ).getBoolean(false);

            modelHeight = config.get(
                "client",
                "modelHeight",
                2.0F,
                "Visual model height. Does not change player hitbox.",
                2.0D,
                3.0D
            ).getFloat();
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
}
