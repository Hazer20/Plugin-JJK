package dev.jjk.breweryfragments.fragment;

import dev.jjk.breweryfragments.config.ConfigManager;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public final class FragmentItemFactory {
    private final ConfigManager config; private final NamespacedKey itemTypeKey; private final MiniMessage mini = MiniMessage.miniMessage();
    public FragmentItemFactory(ConfigManager config, NamespacedKey itemTypeKey) { this.config = config; this.itemTypeKey = itemTypeKey; }
    public ItemStack create(int amount) {
        ItemStack item = new ItemStack(config.config().fragment().material(), amount);
        item.editMeta(meta -> {
            meta.displayName(mini.deserialize(config.config().fragment().name()));
            meta.lore(config.config().fragment().lore().stream().map(mini::deserialize).toList());
            meta.getPersistentDataContainer().set(itemTypeKey, PersistentDataType.STRING, FragmentValidator.ITEM_TYPE_FRAGMENT);
        });
        return item;
    }
}
