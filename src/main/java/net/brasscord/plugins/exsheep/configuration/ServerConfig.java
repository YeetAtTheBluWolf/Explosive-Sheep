package net.brasscord.plugins.exsheep.configuration;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class ServerConfig {

    private boolean randomExplosiveFX;
    private boolean randomShearFX;
    private boolean sheerPunishment;
    private int fireTick;
    private double explosivePower;

    public ServerConfig() {
        this.manageConfig();
    }

    public boolean isExplosiveEventRandom() {
        return randomExplosiveFX;
    }

    public boolean isShearEventRandom() {
        return randomShearFX;
    }
    
    public boolean isSheerPunishmentEnabled() {
        return sheerPunishment;
    }
    
    public int getFireTick() {
        return fireTick;
    }
    
    public float getExplosivePower() {
        return (float) explosivePower;
    }

    private void manageConfig() {
        try {
            File config = new File("config/", "ExplosiveSheep.yml");
            FileConfiguration settings = YamlConfiguration.loadConfiguration(config);
            createConfig(config, settings);
            randomExplosiveFX = settings.getBoolean("SheepExRandom");
            sheerPunishment = settings.getBoolean("ShearEventEnabled");
            randomShearFX = settings.getBoolean("ShearFlRandom");
            fireTick = settings.getInt("FireTicks");
            explosivePower = settings.getDouble("ExplosionRange");
        }
        catch(Exception exception) {
            randomExplosiveFX = false;
            randomShearFX = false;
            sheerPunishment = true;
            fireTick = 100;
            explosivePower = 3.5;
            exception.printStackTrace();
        }
    }

    private void createConfig(File config, FileConfiguration settings) {
        if(!config.exists()) {
            try {
                config.createNewFile();
                settings.set("SheepExRandom", false);
                settings.set("ShearEventEnabled", true);
                settings.set("ShearFlRandom", false);
                settings.set("FireTicks", 100);
                settings.set("ExplosionRange", 3.5);
                settings.save(config);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

}
