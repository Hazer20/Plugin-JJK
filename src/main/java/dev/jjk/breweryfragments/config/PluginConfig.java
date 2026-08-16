package dev.jjk.breweryfragments.config;

import org.bukkit.Material;
import org.bukkit.Sound;

import java.util.List;
import java.util.Set;

public record PluginConfig(
        Fragment fragment,
        Drops drops,
        Crafting crafting,
        Recipes recipes,
        Messages messages,
        Effects effects
) {
    public record Fragment(Material material, String name, List<String> lore, int required) {}
    public record Drops(boolean enabled, boolean requirePlayerKill, int amount) {}
    public record Crafting(Material bottleMaterial) {}
    public record Recipes(boolean preferUndiscoveredRecipes, Set<String> blacklist, Set<String> whitelist) {}
    public record Messages(List<String> recipeCrafted, List<String> noRecipes) {}
    public record Effects(Sound sound, boolean particles) {}
}
