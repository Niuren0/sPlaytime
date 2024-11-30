package com.softepen.sPlayTime.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static com.softepen.sPlayTime.sPlaytime.*;

public class ResetCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (!commandSender.hasPermission("splaytime.command.reset") &&
                !commandSender.hasPermission("splaytime.command.*") &&
                !commandSender.hasPermission("splaytime.*")) {
            commandSender.sendMessage(configManager.getPrefixString("messages.noPerm"));
            return true;
        }

        String playerName = args[1];

        Player player = Bukkit.getPlayer(playerName);

        if (player != null && player.isOnline()) {
            playtimes.put(player, 0L);
        } else {
            dataManager.set(playerName, 0);
        }

        commandSender.sendMessage(configManager.getPrefixString("messages.resetSuccess").replace("{player}", playerName));

        return true;
    }
}
