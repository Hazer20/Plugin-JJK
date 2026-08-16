package dev.jjk.breweryfragments.fragment;

import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public final class FragmentValidator {
    public static final String ITEM_TYPE_FRAGMENT = "recipe_fragment";
    private final NamespacedKey itemTypeKey;
    public FragmentValidator(NamespacedKey itemTypeKey) { this.itemTypeKey = itemTypeKey; }
    public boolean isFragment(ItemStack item) {
        return item != null && item.hasItemMeta() && ITEM_TYPE_FRAGMENT.equals(item.getItemMeta().getPersistentDataContainer().get(itemTypeKey, PersistentDataType.STRING));
    }
}
