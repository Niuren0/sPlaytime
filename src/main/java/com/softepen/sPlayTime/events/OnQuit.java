package com.softepen.sPlayTime.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import static com.softepen.sPlayTime.sPlaytime.dataManager;
import static com.softepen.sPlayTime.sPlaytime.playtimes;

public class OnQuit implements Listener {
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        String playerName = player.getName();

        dataManager.set(playerName, playtimes.get(player).toString());
        dataManager.saveConfig();

        playtimes.remove(player);
    }
}
