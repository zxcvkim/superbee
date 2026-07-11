package io.github.zxcvkim.superbee.utils;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Bee;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

import io.github.zxcvkim.superbee.Constants;
import io.github.zxcvkim.superbee.SuperBee;
import io.github.zxcvkim.superbee.tasks.BeeFlightTask;

public class BeeUtil {

    public static boolean isSuper(SuperBee plugin, Bee bee) {
        NamespacedKey key = new NamespacedKey(plugin, Constants.SUPERBEE_PDC_KEY);
        if (!bee.getPersistentDataContainer().has(key, PersistentDataType.INTEGER)) return false;

        return true;
    }

    public static void startTasks(SuperBee plugin, Player player) {
        Entity vehicle = player.getVehicle();

        if (vehicle == null) return;
        if (vehicle.getType() != EntityType.BEE) return;

        Bee bee = (Bee) vehicle;

        startTasks(plugin, player, bee);
    }

    public static void startTasks(SuperBee plugin, Player player, Bee bee) {
        if (isSuper(plugin, bee)) {
            new BeeFlightTask(bee, player).runTaskTimer(plugin, 0L, 1L);
        }
    }
}
