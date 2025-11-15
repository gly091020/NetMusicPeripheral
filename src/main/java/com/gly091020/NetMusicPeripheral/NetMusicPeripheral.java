package com.gly091020.NetMusicPeripheral;

import com.github.tartaricacid.netmusic.tileentity.TileEntityMusicPlayer;
import com.gly091020.NetMusicPeripheral.peripheral.PlayerPeripheral;
import com.mojang.logging.LogUtils;
import dan200.computercraft.impl.Peripherals;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(NetMusicPeripheral.ModID)
@SuppressWarnings("all")
public class NetMusicPeripheral {
    // 网络音乐机狂热者
    public static final String ModID = "netmusicperipheral";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final boolean hasNetMusicList = ModList.get().isLoaded("net_music_list");

    public NetMusicPeripheral(){
        Peripherals.register((level,pos,direction) -> {
            if(level.getBlockEntity(pos) instanceof TileEntityMusicPlayer player){
                return LazyOptional.of(() -> new PlayerPeripheral(player));
            }
            return LazyOptional.empty();
        });
    }
}
