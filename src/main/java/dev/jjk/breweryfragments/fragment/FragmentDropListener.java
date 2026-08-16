package dev.jjk.breweryfragments.fragment;

import dev.jjk.breweryfragments.config.ConfigManager;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public final class FragmentDropListener implements Listener {
    private final ConfigManager config; private final FragmentItemFactory factory;
    public FragmentDropListener(ConfigManager config, FragmentItemFactory factory) { this.config = config; this.factory = factory; }
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityDeath(EntityDeathEvent event) {
        if (!config.config().drops().enabled()) return;
        if (!(event.getEntity() instanceof Mob)) return;
        Player killer = event.getEntity().getKiller();
        if (config.config().drops().requirePlayerKill() && killer == null) return;
        event.getDrops().add(factory.create(config.config().drops().amount()));
    }
}
