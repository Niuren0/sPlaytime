package com.softepen.sPlayTime.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import static com.softepen.sPlayTime.sPlaytime.joinTimes;

public class OnJoin implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        joinTimes.put(player, System.currentTimeMillis());
    }
}
