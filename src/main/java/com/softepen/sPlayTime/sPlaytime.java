package com.softepen.sPlayTime;

import com.softepen.sPlayTime.commands.PlaytimeCommand;
import com.softepen.sPlayTime.commands.PlaytimeCommandTabComplete;
import com.softepen.sPlayTime.commands.ReloadCommand;
import com.softepen.sPlayTime.managers.FileManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import com.softepen.sPlayTime.events.*;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public final class sPlaytime extends JavaPlugin {
    public static sPlaytime plugin;
    public static FileManager configManager;
    public static FileManager dataManager;
    public static HashMap<Player, Long> playtimes = new HashMap<>();

    @Override
    public void onEnable() {
        plugin = this;

        configManager = new FileManager("config.yml");
        configManager.loadConfig();

        dataManager = new FileManager("data.yml");
        dataManager.loadConfig();

        Objects.requireNonNull(getCommand("playtime")).setExecutor(new PlaytimeCommand());
        Objects.requireNonNull(getCommand("splaytime")).setExecutor(new PlaytimeCommand());
        Objects.requireNonNull(getCommand("pt")).setExecutor(new PlaytimeCommand());
        Objects.requireNonNull(getCommand("spt")).setExecutor(new PlaytimeCommand());
        Objects.requireNonNull(getCommand("splaytime-reload")).setExecutor(new ReloadCommand());

        Objects.requireNonNull(getCommand("playtime")).setTabCompleter(new PlaytimeCommandTabComplete());
        Objects.requireNonNull(getCommand("splaytime")).setTabCompleter(new PlaytimeCommandTabComplete());
        Objects.requireNonNull(getCommand("pt")).setTabCompleter(new PlaytimeCommandTabComplete());
        Objects.requireNonNull(getCommand("spt")).setTabCompleter(new PlaytimeCommandTabComplete());

        getServer().getPluginManager().registerEvents(new OnJoin(), this);
        getServer().getPluginManager().registerEvents(new OnQuit(), this);

        List<String> lines = List.of(
                "&c-=-=-=-=-=-=-=-=-= &6sPlaytime Plugin &c-=-=-=-=-=-=-=-=-=",
                "&aThe sPlaytime plugin has been successfully enabled!",
                "&aFor support, visit: &6www.softepen.com",
                "&c-=-=-=-=-=-=-=-=-=-= &6Softepen &c-=-=-=-=-=-=-=-=-=-=-=-="
        );
        for (String line : lines) {
            this.getServer().getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', line));
        }

        int delay = 20 * 5; // every 5 seconds

        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                playtimes.put(player, playtimes.get(player) + 5000);
            }
        }, delay, delay);
    }

    @Override
    public void onDisable() {
        List<String> lines = List.of(
                "&c-=-=-=-=-=-=-= &6sPlaytime Plugin &c-=-=-=-=",
                "&aAn error occurred in the plugin.",
                "&aFor support, visit www.Softepen.com",
                "&c-=-=-=-=-=-=-= &6Softepen &c-=-=-=-=-=-=-=-=");
        for (String line : lines) {
            this.getServer().getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', line));
        }
    }
}
