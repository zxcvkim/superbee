package io.github.zxcvkim.superbee.tasks;

import org.bukkit.Location;
import org.bukkit.entity.Bee;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import io.github.zxcvkim.superbee.Constants;

public class BeeFlightTask extends BukkitRunnable {

    private final Bee bee;
    private final Player rider;

    public BeeFlightTask(Bee bee, Player rider) {
        this.bee = bee;
        this.rider = rider;
    }

    @Override
    public void run() {
        if (!bee.isValid() || !rider.isValid() || bee.getPassengers().isEmpty() || bee.getPassengers().getFirst() != rider) {
            this.cancel();
            return;
        }

        if (rider.getInventory().getItemInMainHand().getType() != Constants.SUPERBEE_CONTROL_ITEM &&
            rider.getInventory().getItemInOffHand().getType() != Constants.SUPERBEE_CONTROL_ITEM) return;

        Location riderLoc = rider.getLocation();
        Location newLoc = bee.getLocation();

        newLoc.setYaw(riderLoc.getYaw());
        newLoc.setPitch(riderLoc.getPitch());

        Vector direction = riderLoc.getDirection().multiply(Constants.SUPERBEE_SPEED);

        bee.teleport(newLoc); // rotation
        bee.setVelocity(direction);

    }
}
