package dev.jjk.breweryfragments.config;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public final class ConfigManager {
    private final JavaPlugin plugin;
    private PluginConfig config;

    public ConfigManager(JavaPlugin plugin) { this.plugin = plugin; }
    public void reload() { plugin.saveDefaultConfig(); plugin.reloadConfig(); config = parse(plugin.getConfig()); }
    public PluginConfig config() { return config; }

    public static PluginConfig parse(FileConfiguration cfg) {
        Material fragmentMaterial = material(cfg.getString("fragment.material"), Material.PAPER);
        Material bottle = material(cfg.getString("crafting.bottle-material"), Material.GLASS_BOTTLE);
        Sound sound = sound(cfg.getString("effects.recipe-crafted.sound"), Sound.ENTITY_PLAYER_LEVELUP);
        return new PluginConfig(
                new PluginConfig.Fragment(fragmentMaterial, cfg.getString("fragment.name", "<gold>Фрагмент рецепта"), cfg.getStringList("fragment.lore"), Math.max(1, cfg.getInt("fragment.required", 8))),
                new PluginConfig.Drops(cfg.getBoolean("drops.enabled", true), cfg.getBoolean("drops.require-player-kill", true), Math.max(1, cfg.getInt("drops.amount", 1))),
                new PluginConfig.Crafting(bottle),
                new PluginConfig.Recipes(cfg.getBoolean("recipes.prefer-undiscovered-recipes", false), ids(cfg, "recipes.blacklist"), ids(cfg, "recipes.whitelist")),
                new PluginConfig.Messages(cfg.getStringList("messages.recipe-crafted"), cfg.getStringList("messages.no-recipes")),
                new PluginConfig.Effects(sound, cfg.getBoolean("effects.recipe-crafted.particles", true))
        );
    }

    private static Set<String> ids(FileConfiguration cfg, String path) {
        return cfg.getStringList(path).stream().map(s -> s.toLowerCase(Locale.ROOT)).collect(Collectors.toUnmodifiableSet());
    }
    private static Material material(String raw, Material def) { Material m = raw == null ? null : Material.matchMaterial(raw); return m == null ? def : m; }
    private static Sound sound(String raw, Sound def) { try { return raw == null ? def : Sound.valueOf(raw); } catch (IllegalArgumentException ex) { return def; } }
}
