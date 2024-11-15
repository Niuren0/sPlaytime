package com.softepen.sPlayTime.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static com.softepen.sPlayTime.sPlaytime.*;

public class PlaytimeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        String name;

        if (args.length == 0) {
            if (commandSender instanceof Player) {
                if (commandSender.hasPermission("splaytime.command.pt") || commandSender.hasPermission("splaytime.command.*") ||commandSender.hasPermission("splaytime.*")) {
                    name = commandSender.getName();
                } else {
                    commandSender.sendMessage(configManager.getPrefixString("messages.noPerm"));
                    return true;
                }
            } else {
                commandSender.sendMessage(configManager.getPrefixString("messages.onlyPlayers"));
                return true;
            }
        } else if (args.length >= 2) {
            new ResetCommand().onCommand(commandSender, command, s, args);
            return true;
        } else {
            if (commandSender.hasPermission("splaytime.command.pt.others") || commandSender.hasPermission("splaytime.command.*") ||commandSender.hasPermission("splaytime.*")) {
                name = args[0];
            } else {
                commandSender.sendMessage(configManager.getPrefixString("messages.noPerm"));
                return true;
            }
        }

        long sessionTime = 0;

        Player player = Bukkit.getPlayer(name);
        if (player != null && player.isOnline()) {
            long joinTime = joinTimes.getOrDefault(player, System.currentTimeMillis());
            sessionTime = System.currentTimeMillis() - joinTime;
        }

        long totalTime = dataManager.getLong(name, 0L) + sessionTime;

        String playTimeMessage = configManager.getPrefixString("messages.playTime");

        String finalMessage = playTimeMessage
            .replace("{player}", name)
            .replace("{years}", String.valueOf(totalTime / (365L * 24 * 3600000)))
            .replace("{months}", String.valueOf((totalTime % (365L * 24 * 3600000)) / (30L * 24 * 3600000)))
            .replace("{weeks}", String.valueOf((totalTime % (30L * 24 * 3600000)) / (7L * 24 * 3600000)))
            .replace("{days}", String.valueOf((totalTime % (7L * 24 * 3600000)) / (24 * 3600000)))
            .replace("{hours}", String.format("%02d", (totalTime % (24 * 3600000)) / 3600000))
            .replace("{minutes}", String.format("%02d", (totalTime % 3600000) / 60000))
            .replace("{seconds}", String.format("%02d", (totalTime % 60000) / 1000));

        commandSender.sendMessage(finalMessage);

        return true;
    }
}
