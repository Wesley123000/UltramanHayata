package com.example.ultramanhayata.item;

import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public final class ModItems {

    public static final CreativeTabs TAB = new CreativeTabs("ultramanhayata") {
        @Override
        @SideOnly(Side.CLIENT)
        public Item getTabIconItem() {
            return betaCapsule;
        }
    };

    public static Item betaCapsule;

    private ModItems() {
    }

    public static void register() {
        betaCapsule = new ItemBetaCapsule();
        GameRegistry.registerItem(betaCapsule, "beta_capsule");
    }
}
