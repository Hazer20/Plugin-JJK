package dev.jjk.breweryfragments.recipe;

import dev.jjk.breweryfragments.brewery.BreweryRecipeProvider;
import dev.jjk.breweryfragments.config.ConfigManager;
import dev.jjk.breweryfragments.integration.BreweryRecipesIntegration;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

public final class RandomRecipeService<T> {
    private final BreweryRecipeProvider<T> provider;
    private final BreweryRecipesIntegration breweryRecipes;
    private final ConfigManager config;
    public RandomRecipeService(BreweryRecipeProvider<T> provider, BreweryRecipesIntegration breweryRecipes, ConfigManager config) { this.provider = provider; this.breweryRecipes = breweryRecipes; this.config = config; }
    public Optional<T> choose(Player player) {
        RecipePool<T> pool = pool(player);
        List<T> preferred = pool.preferred().isEmpty() ? pool.allAllowed() : pool.preferred();
        if (preferred.isEmpty()) return Optional.empty();
        return Optional.of(preferred.get(ThreadLocalRandom.current().nextInt(preferred.size())));
    }
    public RecipePool<T> pool(Player player) {
        var cfg = config.config().recipes();
        List<T> allowed = provider.recipes().stream().filter(recipe -> {
            String id = provider.id(recipe).toLowerCase(Locale.ROOT);
            if (cfg.blacklist().contains(id)) return false;
            return cfg.whitelist().isEmpty() || cfg.whitelist().contains(id);
        }).toList();
        if (!cfg.preferUndiscoveredRecipes() || player == null) return new RecipePool<>(allowed, List.of());
        List<T> undiscovered = allowed.stream().filter(r -> !breweryRecipes.isDiscovered(player.getUniqueId(), provider.id(r))).toList();
        return new RecipePool<>(allowed, undiscovered);
    }
}
