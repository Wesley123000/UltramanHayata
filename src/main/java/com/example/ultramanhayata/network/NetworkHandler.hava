package com.example.ultramanhayata.network;

import com.example.ultramanhayata.main.Reference;
import com.example.ultramanhayata.player.HayataData;

import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public final class NetworkHandler {

    private static SimpleNetworkWrapper channel;

    private NetworkHandler() {
    }

    public static void register() {
        channel = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.MOD_ID);
        channel.registerMessage(PacketStateSync.Handler.class, PacketStateSync.class, 0, Side.CLIENT);
    }

    /** Sends one player's state to one viewer. */
    public static void sendState(EntityPlayer subject, EntityPlayerMP viewer) {
        HayataData data = HayataData.get(subject);
        if (data != null) {
            channel.sendTo(new PacketStateSync(subject.getEntityId(), data), viewer);
        }
    }

    /** Sends a player's state to everyone nearby, including that player. */
    public static void broadcastState(EntityPlayer subject) {
        HayataData data = HayataData.get(subject);
        if (data != null) {
            channel.sendToAllAround(new PacketStateSync(subject.getEntityId(), data),
                new NetworkRegistry.TargetPoint(subject.dimension,
                    subject.posX, subject.posY, subject.posZ, 512.0D));
        }
    }
}
