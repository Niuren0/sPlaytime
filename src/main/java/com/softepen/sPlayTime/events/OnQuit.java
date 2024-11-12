package com.softepen.sPlayTime.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import static com.softepen.sPlayTime.sPlaytime.dataManager;
import static com.softepen.sPlayTime.sPlaytime.joinTimes;

public class OnQuit implements Listener {
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();

        long joinTime = joinTimes.getOrDefault(player, System.currentTimeMillis());
        long sessionTime = System.currentTimeMillis() - joinTime;

        long totalTime = dataManager.getLong(player.getName(), 0L) + sessionTime;

        dataManager.set(player.getName(), totalTime);
        dataManager.saveConfig();

        joinTimes.remove(player);
    }
}
