package net.brasscord.plugins.exsheep.events;

import net.brasscord.plugins.exsheep.configuration.ServerConfig;
import net.brasscord.plugins.exsheep.utils.SheepUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerShearEntityEvent;

public class SheerShepEvent implements Listener {

    private ServerConfig config;

    public SheerShepEvent(ServerConfig masterConfig) {
        config = masterConfig;
    }

    @EventHandler
    public void ShepSheered(PlayerShearEntityEvent e) {
        if(!(config.isSheerPunishmentEnabled() && SheepUtils.isSheep(e.getEntity()))) {
            return;
        }
        if(config.isShearEventRandom()) {
            if(SheepUtils.coinFlip()) {
                e.getPlayer().setFireTicks(config.getFireTick());
            }
        } else {
            e.getPlayer().setFireTicks(config.getFireTick());
        }
    }

}
