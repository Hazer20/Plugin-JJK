package dev.jjk.breweryfragments.command;

import dev.jjk.breweryfragments.brewery.BreweryXIntegration;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.List;

public final class BreweryFragmentsTabCompleter implements TabCompleter {
    private final BreweryXIntegration breweryX;
    public BreweryFragmentsTabCompleter(BreweryXIntegration breweryX) { this.breweryX = breweryX; }
    @Override public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) return filter(List.of("reload", "give", "recipe"), args[0]);
        if (args.length == 2 && (args[0].equalsIgnoreCase("give") || args[0].equalsIgnoreCase("recipe"))) return filter(Bukkit.getOnlinePlayers().stream().map(Player -> Player.getName()).toList(), args[1]);
        if (args.length == 3 && args[0].equalsIgnoreCase("recipe")) return filter(breweryX.recipes().stream().map(breweryX::id).toList(), args[2]);
        return List.of();
    }
    private List<String> filter(List<String> values, String prefix) { return values.stream().filter(s -> s.regionMatches(true, 0, prefix, 0, prefix.length())).toList(); }
}
