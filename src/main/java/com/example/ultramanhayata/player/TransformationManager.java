package com.example.ultramanhayata.player;

import com.example.ultramanhayata.config.ModConfig;
import com.example.ultramanhayata.network.NetworkHandler;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentTranslation;

/** Server side only. The single place where gameplay changes a player's form. */
public final class TransformationManager {

    private TransformationManager() {
    }

    public static void toggle(EntityPlayer player) {
        HayataData data = HayataData.get(player);
        if (data == null || !player.isEntityAlive()) {
            return;
        }
        if (data.getForm() == FormState.HAYATA) {
            change(player, data, FormState.TRANSFORMING, ModConfig.transformTicks);
        } else if (data.getForm() == FormState.ULTRAMAN) {
            change(player, data, FormState.REVERTING, ModConfig.transformTicks);
        }
    }

    public static void tick(EntityPlayer player) {
        HayataData data = HayataData.get(player);
        if (data == null || !player.isEntityAlive()) {
            return;
        }
        FormState form = data.getForm();
        if (form != FormState.TRANSFORMING && form != FormState.REVERTING) {
            return;
        }
        int remaining = data.getTransitionTicks() - 1;
        if (remaining > 0) {
            data.setState(form, remaining);
        } else {
            FormState next = form == FormState.TRANSFORMING ? FormState.ULTRAMAN : FormState.HAYATA;
            change(player, data, next, 0);
        }
    }

    public static void cancelTransition(HayataData data) {
        if (data.getForm() == FormState.TRANSFORMING) {
            data.setState(FormState.HAYATA, 0);
        } else if (data.getForm() == FormState.REVERTING) {
            data.setState(FormState.ULTRAMAN, 0);
        }
    }

    private static void change(EntityPlayer player, HayataData data, FormState form, int ticks) {
        data.setState(form, ticks);
        NetworkHandler.broadcastState(player);
        player.addChatMessage(new ChatComponentTranslation(
            "message.ultramanhayata.form." + form.name().toLowerCase(java.util.Locale.ROOT)));
    }
}
