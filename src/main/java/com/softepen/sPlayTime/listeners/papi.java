package com.softepen.sPlayTime.listeners;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.*;

import static com.softepen.sPlayTime.sPlaytime.plugin;

public class papi extends PlaceholderExpansion {
    @NotNull
    @Override
    public String getIdentifier() {
        return "splaytime";
    }

    @NotNull
    @Override
    public String getAuthor() {
        return String.join(", ", plugin.getDescription().getAuthors());
    }

    @NotNull
    @Override
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {

        if (player == null) if (!params.equalsIgnoreCase("duration")) return null;

        if (params.equalsIgnoreCase("duration")) {

        }

        if (params.startsWith("top_")) {
            String[] paramsList = params.split("_");

            if (paramsList.length < 4) return "Invalid placeholder format";

            try {
                int rank = Integer.parseInt(paramsList[2]);

                Map.Entry<String, Double> data = getPlayerAtRank(rank);
                if (data == null) return "No data for rank " + rank;

                return switch (paramsList[3].toLowerCase()) {
                    case "duration" -> String.format("%.2f", data.getValue());
                    case "name" -> data.getKey();
                    default -> "Invalid parameter: " + paramsList[3];
                };
            } catch (NumberFormatException e) {
                return "Invalid rank: " + paramsList[2];
            }
        }

        return null;
    }

    private Map.Entry<String, Double> getPlayerAtRank(int rank) {
        Map<String, Double> playerData = new HashMap<>();
        playerData.put("Niuren_", 125.5);
        playerData.put("ExamplePlayer", 87.25);
        playerData.put("AnotherPlayer", 102.0);

        List<Map.Entry<String, Double>> sortedPlayers = new ArrayList<>(playerData.entrySet());
        sortedPlayers.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        if (rank <= 0 || rank > sortedPlayers.size()) return null;

        return sortedPlayers.get(rank - 1);
    }
}
