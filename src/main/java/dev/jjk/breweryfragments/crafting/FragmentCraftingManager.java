package dev.jjk.breweryfragments.crafting;

import dev.jjk.breweryfragments.config.ConfigManager;
import dev.jjk.breweryfragments.fragment.FragmentValidator;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;

public final class FragmentCraftingManager {
    private final ConfigManager config; private final FragmentValidator validator; private final ItemStack preview;
    public FragmentCraftingManager(ConfigManager config, FragmentValidator validator, ItemStack preview) { this.config = config; this.validator = validator; this.preview = preview; }
    public ShapedRecipe recipe(NamespacedKey key) {
        ShapedRecipe r = new ShapedRecipe(key, preview.clone()); r.shape("FFF", "FBF", "FFF");
        r.setIngredient('F', config.config().fragment().material()); r.setIngredient('B', config.config().crafting().bottleMaterial()); return r;
    }
    public boolean matches(CraftingInventory inv) { return matches(inv.getMatrix()); }
    public boolean matches(ItemStack[] matrix) {
        if (matrix == null || matrix.length < 9) return false;
        for (int i = 0; i < 9; i++) {
            ItemStack item = matrix[i];
            if (i == 4) { if (item == null || item.getType() != config.config().crafting().bottleMaterial()) return false; }
            else if (!validator.isFragment(item)) return false;
        }
        return true;
    }
    public ItemStack preview() { return preview.clone(); }
}
