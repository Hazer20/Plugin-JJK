package dev.jjk.breweryfragments.config;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;

import java.util.List;

public final class MessageManager {
    private final MiniMessage mini = MiniMessage.miniMessage();
    private final ConfigManager configManager;
    public MessageManager(ConfigManager configManager) { this.configManager = configManager; }
    public void sendCrafted(CommandSender sender, String recipe) { send(sender, configManager.config().messages().recipeCrafted(), recipe); }
    public void sendNoRecipes(CommandSender sender) { send(sender, configManager.config().messages().noRecipes(), ""); }
    public void send(CommandSender sender, List<String> lines, String recipe) { for (String line : lines) sender.sendMessage(mini.deserialize(line.replace("%recipe%", recipe))); }
}
