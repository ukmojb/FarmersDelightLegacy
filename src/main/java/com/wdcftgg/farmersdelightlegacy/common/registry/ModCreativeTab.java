package com.wdcftgg.farmersdelightlegacy.common.registry;

import com.wdcftgg.farmersdelightlegacy.FarmersDelightLegacy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.io.File;

public final class ModCreativeTab {

    private static boolean useTomatoIcon = true;

    public static final CreativeTabs TAB = new CreativeTabs(FarmersDelightLegacy.MOD_ID) {
        @Override
        @SideOnly(Side.CLIENT)
        public ItemStack createIcon() {
            return useTomatoIcon ? new ItemStack(ModItems.TOMATO) : new ItemStack(ModBlocks.STOVE);
        }
    };

    private ModCreativeTab() {
    }

    public static void loadIconConfig(File configDirectory) {
        Configuration config = new Configuration(new File(configDirectory, "farmersdelight-creative-tab.cfg"));
        useTomatoIcon = config.getBoolean("useTomatoIcon", "client", true,
                "创造模式物品栏图标：true 使用番茄，false 使用炉灶。修改后重启客户端生效。\n"
                        + "The tomato was actually the first thing I made for the mod, so I just kept it as the icon. Hehe!");
        config.save();
    }
}

