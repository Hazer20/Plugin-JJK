package dev.jjk.breweryfragments.recipe;

import dev.jjk.breweryfragments.integration.BreweryRecipesIntegration;
import org.bukkit.inventory.ItemStack;

public final class PhysicalRecipeFactory {
    private final BreweryRecipesIntegration integration;
    public PhysicalRecipeFactory(BreweryRecipesIntegration integration) { this.integration = integration; }
    public ItemStack createCompletedRecipe(String recipeId) { return integration.completedRecipeItem(recipeId); }
}
