package dev.jjk.breweryfragments.recipe;
import java.util.List;
public record RecipePool<T>(List<T> allAllowed, List<T> preferred) {}
