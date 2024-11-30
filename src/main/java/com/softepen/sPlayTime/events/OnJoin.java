package com.softepen.sPlayTime.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import static com.softepen.sPlayTime.sPlaytime.dataManager;
import static com.softepen.sPlayTime.sPlaytime.playtimes;

public class OnJoin implements Listener {
    @EventHandler
    public void onPlayerQuit(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        String playerName = player.getName();

        Long playtime = dataManager.getLong(playerName, 0L);

        playtimes.put(player, playtime);
    }
}
