package com.gly091020.NetMusicPeripheral.peripheral;

import com.github.tartaricacid.netmusic.tileentity.TileEntityMusicPlayer;
import dan200.computercraft.api.peripheral.IComputerAccess;
import dan200.computercraft.api.peripheral.IPeripheral;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PlayerPeripheral extends PlayerMethods implements IPeripheral {
    private final TileEntityMusicPlayer player;
    @Nullable
    private IComputerAccess computerAccess;

    public PlayerPeripheral(TileEntityMusicPlayer player) {
        super(player);
        this.player = player;
    }
    @Override
    public @NotNull String getType() {
        return "net_music_player";
    }

    @Override
    public void attach(@NotNull IComputerAccess computer) {
        computerAccess = computer;
        this.setComputerAccess(computerAccess);
    }

    @Override
    public void detach(@NotNull IComputerAccess computer) {
        if(computerAccess == computer){
            computerAccess = null;
        }
        this.setComputerAccess(computerAccess);
    }

    @Override
    public boolean equals(@Nullable IPeripheral iPeripheral) {
        return iPeripheral == this || (
                iPeripheral instanceof PlayerPeripheral p1 && p1.player == player);
    }
}
