package dev.jjk.breweryfragments.integration;

import dev.jsinco.recipes.BreweryRecipes;
import dev.jsinco.recipes.recipe.BreweryRecipe;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public final class BreweryRecipesIntegration {
    public Collection<BreweryRecipe> recipes() { return BreweryRecipes.Companion.getBrewingIntegration().allRecipes(); }
    public Optional<BreweryRecipe> recipe(String id) { return Optional.ofNullable(BreweryRecipes.Companion.getBrewingIntegration().getRecipe(id)); }
    public boolean isDiscovered(UUID playerUuid, String recipeId) { return BreweryRecipes.Companion.getRecipeViewManager().contains(playerUuid, recipeId); }
    public ItemStack completedRecipeItem(String recipeId) {
        BreweryRecipe recipe = recipe(recipeId).orElseThrow(() -> new IllegalArgumentException("Unknown BreweryRecipes recipe: " + recipeId));
        return recipe.lootItem(new ItemStack(Material.PAPER));
    }
    public String displayName(String recipeId) { return recipeId; }
    public Collection<String> recipeIds() { return recipes().stream().map(BreweryRecipe::getIdentifier).sorted(String.CASE_INSENSITIVE_ORDER).toList(); }
    public void warmPlayer(Player player) { BreweryRecipes.Companion.getRecipeViewManager().initiateCacheFor(player.getUniqueId()); }
}
