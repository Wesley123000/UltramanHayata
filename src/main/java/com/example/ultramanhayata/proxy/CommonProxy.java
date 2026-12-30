package com.example.ultramanhayata.proxy;

import com.example.ultramanhayata.config.ModConfig;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy {

    public void preInit(FMLPreInitializationEvent event) {
        ModConfig.load(event.getSuggestedConfigurationFile());

        if (ModConfig.debugLogging) {
            event.getModLog().info("Ultraman Hayata: Pre-initialization complete.");
        }
    }

    public void init(FMLInitializationEvent event) {
        // Common initialization.
    }

    public void postInit(FMLPostInitializationEvent event) {
        // Common post-initialization.
    }
}
