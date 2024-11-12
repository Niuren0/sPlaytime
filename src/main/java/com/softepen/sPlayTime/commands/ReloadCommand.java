package com.softepen.sPlayTime.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import static com.softepen.sPlayTime.sPlaytime.configManager;

public class ReloadCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (commandSender.hasPermission("splaytime.command.reload") || commandSender.hasPermission("splaytime.command.*") ||commandSender.hasPermission("splaytime.*")) {
            configManager.reloadConfig();

            commandSender.sendMessage(configManager.getPrefixString("messages.reloaded"));
        } else commandSender.sendMessage(configManager.getPrefixString("messages.noPerm"));

        return true;
    }
}
