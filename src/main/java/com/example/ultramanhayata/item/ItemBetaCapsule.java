package com.example.ultramanhayata.item;

import com.example.ultramanhayata.player.TransformationManager;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemBetaCapsule extends Item {

    public ItemBetaCapsule() {
        setUnlocalizedName("ultramanhayata.beta_capsule");
        setTextureName("ultramanhayata:beta_capsule");
        setMaxStackSize(1);
        setCreativeTab(ModItems.TAB);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            TransformationManager.toggle(player);
        }
        return stack;
    }
}
