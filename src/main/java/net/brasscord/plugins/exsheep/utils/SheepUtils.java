package net.brasscord.plugins.exsheep.utils;

import org.bukkit.entity.Entity;

public class SheepUtils {

    public static boolean isSheep(Entity entity) {
        return entity instanceof org.bukkit.entity.Sheep;
    }

    public static boolean coinFlip() {
        return (int) (Math.random() * 2) == 1;
    }

}
