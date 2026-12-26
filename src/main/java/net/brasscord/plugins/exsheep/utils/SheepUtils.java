package net.brasscord.plugins.exsheep.utils;

import java.util.concurrent.ThreadLocalRandom;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Sheep;

public class SheepUtils {

    public static boolean isSheep(Entity entity) {
        return entity instanceof Sheep;
    }

    public static boolean coinFlip() {
        return ThreadLocalRandom.current().nextInt(2) == 1;
    }

}
