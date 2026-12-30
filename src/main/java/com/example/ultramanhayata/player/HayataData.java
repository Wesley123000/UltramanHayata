package com.example.ultramanhayata.player;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.common.IExtendedEntityProperties;

public class HayataData implements IExtendedEntityProperties {

    public static final String KEY = "ultramanhayata_data";

    private FormState form = FormState.HAYATA;
    private int transitionTicks;

    public static HayataData get(EntityPlayer player) {
        return (HayataData) player.getExtendedProperties(KEY);
    }

    public FormState getForm() {
        return form;
    }

    public int getTransitionTicks() {
        return transitionTicks;
    }

    public void setState(FormState newForm, int ticks) {
        form = newForm;
        transitionTicks = ticks;
    }

    @Override
    public void saveNBTData(NBTTagCompound compound) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setString("form", form.name());
        compound.setTag(KEY, tag);
    }

    @Override
    public void loadNBTData(NBTTagCompound compound) {
        String saved = compound.getCompoundTag(KEY).getString("form");
        // An interrupted transition returns to the form it started from.
        boolean ultraman = FormState.ULTRAMAN.name().equals(saved)
            || FormState.REVERTING.name().equals(saved);
        setState(ultraman ? FormState.ULTRAMAN : FormState.HAYATA, 0);
    }

    @Override
    public void init(Entity entity, World world) {
    }
}
