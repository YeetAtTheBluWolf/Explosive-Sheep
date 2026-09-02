package net.brasscord.plugins.exsheep;

import net.brasscord.plugins.exsheep.configuration.ServerConfig;
import net.brasscord.plugins.exsheep.events.KillShepEvent;
import net.brasscord.plugins.exsheep.events.SheerShepEvent;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class ExSheep extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        Bukkit.getLogger().info("ExSheep: Loading Configurations and Events.");
        ServerConfig config = new ServerConfig();
        
        getServer().getPluginManager().registerEvents(new KillShepEvent(config), this);
        getServer().getPluginManager().registerEvents(new SheerShepEvent(config), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
