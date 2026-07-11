package io.github.zxcvkim.superbee.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Bee;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.persistence.PersistentDataType;

import io.github.zxcvkim.superbee.Constants;
import io.github.zxcvkim.superbee.SuperBee;

public class SpawnListener implements Listener {

    private final SuperBee plugin;

    public SpawnListener(SuperBee plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBeeSpawn(CreatureSpawnEvent e) {
        if (e.getEntityType() != EntityType.BEE) return;

        Bee bee = (Bee) e.getEntity();

        if (Math.random() < Constants.SPAWN_CHANCE) {
            NamespacedKey key = new NamespacedKey(plugin, Constants.PDC_KEY);
            bee.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, 1);

            bee.setGlowing(true);
        }
    }
}
