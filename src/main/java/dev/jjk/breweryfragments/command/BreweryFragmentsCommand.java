package dev.jjk.breweryfragments.command;

import com.dre.brewery.recipe.BRecipe;
import dev.jjk.breweryfragments.brewery.BreweryXIntegration;
import dev.jjk.breweryfragments.config.ConfigManager;
import dev.jjk.breweryfragments.fragment.FragmentItemFactory;
import dev.jjk.breweryfragments.recipe.PhysicalRecipeFactory;
import dev.jjk.breweryfragments.recipe.RandomRecipeService;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class BreweryFragmentsCommand implements CommandExecutor {
    private final ConfigManager config; private final FragmentItemFactory fragments; private final RandomRecipeService<BRecipe> random; private final BreweryXIntegration breweryX; private final PhysicalRecipeFactory physical;
    public BreweryFragmentsCommand(ConfigManager config, FragmentItemFactory fragments, RandomRecipeService<BRecipe> random, BreweryXIntegration breweryX, PhysicalRecipeFactory physical) { this.config = config; this.fragments = fragments; this.random = random; this.breweryX = breweryX; this.physical = physical; }
    @Override public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) return false;
        switch (args[0].toLowerCase()) {
            case "reload" -> { if (!sender.hasPermission("breweryfragments.admin.reload")) return noPerm(sender); config.reload(); sender.sendMessage("BreweryFragments reloaded."); return true; }
            case "give" -> { if (!sender.hasPermission("breweryfragments.admin.give")) return noPerm(sender); if (args.length < 3) return false; Player target = Bukkit.getPlayerExact(args[1]); if (target == null) { sender.sendMessage("Player not found."); return true; } int amount = parse(args[2], 1); give(target, fragments.create(amount)); sender.sendMessage("Gave " + amount + " fragments to " + target.getName()); return true; }
            case "recipe" -> { if (!sender.hasPermission("breweryfragments.admin.recipe")) return noPerm(sender); if (args.length < 2) return false; Player target = Bukkit.getPlayerExact(args[1]); if (target == null) { sender.sendMessage("Player not found."); return true; } String id = args.length >= 3 ? args[2] : random.choose(target).map(breweryX::id).orElse(null); if (id == null || breweryX.recipe(id).isEmpty()) { sender.sendMessage("Recipe not found or no recipes available."); return true; } give(target, physical.createCompletedRecipe(id)); sender.sendMessage("Gave BreweryRecipes completed recipe " + id + " to " + target.getName()); return true; }
            default -> { return false; }
        }
    }
    private boolean noPerm(CommandSender sender) { sender.sendMessage("No permission."); return true; }
    private int parse(String raw, int def) { try { return Math.max(1, Integer.parseInt(raw)); } catch (NumberFormatException ex) { return def; } }
    private void give(Player player, ItemStack item) { player.getInventory().addItem(item).values().forEach(left -> player.getWorld().dropItemNaturally(player.getLocation(), left)); }
}
