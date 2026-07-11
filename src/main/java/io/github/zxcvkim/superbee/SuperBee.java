package io.github.zxcvkim.superbee;

import org.bukkit.plugin.java.JavaPlugin;

import io.github.zxcvkim.superbee.listeners.RideListener;
import io.github.zxcvkim.superbee.listeners.SpawnListener;

public class SuperBee extends JavaPlugin {
    private static SuperBee instance;

    @Override
    public void onEnable() {
        instance = this;

        registerCommands();
        registerListeners();
    }

    @Override
    public void onDisable() {

    }

    private void registerCommands() {

    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new SpawnListener(this), this);
        getServer().getPluginManager().registerEvents(new RideListener(this), this);
    }

    public static SuperBee getInstance() {
        return instance;
    }
}
