package dev.jjk.breweryfragments.config;

import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;
import java.io.InputStreamReader;
import static org.junit.jupiter.api.Assertions.*;

class ConfigParsingTest {
    @Test void parsesDefaults() {
        var in = getClass().getClassLoader().getResourceAsStream("config.yml");
        assertNotNull(in);
        PluginConfig config = ConfigManager.parse(YamlConfiguration.loadConfiguration(new InputStreamReader(in)));
        assertEquals(Material.PAPER, config.fragment().material());
        assertEquals(8, config.fragment().required());
        assertEquals(Material.GLASS_BOTTLE, config.crafting().bottleMaterial());
        assertTrue(config.drops().enabled());
    }
}
