package dev.jjk.breweryfragments.brewery;

import java.util.Collection;
import java.util.Optional;

public interface BreweryRecipeProvider<T> {
    Collection<T> recipes();
    Optional<T> recipe(String id);
    String id(T recipe);
}
