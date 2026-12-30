package com.example.ultramanhayata.proxy;

import com.example.ultramanhayata.event.client.ClientTickHandler;
import com.example.ultramanhayata.player.FormState;
import com.example.ultramanhayata.player.HayataData;
import com.example.ultramanhayata.util.MainThreadQueue;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class ClientProxy extends CommonProxy {

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        FMLCommonHandler.instance().bus().register(new ClientTickHandler());
    }

    @Override
    public void handleStateSync(int entityId, FormState form, int ticks) {
        queueState(entityId, form, ticks, 100);
    }

    private void queueState(final int entityId, final FormState form, final int ticks,
                            final int attempts) {
        MainThreadQueue.CLIENT.add(new Runnable() {
            @Override
            public void run() {
                Minecraft mc = Minecraft.getMinecraft();
                Entity entity = mc.theWorld == null ? null : mc.theWorld.getEntityByID(entityId);
                if (entity instanceof EntityPlayer) {
                    HayataData data = HayataData.get((EntityPlayer) entity);
                    if (data != null) {
                        data.setState(form, ticks);
                    }
                } else if (attempts > 1) {
                    // The player may not have spawned on this client yet.
                    queueState(entityId, form, ticks, attempts - 1);
                }
            }
        });
    }
}
