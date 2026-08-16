package dev.jjk.breweryfragments.fragment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FragmentMarkerTest {
    @Test void markerValueIsStable() { assertEquals("recipe_fragment", FragmentValidator.ITEM_TYPE_FRAGMENT); }
}
