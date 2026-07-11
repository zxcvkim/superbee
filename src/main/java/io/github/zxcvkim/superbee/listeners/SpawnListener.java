package io.github.zxcvkim.superbee.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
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

        if (Math.random() < Constants.SUPERBEE_SPAWN_CHANCE) {
            NamespacedKey key = new NamespacedKey(plugin, Constants.SUPERBEE_PDC_KEY);
            bee.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, 1);

            bee.getAttribute(Attribute.SCALE).setBaseValue(Constants.SUPERBEE_SCALE);
            bee.getAttribute(Attribute.MAX_HEALTH).setBaseValue(Constants.SUPERBEE_MAX_HEALTH);

            bee.heal(Constants.SUPERBEE_MAX_HEALTH);

            bee.setAdult();
            bee.setGlowing(true);
        }
    }
}
