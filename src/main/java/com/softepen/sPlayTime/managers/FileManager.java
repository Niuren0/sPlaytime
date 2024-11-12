package com.softepen.sPlayTime.managers;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

import static com.softepen.sPlayTime.sPlaytime.plugin;

public class FileManager {

    private final String file;
    private FileConfiguration config;
    private File configFile;

    public FileManager(String file) {
        this.file = file;
    }

    public void loadConfig() {
        configFile = new File(plugin.getDataFolder(), file);
        if (!configFile.exists()) {
            plugin.saveResource(file, false);
        }
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public String getPrefixString(String path) {
        String str = Objects.requireNonNull(config.getString(path)).replace("{prefix}", Objects.requireNonNull(config.getString("messages.prefix")));
        return ChatColor.translateAlternateColorCodes('&', str);
    }
    public Long getLong(String path, Long def) {
        return config.getLong(path, def);
    }

    public void reloadConfig() {
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public void set(String target, Object value) {
        config.set(target, value);
        try {
            config.save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("An error occurred when saving " + configFile.getName() + ": " + e);
        }
    }

    public void saveConfig() {
        try {
            config.save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("An error occurred when saving data file: " + e);
        }
    }
}

