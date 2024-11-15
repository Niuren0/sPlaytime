package com.softepen.sPlayTime.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlaytimeCommandTabComplete implements TabCompleter {
    @Override
    public List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        List<String> COMMANDS = new ArrayList<>();

        if (args.length == 1) {
            if (commandSender.hasPermission("splaytime.command.reset") || commandSender.hasPermission("splaytime.command.*") ||commandSender.hasPermission("splaytime.*")) {
                COMMANDS.add("reset");
            }

            if (commandSender.hasPermission("splaytime.command.pt.others") || commandSender.hasPermission("splaytime.command.*") ||commandSender.hasPermission("splaytime.*")) {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    COMMANDS.add(player.getName());
                }
            }

        } else if (args.length == 2) {
            if (Objects.equals(args[1], "reset")) return null;
        }

        StringUtil.copyPartialMatches(args[0], COMMANDS, completions);
        return completions;
    }
}
