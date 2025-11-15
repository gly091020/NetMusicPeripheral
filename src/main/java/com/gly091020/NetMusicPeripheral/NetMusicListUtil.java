package com.gly091020.NetMusicPeripheral;

import com.gly091020.NetMusicList;
import com.gly091020.item.NetMusicListItem;
import com.gly091020.util.PlayMode;
import dan200.computercraft.api.lua.LuaException;
import net.minecraft.world.item.ItemStack;

public class NetMusicListUtil {
    public static void setIndex(ItemStack stack, int i){
        if(stack.is(NetMusicList.MUSIC_LIST_ITEM.get())){
            NetMusicListItem.setSongIndex(stack, i);
        }
    }

    public static int getIndex(ItemStack stack){
        if(stack.is(NetMusicList.MUSIC_LIST_ITEM.get())){
            return NetMusicListItem.getSongIndex(stack);
        }
        return -1;
    }

    public static int getCount(ItemStack stack){
        return NetMusicListItem.getSongInfoList(stack).size();
    }

    public static void setPlayMode(ItemStack stack, String mode) throws LuaException {
        try{
            if(stack.is(NetMusicList.MUSIC_LIST_ITEM.get())){
                NetMusicListItem.setPlayMode(stack, PlayMode.valueOf(mode));
            }
        }catch (Exception e){throw new LuaException("Bad mode name");}
    }
}
