package com.example.ultramanhayata.network;

import com.example.ultramanhayata.main.UltramanHayataMod;
import com.example.ultramanhayata.player.FormState;
import com.example.ultramanhayata.player.HayataData;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class PacketStateSync implements IMessage {

    private int entityId;
    private int formIndex;
    private int ticks;

    public PacketStateSync() {
    }

    public PacketStateSync(int entityId, HayataData data) {
        this.entityId = entityId;
        this.formIndex = data.getForm().ordinal();
        this.ticks = data.getTransitionTicks();
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        entityId = buf.readInt();
        formIndex = buf.readByte();
        ticks = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeByte(formIndex);
        buf.writeInt(ticks);
    }

    public static class Handler implements IMessageHandler<PacketStateSync, IMessage> {
        @Override
        public IMessage onMessage(PacketStateSync message, MessageContext ctx) {
            FormState[] forms = FormState.values();
            if (message.formIndex >= 0 && message.formIndex < forms.length) {
                UltramanHayataMod.proxy.handleStateSync(
                    message.entityId, forms[message.formIndex], message.ticks);
            }
            return null;
        }
    }
}
