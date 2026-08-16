package dev.jjk.breweryfragments;

import com.dre.brewery.recipe.BRecipe;
import dev.jjk.breweryfragments.brewery.BreweryXIntegration;
import dev.jjk.breweryfragments.command.BreweryFragmentsCommand;
import dev.jjk.breweryfragments.command.BreweryFragmentsTabCompleter;
import dev.jjk.breweryfragments.config.ConfigManager;
import dev.jjk.breweryfragments.config.MessageManager;
import dev.jjk.breweryfragments.crafting.FragmentCraftListener;
import dev.jjk.breweryfragments.crafting.FragmentCraftingManager;
import dev.jjk.breweryfragments.fragment.FragmentDropListener;
import dev.jjk.breweryfragments.fragment.FragmentItemFactory;
import dev.jjk.breweryfragments.fragment.FragmentValidator;
import dev.jjk.breweryfragments.integration.BreweryRecipesIntegration;
import dev.jjk.breweryfragments.recipe.PhysicalRecipeFactory;
import dev.jjk.breweryfragments.recipe.RandomRecipeService;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public final class BreweryFragmentsPlugin extends JavaPlugin {
    @Override public void onEnable() {
        ConfigManager config = new ConfigManager(this); config.reload();
        NamespacedKey itemTypeKey = new NamespacedKey(this, "item_type");
        FragmentValidator validator = new FragmentValidator(itemTypeKey);
        FragmentItemFactory fragmentFactory = new FragmentItemFactory(config, itemTypeKey);
        BreweryXIntegration breweryX = new BreweryXIntegration();
        BreweryRecipesIntegration breweryRecipes = new BreweryRecipesIntegration();
        RandomRecipeService<BRecipe> random = new RandomRecipeService<>(breweryX, breweryRecipes, config);
        PhysicalRecipeFactory physical = new PhysicalRecipeFactory(breweryRecipes);
        MessageManager messages = new MessageManager(config);
        ItemStack preview = new ItemStack(Material.PAPER);
        preview.editMeta(meta -> {
            meta.displayName(Component.text("Random BreweryRecipes Completed Recipe", NamedTextColor.GOLD));
            meta.getPersistentDataContainer().set(new NamespacedKey(this, "craft_preview"), PersistentDataType.BYTE, (byte) 1);
        });
        FragmentCraftingManager crafting = new FragmentCraftingManager(config, validator, preview);
        Bukkit.addRecipe(crafting.recipe(new NamespacedKey(this, "completed_brewery_recipe")));
        Bukkit.getPluginManager().registerEvents(new FragmentDropListener(config, fragmentFactory), this);
        Bukkit.getPluginManager().registerEvents(new FragmentCraftListener(crafting, random, breweryX, physical, messages, config), this);
        PluginCommand command = getCommand("breweryfragments");
        if (command != null) { command.setExecutor(new BreweryFragmentsCommand(config, fragmentFactory, random, breweryX, physical)); command.setTabCompleter(new BreweryFragmentsTabCompleter(breweryX)); }
        getLogger().info("Enabled for Paper 1.21.11 with BreweryX/BreweryRecipes API integration. Reflection used: NO");
    }
}
