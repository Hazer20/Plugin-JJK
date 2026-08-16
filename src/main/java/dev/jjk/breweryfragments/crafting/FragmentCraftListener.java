package dev.jjk.breweryfragments.crafting;

import com.dre.brewery.recipe.BRecipe;
import dev.jjk.breweryfragments.brewery.BreweryXIntegration;
import dev.jjk.breweryfragments.config.ConfigManager;
import dev.jjk.breweryfragments.config.MessageManager;
import dev.jjk.breweryfragments.recipe.PhysicalRecipeFactory;
import dev.jjk.breweryfragments.recipe.RandomRecipeService;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;

public final class FragmentCraftListener implements Listener {
    private final FragmentCraftingManager crafting; private final RandomRecipeService<BRecipe> random; private final BreweryXIntegration breweryX; private final PhysicalRecipeFactory physical; private final MessageManager messages; private final ConfigManager config;
    public FragmentCraftListener(FragmentCraftingManager crafting, RandomRecipeService<BRecipe> random, BreweryXIntegration breweryX, PhysicalRecipeFactory physical, MessageManager messages, ConfigManager config) { this.crafting = crafting; this.random = random; this.breweryX = breweryX; this.physical = physical; this.messages = messages; this.config = config; }
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPrepare(PrepareItemCraftEvent event) { event.getInventory().setResult(crafting.matches(event.getInventory()) ? crafting.preview() : null); }
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCraft(CraftItemEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        CraftingInventory inv = event.getInventory();
        if (!crafting.matches(inv)) return;
        var selected = random.choose(player);
        if (selected.isEmpty()) { event.setCancelled(true); messages.sendNoRecipes(player); return; }
        String id = breweryX.id(selected.get());
        ItemStack result = physical.createCompletedRecipe(id);
        inv.setResult(result);
        event.setCurrentItem(result);
        messages.sendCrafted(player, id);
        var effects = config.config().effects();
        player.playSound(player.getLocation(), effects.sound(), 1.0f, 1.0f);
        if (effects.particles()) player.spawnParticle(Particle.HAPPY_VILLAGER, player.getLocation().add(0, 1.0, 0), 12, 0.4, 0.5, 0.4, 0.0);
    }
}
