package com.example.ultramanhayata.event;

import com.example.ultramanhayata.network.NetworkHandler;
import com.example.ultramanhayata.player.HayataData;
import com.example.ultramanhayata.player.TransformationManager;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerRespawnEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class PlayerLifecycleHandler {

    @SubscribeEvent
    public void onConstructing(EntityEvent.EntityConstructing event) {
        if (event.entity instanceof EntityPlayer
            && HayataData.get((EntityPlayer) event.entity) == null) {
            event.entity.registerExtendedProperties(HayataData.KEY, new HayataData());
        }
    }

    @SubscribeEvent
    public void onClone(PlayerEvent.Clone event) {
        // After death the new player keeps the default Hayata form.
        if (!event.wasDeath) {
            HayataData oldData = HayataData.get(event.original);
            HayataData newData = HayataData.get(event.entityPlayer);
            if (oldData != null && newData != null) {
                TransformationManager.cancelTransition(oldData);
                newData.setState(oldData.getForm(), 0);
            }
        }
    }

    @SubscribeEvent
    public void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.target instanceof EntityPlayer && event.entityPlayer instanceof EntityPlayerMP) {
            NetworkHandler.sendState((EntityPlayer) event.target, (EntityPlayerMP) event.entityPlayer);
        }
    }

    @SubscribeEvent
    public void onLogin(PlayerLoggedInEvent event) {
        syncSelf(event.player);
    }

    @SubscribeEvent
    public void onRespawn(PlayerRespawnEvent event) {
        syncSelf(event.player);
    }

    @SubscribeEvent
    public void onChangedDimension(PlayerChangedDimensionEvent event) {
        HayataData data = HayataData.get(event.player);
        if (data != null) {
            TransformationManager.cancelTransition(data);
            syncSelf(event.player);
        }
    }

    private void syncSelf(EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            NetworkHandler.sendState(player, (EntityPlayerMP) player);
        }
    }
}
