package io.github.zxcvkim.superbee.listeners;

import org.bukkit.Material;
import org.bukkit.entity.Bee;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityMountEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;

import io.github.zxcvkim.superbee.SuperBee;
import io.github.zxcvkim.superbee.utils.BeeUtil;

public class RideListener implements Listener {

    private final SuperBee plugin;

    public RideListener(SuperBee plugin) {
        this.plugin = plugin;
    }

	@EventHandler
	public void onBeeInteract(PlayerInteractEntityEvent e) {
	    if (e.getRightClicked().getType() != EntityType.BEE) return;
	    if (e.getHand() != EquipmentSlot.HAND) return;

		Bee bee = (Bee) e.getRightClicked();
		Player player = e.getPlayer();

		if (!bee.isAdult()) return;

		if (player.getInventory().getItemInMainHand().getType() != Material.AIR) return;

		if (BeeUtil.isSuper(plugin, bee)) {
		    bee.addPassenger(player);
		}
	}

	@EventHandler
	public void onEnter(EntityMountEvent e) {
        if (e.getMount().getType() != EntityType.BEE) return;
        if (e.getEntity().getType() != EntityType.PLAYER) return;

        Player player = (Player) e.getEntity();
        Bee bee = (Bee) e.getMount();

        BeeUtil.startTasks(plugin, player, bee);
	}
}
