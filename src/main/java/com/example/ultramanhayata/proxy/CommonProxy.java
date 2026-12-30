package com.example.ultramanhayata.proxy;

import com.example.ultramanhayata.config.ModConfig;
import com.example.ultramanhayata.event.PlayerLifecycleHandler;
import com.example.ultramanhayata.event.ServerTickHandler;
import com.example.ultramanhayata.item.ModItems;
import com.example.ultramanhayata.network.NetworkHandler;
import com.example.ultramanhayata.player.FormState;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;

public class CommonProxy {

    public void preInit(FMLPreInitializationEvent event) {
        ModConfig.load(event.getSuggestedConfigurationFile());
        ModItems.register();
        NetworkHandler.register();
    }

    public void init(FMLInitializationEvent event) {
        PlayerLifecycleHandler lifecycle = new PlayerLifecycleHandler();
        MinecraftForge.EVENT_BUS.register(lifecycle);
        FMLCommonHandler.instance().bus().register(lifecycle);
        FMLCommonHandler.instance().bus().register(new ServerTickHandler());
    }

    public void postInit(FMLPostInitializationEvent event) {
    }

    /** Does nothing on a dedicated server. */
    public void handleStateSync(int entityId, FormState form, int ticks) {
    }
}
