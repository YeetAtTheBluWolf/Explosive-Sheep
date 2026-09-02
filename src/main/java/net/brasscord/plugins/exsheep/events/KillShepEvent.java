package net.brasscord.plugins.exsheep.events;

import net.brasscord.plugins.exsheep.configuration.ServerConfig;
import net.brasscord.plugins.exsheep.utils.SheepUtils;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class KillShepEvent implements Listener {

    private ServerConfig config;

    public KillShepEvent(ServerConfig masterConfig) {
        config = masterConfig;
    }

    @EventHandler
    public void ShepDied(EntityDeathEvent e) {
        
        if(!SheepUtils.isSheep(e.getEntity())) {
            return;
        }
        Location local = e.getEntity().getLocation();
        World world = local.getWorld();
        if(config.isExplosiveEventRandom()) {
            if(SheepUtils.coinFlip()) {
                world.createExplosion(local, config.getExplosivePower(), true, true);
            }
        }
        else {
            world.createExplosion(local, config.getExplosivePower(), true, true);
        }
    }

}
