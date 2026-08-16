package dev.jjk.breweryfragments.brewery;

import com.dre.brewery.recipe.BRecipe;

import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;

public final class BreweryXIntegration implements BreweryRecipeProvider<BRecipe> {
    @Override public Collection<BRecipe> recipes() { return BRecipe.getRecipes().stream().sorted(Comparator.comparing(this::id, String.CASE_INSENSITIVE_ORDER)).toList(); }
    @Override public Optional<BRecipe> recipe(String id) { return recipes().stream().filter(r -> id(r).equalsIgnoreCase(id)).findFirst(); }
    @Override public String id(BRecipe recipe) { return recipe.getId(); }
}
