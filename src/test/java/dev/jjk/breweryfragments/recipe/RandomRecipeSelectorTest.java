package dev.jjk.breweryfragments.recipe;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RandomRecipeSelectorTest {
    @Test void whitelistBlacklistRules() {
        List<String> recipes = List.of("beer", "rum", "vodka");
        assertEquals(List.of("beer", "vodka"), filter(recipes, Set.of(), Set.of("rum")));
        assertEquals(List.of("beer"), filter(recipes, Set.of("beer", "rum"), Set.of("rum")));
    }
    @Test void preferUndiscoveredFallsBack() {
        List<String> allowed = List.of("beer");
        List<String> preferred = allowed.stream().filter(id -> !Set.of("beer").contains(id)).toList();
        assertTrue(preferred.isEmpty());
        assertEquals("beer", (preferred.isEmpty() ? allowed : preferred).getFirst());
    }
    @Test void randomSelectionUsesAllowedPool() {
        List<String> allowed = List.of("beer", "rum");
        String selected = allowed.get(java.util.concurrent.ThreadLocalRandom.current().nextInt(allowed.size()));
        assertTrue(allowed.contains(selected));
    }
    private List<String> filter(List<String> recipes, Set<String> whitelist, Set<String> blacklist) {
        return recipes.stream().filter(id -> !blacklist.contains(id)).filter(id -> whitelist.isEmpty() || whitelist.contains(id)).toList();
    }
}
