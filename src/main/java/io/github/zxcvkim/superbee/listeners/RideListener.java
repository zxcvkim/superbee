package io.github.zxcvkim.superbee.listeners;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Bee;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDismountEvent;
import org.bukkit.event.entity.EntityMountEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.persistence.PersistentDataType;

import io.github.zxcvkim.superbee.Constants;
import io.github.zxcvkim.superbee.SuperBee;

public class RideListener implements Listener {

    private final SuperBee plugin;

    public RideListener(SuperBee plugin) {
        this.plugin = plugin;
    }

	@EventHandler
	public void onBeeInteract(PlayerInteractEntityEvent e) {
	    if (e.getHand() != EquipmentSlot.HAND) return;
	    if (e.getRightClicked().getType() != EntityType.BEE) return;

		Bee bee = (Bee) e.getRightClicked();
		Player player = e.getPlayer();

		if (!bee.isAdult()) return;

		if (player.getInventory().getItemInMainHand().getType() != Material.AIR) return;

		NamespacedKey key = new NamespacedKey(plugin, Constants.PDC_KEY);
		if (bee.getPersistentDataContainer().has(key, PersistentDataType.INTEGER)) {
		    bee.addPassenger(player);
		}
	}

	@EventHandler
	public void onEnter(EntityMountEvent e) {
        if (e.getMount().getType() != EntityType.BEE) return;

        Bee bee = (Bee) e.getMount();

        NamespacedKey key = new NamespacedKey(plugin, Constants.PDC_KEY);
		if (bee.getPersistentDataContainer().has(key, PersistentDataType.INTEGER)) {
            bee.setAI(false);
		}
	}

	@EventHandler
	public void onExit(EntityDismountEvent e) {
        if (e.getDismounted().getType() != EntityType.BEE) return;

        Bee bee = (Bee) e.getDismounted();

        NamespacedKey key = new NamespacedKey(plugin, Constants.PDC_KEY);
        if (bee.getPersistentDataContainer().has(key, PersistentDataType.INTEGER)) {
            bee.setAI(true);
        }
	}
}
